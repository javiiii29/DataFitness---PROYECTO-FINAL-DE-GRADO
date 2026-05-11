package com.example.myapplication.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.myapplication.database.DatabaseHelper;
import com.example.myapplication.models.Entrenamiento;

import java.util.ArrayList;
import java.util.List;

public class EntrenamientoDAO {
    private final SQLiteDatabase db;

    public EntrenamientoDAO(DatabaseHelper dbHelper) {
        this.db = dbHelper.getWritableDatabase();
    }

    public boolean insert(Entrenamiento e) {
        ContentValues v = new ContentValues();
        v.put("nombre_entrenamiento", e.getNombre());
        v.put("id_usuario", e.getIdUsuario());
        v.put("fecha", e.getFecha());
        v.put("comentarios", e.getComentarios());

        return db.insert("entrenamientos", null, v) != -1;
    }

    public Entrenamiento findById(int id) {
        Cursor c = db.query("entrenamientos", null, "id_entrenamiento=?", new String[]{String.valueOf(id)}, null, null, null);
        if (c.moveToFirst()) {
            Entrenamiento e = new Entrenamiento();

            e.setIdEntrenamiento(c.getInt(c.getColumnIndexOrThrow("id_entrenamiento")));
            e.setNombre(c.getString(c.getColumnIndexOrThrow("nombre_entrenamiento")));
            e.setIdUsuario(c.getInt(c.getColumnIndexOrThrow("id_usuario")));
            e.setFecha(c.getString(c.getColumnIndexOrThrow("fecha")));
            e.setComentarios(c.getString(c.getColumnIndexOrThrow("comentarios")));

            c.close();
            return e;
        }
        c.close();
        return null;
    }

    public Entrenamiento findLastByUserId(int idUser) {
        Cursor c = db.query("entrenamientos", null, "id_usuario=?", new String[]{String.valueOf(idUser)}, null, null, "id_entrenamiento DESC", "1");
        if (c.moveToFirst()) {
            Entrenamiento e = new Entrenamiento();

            e.setIdEntrenamiento(c.getInt(c.getColumnIndexOrThrow("id_entrenamiento")));
            e.setNombre(c.getString(c.getColumnIndexOrThrow("nombre_entrenamiento")));
            e.setIdUsuario(c.getInt(c.getColumnIndexOrThrow("id_usuario")));
            e.setFecha(c.getString(c.getColumnIndexOrThrow("fecha")));
            e.setComentarios(c.getString(c.getColumnIndexOrThrow("comentarios")));

            c.close();
            return e;
        }
        c.close();
        return null;
    }

    public List<Entrenamiento> getAllByUser(int idUser) {
        List<Entrenamiento> lista = new ArrayList<>();
        Cursor c = db.query("entrenamientos", null, "id_usuario=?", new String[]{String.valueOf(idUser)}, null, null, "fecha DESC");

        if (c.moveToFirst()) {
            do {
                Entrenamiento e = new Entrenamiento();
                e.setIdEntrenamiento(c.getInt(c.getColumnIndexOrThrow("id_entrenamiento")));
                e.setNombre(c.getString(c.getColumnIndexOrThrow("nombre_entrenamiento")));
                e.setIdUsuario(c.getInt(c.getColumnIndexOrThrow("id_usuario")));
                e.setFecha(c.getString(c.getColumnIndexOrThrow("fecha")));
                e.setComentarios(c.getString(c.getColumnIndexOrThrow("comentarios")));
                lista.add(e);
            } while (c.moveToNext());
        }
        c.close();
        return lista;
    }

    public boolean update(Entrenamiento e) {
        ContentValues v = new ContentValues();
        v.put("nombre_entrenamiento", e.getNombre());
        v.put("fecha", e.getFecha());
        v.put("comentarios", e.getComentarios());

        return db.update("entrenamientos", v, "id_entrenamiento=?", new String[]{String.valueOf(e.getIdEntrenamiento())}) > 0;
    }

    public boolean delete(int id) {
        return db.delete("entrenamientos", "id_entrenamiento=?", new String[]{String.valueOf(id)}) > 0;
    }

    public List<Entrenamiento> getLastFiveByUser(int userId) {
        List<Entrenamiento> lista = new ArrayList<>();
        Cursor c = db.rawQuery("SELECT * FROM entrenamientos WHERE id_usuario = ? ORDER BY id_entrenamiento DESC LIMIT 5",
                new String[]{String.valueOf(userId)});

        if (c.moveToFirst()) {
            do {
                Entrenamiento e = new Entrenamiento();
                e.setIdEntrenamiento(c.getInt(c.getColumnIndexOrThrow("id_entrenamiento")));
                e.setNombre(c.getString(c.getColumnIndexOrThrow("nombre_entrenamiento")));
                e.setIdUsuario(c.getInt(c.getColumnIndexOrThrow("id_usuario")));
                e.setFecha(c.getString(c.getColumnIndexOrThrow("fecha")));
                e.setComentarios(c.getString(c.getColumnIndexOrThrow("comentarios")));
                lista.add(e);
            } while (c.moveToNext());
        }
        c.close();
        return lista;
    }

    public int getTotalWorkouts(int userId) {
        Cursor c = db.rawQuery("SELECT COUNT(*) FROM entrenamientos WHERE id_usuario = ?",
                new String[]{String.valueOf(userId)});
        int total = 0;
        if (c.moveToFirst()) total = c.getInt(0);
        c.close();
        return total;
    }
}