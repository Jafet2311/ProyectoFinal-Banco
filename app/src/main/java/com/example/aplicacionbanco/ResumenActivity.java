package com.example.aplicacionbanco;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

public class ResumenActivity extends BaseActivity {

    private TextView tvNombre, tvTelefono, tvCalle, tvCp, tvIngreso, tvProfesion;


    private String nombre = "", telefono = "", calle = "", cp = "", ingreso = "", profesion = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setupDrawerAndToolbar(R.layout.activity_resumen, "Resumen de Registro");


        tvNombre = findViewById(R.id.tv_resumen_nombre);
        tvTelefono = findViewById(R.id.tv_resumen_telefono);
        tvCalle = findViewById(R.id.tv_resumen_calle);
        tvCp = findViewById(R.id.tv_resumen_cp);
        tvIngreso = findViewById(R.id.tv_resumen_ingreso);
        tvProfesion = findViewById(R.id.tv_resumen_profesion);
        Button btnGuardarTodo = findViewById(R.id.btn_guardar_todo);

        // 1. RECUPERAR DATOS DEL INTENT
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            nombre = extras.getString("EXTRA_NOMBRE", "No provisto");
            telefono = extras.getString("EXTRA_TELEFONO", "No provisto");
            calle = extras.getString("EXTRA_CALLE", "No provisto");
            cp = extras.getString("EXTRA_CP", "No provisto");
            ingreso = extras.getString("EXTRA_INGRESO", "0.00");
            profesion = extras.getString("EXTRA_PROFESION", "No provisto");


            tvNombre.setText(getString(R.string.resumen_nombre, nombre));
            tvTelefono.setText(getString(R.string.resumen_telefono, telefono));
            tvCalle.setText(getString(R.string.resumen_calle, calle));
            tvCp.setText(getString(R.string.resumen_cp, cp));
            tvIngreso.setText(getString(R.string.resumen_ingreso, ingreso));
            tvProfesion.setText(getString(R.string.resumen_profesion, profesion));
        }

        // 2. GUARDAR EN LA BASE DE DATOS LOCAL (SQLite)
        if (btnGuardarTodo != null) {
            btnGuardarTodo.setOnClickListener(v -> {

                DatabaseHelper dbHelper = new DatabaseHelper(this);
                dbHelper.addRegistro(nombre, telefono, calle, cp, ingreso, profesion);

                Toast.makeText(this, "¡Registro guardado en la base de datos con éxito!", Toast.LENGTH_LONG).show();

                Intent intent = new Intent(ResumenActivity.this, MainActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();
            });
        }
    }
}