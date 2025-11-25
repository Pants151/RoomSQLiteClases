package com.example.roomsqlite.ui;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.example.roomsqlite.data.Alumno;
import com.example.roomsqlite.data.AlumnosRepositorio;
import com.example.roomsqlite.data.Clase;
import java.util.List;

public class AlumnoViewModel extends AndroidViewModel {

    private AlumnosRepositorio repositorio;

    // Variable para compartir la clase seleccionada entre fragments
    private int claseSeleccionadaId = -1;

    public AlumnoViewModel(@NonNull Application application) {
        super(application);
        repositorio = new AlumnosRepositorio(application);
    }

    //Alumnos
    public LiveData<List<Alumno>> obtenerAlumnos() { return repositorio.obtener(); }

    public LiveData<List<Alumno>> obtenerAlumnosPorClase(int claseId) {
        return repositorio.obtenerPorClase(claseId);
    }

    public void insertar(Alumno a) { repositorio.insertar(a); }
    public void eliminar(Alumno a) { repositorio.eliminar(a); }
    public void actualizar(Alumno a, String nombre, float nota) { repositorio.actualizar(a, nombre, nota); }

    //Clases
    public LiveData<List<Clase>> obtenerClases() { return repositorio.obtenerClases(); }
    public void insertarClase(Clase c) { repositorio.insertarClase(c); }

    // Getters/Setters para estado compartido
    public void setClaseSeleccionadaId(int id) { this.claseSeleccionadaId = id; }
    public int getClaseSeleccionadaId() { return claseSeleccionadaId; }
}