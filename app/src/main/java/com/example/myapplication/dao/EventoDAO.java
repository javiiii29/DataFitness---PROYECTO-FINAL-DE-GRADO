package com.example.myapplication.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.example.myapplication.database.DatabaseHelper;
import com.example.myapplication.models.Evento;
import java.util.ArrayList;
import java.util.List;

public class EventoDAO {
    private final SQLiteDatabase db;
    private final DatabaseHelper helper;

    public EventoDAO(DatabaseHelper helper) {
        this.helper = helper;
        this.db = helper.getWritableDatabase();
    }

    public long insertar(Evento evento) {
        ContentValues values = new ContentValues();
        values.put(DatabaseHelper.COL_EV_NOMBRE, evento.getNombre());
        values.put(DatabaseHelper.COL_EV_MAX_PART, evento.getMaxParticipantes());
        values.put(DatabaseHelper.COL_EV_FECHA, evento.getFecha());
        values.put(DatabaseHelper.COL_EV_HORA, evento.getHora());
        values.put(DatabaseHelper.COL_EV_ZONA, evento.getZona());
        values.put(DatabaseHelper.COL_EV_SUBTITULO, evento.getSubtitulo());
        values.put(DatabaseHelper.COL_EV_DESC, evento.getDescripcion());
        values.put(DatabaseHelper.COL_EV_ID_USER, evento.getIdUsuario());
        return db.insert(DatabaseHelper.TABLE_EVENTOS, null, values);
    }

    public List<Evento> obtenerTodos() {
        List<Evento> lista = new ArrayList<>();
        Cursor cursor = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE_EVENTOS + " ORDER BY " + DatabaseHelper.COL_EV_ID + " DESC", null);

        if (cursor.moveToFirst()) {
            do {
                Evento e = new Evento();
                e.setIdEvento(cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_EV_ID)));
                e.setNombre(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_EV_NOMBRE)));
                e.setMaxParticipantes(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_EV_MAX_PART)));
                e.setFecha(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_EV_FECHA)));
                e.setHora(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_EV_HORA)));
                e.setZona(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_EV_ZONA)));
                e.setSubtitulo(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_EV_SUBTITULO)));
                e.setDescripcion(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_EV_DESC)));
                e.setIdUsuario(cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_EV_ID_USER)));
                lista.add(e);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }

    public List<Evento> obtenerPorUsuario(int idUsuario) {
        List<Evento> lista = new ArrayList<>();
        Cursor cursor = db.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE_EVENTOS + " WHERE " + DatabaseHelper.COL_EV_ID_USER + " = ?",
                new String[]{String.valueOf(idUsuario)});

        if (cursor.moveToFirst()) {
            do {
                Evento e = new Evento();
                e.setIdEvento(cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_EV_ID)));
                e.setNombre(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_EV_NOMBRE)));
                e.setMaxParticipantes(cursor.getInt(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_EV_MAX_PART)));
                e.setFecha(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_EV_FECHA)));
                e.setHora(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_EV_HORA)));
                e.setZona(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_EV_ZONA)));
                e.setSubtitulo(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_EV_SUBTITULO)));
                e.setDescripcion(cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_EV_DESC)));
                e.setIdUsuario(cursor.getLong(cursor.getColumnIndexOrThrow(DatabaseHelper.COL_EV_ID_USER)));
                lista.add(e);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }

    public boolean eliminar(long idEvento) {
        return db.delete(DatabaseHelper.TABLE_EVENTOS, DatabaseHelper.COL_EV_ID + " = ?",
                new String[]{String.valueOf(idEvento)}) > 0;
    }

    public int obtenerTotalEventosUsuario(int idUsuario) {
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + DatabaseHelper.TABLE_EVENTOS + " WHERE " + DatabaseHelper.COL_EV_ID_USER + " = ?",
                new String[]{String.valueOf(idUsuario)});
        int total = 0;
        if (cursor.moveToFirst()) {
            total = cursor.getInt(0);
        }
        cursor.close();
        return total;
    }

    public Evento buscarPorId(long id) {
        Evento e = null;
        SQLiteDatabase dbRead = helper.getReadableDatabase();
        Cursor c = dbRead.rawQuery("SELECT * FROM " + DatabaseHelper.TABLE_EVENTOS + " WHERE " + DatabaseHelper.COL_EV_ID + " = ?",
                new String[]{String.valueOf(id)});
        if (c.moveToFirst()) {
            e = new Evento();
            e.setIdEvento(c.getLong(c.getColumnIndexOrThrow(DatabaseHelper.COL_EV_ID)));
            e.setNombre(c.getString(c.getColumnIndexOrThrow(DatabaseHelper.COL_EV_NOMBRE)));
            e.setMaxParticipantes(c.getInt(c.getColumnIndexOrThrow(DatabaseHelper.COL_EV_MAX_PART)));
            e.setFecha(c.getString(c.getColumnIndexOrThrow(DatabaseHelper.COL_EV_FECHA)));
            e.setHora(c.getString(c.getColumnIndexOrThrow(DatabaseHelper.COL_EV_HORA)));
            e.setZona(c.getString(c.getColumnIndexOrThrow(DatabaseHelper.COL_EV_ZONA)));
            e.setSubtitulo(c.getString(c.getColumnIndexOrThrow(DatabaseHelper.COL_EV_SUBTITULO)));
            e.setDescripcion(c.getString(c.getColumnIndexOrThrow(DatabaseHelper.COL_EV_DESC)));
            e.setIdUsuario(c.getLong(c.getColumnIndexOrThrow(DatabaseHelper.COL_EV_ID_USER)));
        }
        c.close();
        return e;
    }

    public boolean apuntarUsuario(long idEvento, long idUsuario) {
        ContentValues v = new ContentValues();
        v.put(DatabaseHelper.COL_PART_ID_EV, idEvento);
        v.put(DatabaseHelper.COL_PART_ID_USER, idUsuario);
        return db.insert(DatabaseHelper.TABLE_PARTICIPANTES, null, v) != -1;
    }

    public boolean estaApuntado(long idEvento, long idUsuario) {
        Cursor c = db.rawQuery("SELECT 1 FROM " + DatabaseHelper.TABLE_PARTICIPANTES + " WHERE " +
                        DatabaseHelper.COL_PART_ID_EV + " = ? AND " + DatabaseHelper.COL_PART_ID_USER + " = ?",
                new String[]{String.valueOf(idEvento), String.valueOf(idUsuario)});
        boolean exists = c.getCount() > 0;
        c.close();
        return exists;
    }
}