package com.example.roomsqlite.ui;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;
import com.example.roomsqlite.R;
import com.example.roomsqlite.data.Clase;
import com.example.roomsqlite.databinding.FragmentListadoClasesBinding;
import java.util.List;

public class ListadoClasesFragment extends Fragment {

    private FragmentListadoClasesBinding binding;
    private AlumnoViewModel viewModel;
    private NavController navController;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentListadoClasesBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        navController = Navigation.findNavController(view);
        viewModel = new ViewModelProvider(requireActivity()).get(AlumnoViewModel.class);

        ClasesAdapter adapter = new ClasesAdapter();
        binding.recyclerClases.setAdapter(adapter);

        viewModel.obtenerClases().observe(getViewLifecycleOwner(), adapter::setClases);

        // Botón Agregar Clase: Muestra un diálogo simple
        binding.fabNuevaClase.setOnClickListener(v -> mostrarDialogoNuevaClase());

        // Botón Agregar Alumno (General): Va al formulario indicando que no hay clase preseleccionada
        binding.fabNuevoAlumnoGeneral.setOnClickListener(v -> {
            viewModel.setClaseSeleccionadaId(-1); // -1 indica selección manual
            navController.navigate(R.id.action_listadoClases_to_nuevoAlumno);
        });
    }

    private void mostrarDialogoNuevaClase() {
        EditText input = new EditText(getContext());
        input.setHint("Nombre de la clase");
        new AlertDialog.Builder(getContext())
                .setTitle("Nueva Clase")
                .setView(input)
                .setPositiveButton("Crear", (d, w) -> {
                    String nombre = input.getText().toString();
                    if (!nombre.isEmpty()) viewModel.insertarClase(new Clase(nombre));
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    // Adapter interno para Clases
    class ClasesAdapter extends RecyclerView.Adapter<ClasesAdapter.ViewHolder> {
        private List<Clase> clases;

        void setClases(List<Clase> clases) { this.clases = clases; notifyDataSetChanged(); }

        @NonNull @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View v = LayoutInflater.from(parent.getContext()).inflate(android.R.layout.simple_list_item_2, parent, false);
            return new ViewHolder(v);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            Clase c = clases.get(position);
            holder.text1.setText(c.nombre);
            holder.text2.setText("ID: " + c.id);

            // Al hacer click en una clase, navegamos al listado de alumnos de esa clase
            holder.itemView.setOnClickListener(v -> {
                viewModel.setClaseSeleccionadaId(c.id);
                navController.navigate(R.id.action_listadoClases_to_listadoAlumnos);
            });
        }

        @Override public int getItemCount() { return clases == null ? 0 : clases.size(); }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView text1, text2;
            ViewHolder(View v) { super(v); text1 = v.findViewById(android.R.id.text1); text2 = v.findViewById(android.R.id.text2); }
        }
    }
}