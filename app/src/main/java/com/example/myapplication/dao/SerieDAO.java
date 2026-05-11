package com.example.myapplication.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.myapplication.database.DatabaseHelper;
import com.example.myapplication.models.Serie;

import java.util.ArrayList;
import java.util.List;

public class SerieDAO {
    private final SQLiteDatabase db;

    public SerieDAO(DatabaseHelper dbHelper) {
        this.db = dbHelper.getWritableDatabase();
    }

    public boolean insert(Serie s) {
        ContentValues v = new ContentValues();
        v.put("id_entrenamiento", s.getIdEntrenamiento());
        v.put("nombre_ejercicio", s.getNombreEjercicio());
        v.put("peso", s.getPeso());
        v.put("repeticiones", s.getRepeticiones());
        v.put("tiempo", s.getTiempo());
        v.put("recuperacion", s.getRecuperacion());

        return db.insert("ejercicio_serie", null, v) != -1;
    }

    public List<Serie> findByEntrenamiento(int idEntrenamiento) {
        List<Serie> lista = new ArrayList<>();
        Cursor c = db.query("ejercicio_serie", null, "id_entrenamiento=?", new String[]{String.valueOf(idEntrenamiento)}, null, null, null);

        if (c.moveToFirst()) {
            do {
                Serie s = new Serie();
                s.setIdSerie(c.getInt(c.getColumnIndexOrThrow("id_serie")));
                s.setIdEntrenamiento(c.getInt(c.getColumnIndexOrThrow("id_entrenamiento")));
                s.setNombreEjercicio(c.getString(c.getColumnIndexOrThrow("nombre_ejercicio")));
                s.setPeso(c.getFloat(c.getColumnIndexOrThrow("peso")));
                s.setRepeticiones(c.getInt(c.getColumnIndexOrThrow("repeticiones")));
                s.setTiempo(c.getInt(c.getColumnIndexOrThrow("tiempo")));
                s.setRecuperacion(c.getInt(c.getColumnIndexOrThrow("recuperacion")));
                lista.add(s);
            } while (c.moveToNext());
        }
        c.close();
        return lista;
    }

    public boolean update(Serie s) {
        ContentValues v = new ContentValues();
        v.put("nombre_ejercicio", s.getNombreEjercicio());
        v.put("peso", s.getPeso());
        v.put("repeticiones", s.getRepeticiones());
        v.put("tiempo", s.getTiempo());
        v.put("recuperacion", s.getRecuperacion());

        return db.update("ejercicio_serie", v, "id_serie=?", new String[]{String.valueOf(s.getIdSerie())}) > 0;
    }

    public boolean delete(int idSerie) {
        return db.delete("ejercicio_serie", "id_serie=?", new String[]{String.valueOf(idSerie)}) > 0;
    }

    public int getCantidadSeries(int idEntrenamiento) {
        Cursor c = db.rawQuery("SELECT COUNT(*) FROM ejercicio_serie WHERE id_entrenamiento = ?",
                new String[]{String.valueOf(idEntrenamiento)});
        int cantidad = 0;
        if (c.moveToFirst()) {
            cantidad = c.getInt(0);
        }
        c.close();
        return cantidad;
    }

    public int getTiempoTotal(int idEntrenamiento) {
        Cursor c = db.rawQuery("SELECT SUM(tiempo + recuperacion) FROM ejercicio_serie WHERE id_entrenamiento = ?",
                new String[]{String.valueOf(idEntrenamiento)});
        int total = 0;
        if (c.moveToFirst()) {
            total = c.getInt(0);
        }
        c.close();
        return total;
    }
}