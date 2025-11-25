package com.example.roomsqlite.data;

import android.app.Application;
import androidx.lifecycle.LiveData;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class AlumnosRepositorio {

    private AlumnoDao alumnoDao;
    private ClaseDao claseDao;
    private Executor executor = Executors.newSingleThreadExecutor();

    public AlumnosRepositorio(Application application) {
        AlumnoDataBase db = AlumnoDataBase.obtenerInstancia(application);
        alumnoDao = db.getAlumnoDao();
        claseDao = db.getClaseDao();
    }

    //Métodos para los alumnos
    public LiveData<List<Alumno>> obtener() { return alumnoDao.getAlumnos(); }

    public LiveData<List<Alumno>> obtenerPorClase(int claseId) { //
        return alumnoDao.getAlumnosByClase(claseId);
    }

    public void insertar(Alumno alumno) {
        executor.execute(() -> alumnoDao.addAlumno(alumno));
    }
    public void eliminar(Alumno alumno) {
        executor.execute(() -> alumnoDao.deleteAlumno(alumno));
    }
    public void actualizar(Alumno a, String nombre, float nota) {
        executor.execute(() -> {
            a.setNombre(nombre);
            a.setNota(nota);
            alumnoDao.updateAlumno(a);
        });
    }

    // --- Operaciones Clases ---
    public LiveData<List<Clase>> obtenerClases() { return claseDao.getAllClases(); }

    public void insertarClase(Clase clase) {
        executor.execute(() -> claseDao.insert(clase));
    }
}