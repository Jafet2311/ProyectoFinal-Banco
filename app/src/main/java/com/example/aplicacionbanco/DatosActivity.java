package com.example.aplicacionbanco;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class DatosActivity extends BaseActivity {

    private EditText etNombre;
    private EditText etTelefono;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setupDrawerAndToolbar(R.layout.datospersonales, getString(R.string.title_datos));

        etNombre = findViewById(R.id.et_nombre);
        etTelefono = findViewById(R.id.et_telefono);
        Button btnContinuar = findViewById(R.id.btn_continuar);

        if (btnContinuar != null) {
            btnContinuar.setOnClickListener(v -> {

                if (etNombre == null || etTelefono == null) {
                    Toast.makeText(this, "Error: No se encontraron los campos en el diseño XML", Toast.LENGTH_SHORT).show();
                    return;
                }

                String nombre = etNombre.getText().toString().trim();
                String telefono = etTelefono.getText().toString().trim();

                // 1. VALIDAMOS
                if (nombre.isEmpty()) {
                    etNombre.setError("El nombre es obligatorio");
                    etNombre.requestFocus();
                    return;
                }

                if (telefono.isEmpty()) {
                    etTelefono.setError("El teléfono es obligatorio");
                    etTelefono.requestFocus();
                    return;
                }

                // 2. ENVIAMOS LOS DATOS A TRAVÉS DEL INTENT
                Intent intent = new Intent(DatosActivity.this, DomicilioActivity.class);
                intent.putExtra("EXTRA_NOMBRE", nombre);
                intent.putExtra("EXTRA_TELEFONO", telefono);
                startActivity(intent);
            });
        }
    }
}