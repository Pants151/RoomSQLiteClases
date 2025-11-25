package com.example.roomsqlite.data;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Alumno.class, Clase.class}, version = 2) // Versión subida a 2
public abstract class AlumnoDataBase extends RoomDatabase {

    private static volatile AlumnoDataBase INSTANCIA;

    public abstract AlumnoDao getAlumnoDao();
    public abstract ClaseDao getClaseDao(); // Nuevo getter

    public static AlumnoDataBase obtenerInstancia(final Context context) {
        if (INSTANCIA == null) {
            synchronized (AlumnoDataBase.class) {
                if (INSTANCIA == null) {
                    INSTANCIA = Room.databaseBuilder(context.getApplicationContext(),
                                    AlumnoDataBase.class, "alumnos.db")
                            .fallbackToDestructiveMigration() // Esto borra la DB antigua para recrearla con la nueva tabla
                            .build();
                }
            }
        }
        return INSTANCIA;
    }
}