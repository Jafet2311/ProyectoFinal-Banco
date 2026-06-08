package com.example.aplicacionbanco;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class IngresosActivity extends BaseActivity {

    private EditText etIngresoMensual;
    private EditText etProfesion;

    private String nombreRecibido = "";
    private String telefonoRecibido = "";
    private String calleRecibida = "";
    private String cpRecibido = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setupDrawerAndToolbar(R.layout.ingresos, getString(R.string.title_ingresos));

        etIngresoMensual = findViewById(R.id.et_ingreso_mensual);
        etProfesion = findViewById(R.id.et_profesion);
        Button btnFinalizar = findViewById(R.id.btn_finalizar);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            nombreRecibido = extras.getString("EXTRA_NOMBRE", "");
            telefonoRecibido = extras.getString("EXTRA_TELEFONO", "");
            calleRecibida = extras.getString("EXTRA_CALLE", "");
            cpRecibido = extras.getString("EXTRA_CP", "");
        }

        if (btnFinalizar != null) {
            btnFinalizar.setOnClickListener(v -> {

                if (etIngresoMensual == null || etProfesion == null) {
                    Toast.makeText(this, "Error: No se encontraron los campos en el diseño XML", Toast.LENGTH_SHORT).show();
                    return;
                }

                String ingreso = etIngresoMensual.getText().toString().trim();
                String profesion = etProfesion.getText().toString().trim();


                if (ingreso.isEmpty()) {
                    etIngresoMensual.setError("El ingreso es requerido");
                    etIngresoMensual.requestFocus();
                    return;
                }

                if (profesion.isEmpty()) {
                    etProfesion.setError("La profesión es requerida");
                    etProfesion.requestFocus();
                    return;
                }

                    Intent intent = new Intent(IngresosActivity.this, ResumenActivity.class);
                intent.putExtra("EXTRA_NOMBRE", nombreRecibido);
                intent.putExtra("EXTRA_TELEFONO", telefonoRecibido);
                intent.putExtra("EXTRA_CALLE", calleRecibida);
                intent.putExtra("EXTRA_CP", cpRecibido);
                intent.putExtra("EXTRA_INGRESO", ingreso);
                intent.putExtra("EXTRA_PROFESION", profesion);
                startActivity(intent);
            });
        }
    }
}