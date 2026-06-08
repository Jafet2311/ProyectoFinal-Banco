package com.example.aplicacionbanco;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "BancoDB";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_REGISTROS = "registros";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_NOMBRE = "nombre";
    public static final String COLUMN_TELEFONO = "telefono";
    public static final String COLUMN_CALLE = "calle";
    public static final String COLUMN_CP = "cp";
    public static final String COLUMN_INGRESO = "ingreso";
    public static final String COLUMN_PROFESION = "profesion";

    private static final String TABLE_CREATE =
            "CREATE TABLE " + TABLE_REGISTROS + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_NOMBRE + " TEXT, " +
                    COLUMN_TELEFONO + " TEXT, " +
                    COLUMN_CALLE + " TEXT, " +
                    COLUMN_CP + " TEXT, " +
                    COLUMN_INGRESO + " TEXT, " +
                    COLUMN_PROFESION + " TEXT" +
                    ");";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(TABLE_CREATE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_REGISTROS);
        onCreate(db);
    }

    public void addRegistro(String nombre, String telefono, String calle, String cp, String ingreso, String profesion) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NOMBRE, nombre);
        values.put(COLUMN_TELEFONO, telefono);
        values.put(COLUMN_CALLE, calle);
        values.put(COLUMN_CP, cp);
        values.put(COLUMN_INGRESO, ingreso);
        values.put(COLUMN_PROFESION, profesion);

        db.insert(TABLE_REGISTROS, null, values);
        db.close();
    }

    public List<String> getAllRegistros() {
        List<String> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_REGISTROS + " ORDER BY " + COLUMN_ID + " DESC", null);

        if (cursor.moveToFirst()) {
            do {
                String row = "ID: " + cursor.getInt(0) + "\n" +
                             "Nombre: " + cursor.getString(1) + "\n" +
                             "Teléfono: " + cursor.getString(2) + "\n" +
                             "Profesión: " + cursor.getString(6) + "\n" +
                             "------------------------";
                lista.add(row);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }
}
