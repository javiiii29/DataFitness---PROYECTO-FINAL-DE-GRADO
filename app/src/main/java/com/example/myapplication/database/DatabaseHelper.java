package com.example.myapplication.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.example.myapplication.models.Usuario;
import com.password4j.Password;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "DataFitness.db";
    private static final int DATABASE_VERSION = 9;

    public static final String TABLE_USUARIOS = "usuarios";
    public static final String COL_ID = "id_usuario";
    public static final String COL_NOMBRE = "nombre";
    public static final String COL_APELLIDOS = "apellidos";
    public static final String COL_USERNAME = "username";
    public static final String COL_EMAIL = "email";
    public static final String COL_PASSWORD = "password_hash";
    public static final String COL_CIUDAD = "ciudad_residencia";
    public static final String COL_CP = "codigo_postal";
    public static final String COL_EDAD = "edad";
    public static final String COL_PESO = "peso";
    public static final String COL_ESTATURA = "estatura";
    public static final String COL_NIVEL = "nivel_experiencia";
    public static final String COL_OBJETIVOS = "objetivos";
    public static final String COL_IDIOMA = "idioma";

    public static final String TABLE_ENTRENAMIENTOS = "entrenamientos";
    public static final String COL_ID_ENTRENAMIENTO = "id_entrenamiento";
    public static final String COL_ENT_NOMBRE = "nombre_entrenamiento";
    public static final String COL_ENT_ID_USER = "id_usuario";
    public static final String COL_FECHA = "fecha";
    public static final String COL_COMENTARIOS = "comentarios";

    public static final String TABLE_SERIES = "ejercicio_serie";
    public static final String COL_ID_SERIE = "id_serie";
    public static final String COL_SER_ID_ENT = "id_entrenamiento";
    public static final String COL_SER_NOMBRE = "nombre_ejercicio";
    public static final String COL_SER_PESO = "peso";
    public static final String COL_SER_REPES = "repeticiones";
    public static final String COL_SER_TIEMPO = "tiempo";
    public static final String COL_SER_RECUP = "recuperacion";

    public static final String TABLE_EVENTOS = "eventos";
    public static final String COL_EV_ID = "id_evento";
    public static final String COL_EV_NOMBRE = "nombre";
    public static final String COL_EV_MAX_PART = "max_participantes";
    public static final String COL_EV_FECHA = "fecha";
    public static final String COL_EV_HORA = "hora";
    public static final String COL_EV_ZONA = "zona";
    public static final String COL_EV_SUBTITULO = "subtitulo";
    public static final String COL_EV_DESC = "descripcion";
    public static final String COL_EV_ID_USER = "id_usuario";

    public static final String TABLE_PARTICIPANTES = "participantes_evento";
    public static final String COL_PART_ID_EV = "id_evento";
    public static final String COL_PART_ID_USER = "id_usuario";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_USUARIOS + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NOMBRE + " TEXT, " +
                COL_APELLIDOS + " TEXT, " +
                COL_USERNAME + " TEXT, " +
                COL_EMAIL + " TEXT UNIQUE, " +
                COL_PASSWORD + " TEXT, " +
                COL_CIUDAD + " TEXT, " +
                COL_CP + " TEXT, " +
                COL_EDAD + " INTEGER, " +
                COL_PESO + " REAL, " +
                COL_ESTATURA + " REAL, " +
                COL_NIVEL + " TEXT, " +
                COL_OBJETIVOS + " TEXT, " +
                COL_IDIOMA + " TEXT)");

        db.execSQL("CREATE TABLE " + TABLE_ENTRENAMIENTOS + " (" +
                COL_ID_ENTRENAMIENTO + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_ENT_NOMBRE + " TEXT, " +
                COL_ENT_ID_USER + " INTEGER, " +
                COL_FECHA + " TEXT, " +
                COL_COMENTARIOS + " TEXT, " +
                "FOREIGN KEY(" + COL_ENT_ID_USER + ") REFERENCES " + TABLE_USUARIOS + "(" + COL_ID + "))");

        db.execSQL("CREATE TABLE " + TABLE_SERIES + " (" +
                COL_ID_SERIE + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_SER_ID_ENT + " INTEGER, " +
                COL_SER_NOMBRE + " TEXT, " +
                COL_SER_PESO + " REAL, " +
                COL_SER_REPES + " INTEGER, " +
                COL_SER_TIEMPO + " INTEGER, " +
                COL_SER_RECUP + " INTEGER, " +
                "FOREIGN KEY(" + COL_SER_ID_ENT + ") REFERENCES " + TABLE_ENTRENAMIENTOS + "(" + COL_ID_ENTRENAMIENTO + "))");

        db.execSQL("CREATE TABLE " + TABLE_EVENTOS + " (" +
                COL_EV_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_EV_NOMBRE + " TEXT, " +
                COL_EV_MAX_PART + " INTEGER, " +
                COL_EV_FECHA + " TEXT, " +
                COL_EV_HORA + " TEXT, " +
                COL_EV_ZONA + " TEXT, " +
                COL_EV_SUBTITULO + " TEXT, " +
                COL_EV_DESC + " TEXT, " +
                COL_EV_ID_USER + " INTEGER, " +
                "FOREIGN KEY(" + COL_EV_ID_USER + ") REFERENCES " + TABLE_USUARIOS + "(" + COL_ID + "))");

        db.execSQL("CREATE TABLE " + TABLE_PARTICIPANTES + " (" +
                COL_PART_ID_EV + " INTEGER, " +
                COL_PART_ID_USER + " INTEGER, " +
                "PRIMARY KEY (" + COL_PART_ID_EV + ", " + COL_PART_ID_USER + "), " +
                "FOREIGN KEY(" + COL_PART_ID_EV + ") REFERENCES " + TABLE_EVENTOS + "(" + COL_EV_ID + "), " +
                "FOREIGN KEY(" + COL_PART_ID_USER + ") REFERENCES " + TABLE_USUARIOS + "(" + COL_ID + "))");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PARTICIPANTES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_EVENTOS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SERIES);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ENTRENAMIENTOS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USUARIOS);
        onCreate(db);
    }
}