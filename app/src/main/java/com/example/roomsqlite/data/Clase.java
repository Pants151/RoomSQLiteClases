package com.example.roomsqlite.data;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "clase")
public class Clase {
    @PrimaryKey(autoGenerate = true)
    public int id;

    @NonNull
    public String nombre;

    public Clase(@NonNull String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
}