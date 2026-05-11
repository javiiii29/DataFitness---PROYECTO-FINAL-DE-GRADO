package com.example.myapplication.dao;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.myapplication.database.DatabaseHelper;
import com.example.myapplication.models.Usuario;

public class UsuarioDAO {
    private final SQLiteDatabase db;
    private final DatabaseHelper helper;

    public UsuarioDAO(DatabaseHelper dbHelper) {
        this.helper = dbHelper;
        this.db = dbHelper.getWritableDatabase();
    }

    public boolean insert(Usuario u) {
        ContentValues v = new ContentValues();
        v.put("nombre", u.getNombre());
        v.put("apellidos", u.getApellidos());
        v.put("username", u.getUsername());
        v.put("email", u.getEmail());
        v.put("password_hash", u.getPasswordHash());
        v.put("ciudad_residencia", u.getCiudadResidencia());
        v.put("codigo_postal", u.getCodigoPostal());
        v.put("edad", u.getEdad());
        v.put("peso", u.getPeso());
        v.put("estatura", u.getEstatura());
        v.put("nivel_experiencia", u.getNivelExperiencia());
        v.put("objetivos", u.getObjetivos());

        return db.insert("usuarios", null, v) != -1;
    }

    public Usuario findByEmail(String email) {
        Cursor c = db.query("usuarios", null, "email=?", new String[]{email}, null, null, null);
        if (c.moveToFirst()) {
            Usuario u = new Usuario();

            u.setIdUsuario(c.getLong(c.getColumnIndexOrThrow("id_usuario")));
            u.setNombre(c.getString(c.getColumnIndexOrThrow("nombre")));
            u.setEmail(c.getString(c.getColumnIndexOrThrow("email")));
            u.setPasswordHash(c.getString(c.getColumnIndexOrThrow("password_hash")));

            c.close();
            return u;
        }
        c.close();
        return null;
    }

    public boolean update(Usuario u) {
        ContentValues v = new ContentValues();
        v.put("peso", u.getPeso());
        v.put("estatura", u.getEstatura());
        v.put("objetivo", u.getObjetivos());
        return db.update("usuarios", v, "id_usuario=?", new String[]{String.valueOf(u.getIdUsuario())}) > 0;
    }

    public boolean delete(Long id) {
        return db.delete("usuarios", "id_usuario=?", new String[]{String.valueOf(id)}) > 0;
    }

    public Usuario findById(long id) {
        SQLiteDatabase dbRead = helper.getReadableDatabase();
        Cursor cursor = dbRead.query(DatabaseHelper.TABLE_USUARIOS, null,
                DatabaseHelper.COL_ID + "=?", new String[]{String.valueOf(id)},
                null, null, null);

        if (cursor.moveToFirst()) {
            Usuario u = new Usuario();
            u.setIdUsuario(cursor.getLong(0));
            u.setNombre(cursor.getString(1));
            cursor.close();
            return u;
        }
        cursor.close();
        return null;
    }
}