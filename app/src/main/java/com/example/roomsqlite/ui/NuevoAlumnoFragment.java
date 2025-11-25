package com.example.roomsqlite.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import com.example.roomsqlite.data.Alumno;
import com.example.roomsqlite.data.Clase;
import com.example.roomsqlite.databinding.FragmentNuevoAlumnoBinding;
import java.util.List;

public class NuevoAlumnoFragment extends Fragment {

    private FragmentNuevoAlumnoBinding binding;
    private AlumnoViewModel viewModel;
    private NavController navController;
    private List<Clase> listaClases; // Para guardar las clases cargadas

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentNuevoAlumnoBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        navController = Navigation.findNavController(view);
        viewModel = new ViewModelProvider(requireActivity()).get(AlumnoViewModel.class);

        //Cargar Clases en el Spinner
        viewModel.obtenerClases().observe(getViewLifecycleOwner(), clases -> {
            listaClases = clases;
            ArrayAdapter<Clase> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_dropdown_item, clases);
            binding.spinnerClases.setAdapter(adapter);

            // Bloqueo el spinner cuando vengo de una clase
            int clasePreseleccionada = viewModel.getClaseSeleccionadaId();
            if (clasePreseleccionada != -1) {
                for (int i = 0; i < clases.size(); i++) {
                    if (clases.get(i).id == clasePreseleccionada) {
                        binding.spinnerClases.setSelection(i);
                        break;
                    }
                }
                binding.spinnerClases.setEnabled(false); // Bloqueamos porque estamos dentro de esa clase
            }
        });

        //Botón Guardar
        binding.botonGuardar.setOnClickListener(v -> {
            String nombre = binding.textoNombre.getText().toString();
            String notaStr = binding.textoNota.getText().toString();
            Clase claseSeleccionada = (Clase) binding.spinnerClases.getSelectedItem();

            if (nombre.isEmpty() || notaStr.isEmpty() || claseSeleccionada == null) {
                Toast.makeText(getContext(), "Datos incompletos (crea una clase primero)", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                float nota = Float.parseFloat(notaStr);
                // Insertar Alumno con el ID de la clase seleccionada
                viewModel.insertar(new Alumno(nombre, nota, claseSeleccionada.id));
                navController.popBackStack();
            } catch (NumberFormatException e) {
                Toast.makeText(getContext(), "Nota inválida", Toast.LENGTH_SHORT).show();
            }
        });

        binding.botonCancelar.setOnClickListener(v -> navController.popBackStack());
    }

    @Override public void onDestroyView() { super.onDestroyView(); binding = null; }
}