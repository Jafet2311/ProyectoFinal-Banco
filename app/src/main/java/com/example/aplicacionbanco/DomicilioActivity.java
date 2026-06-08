package com.example.aplicacionbanco;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class DomicilioActivity extends BaseActivity {

    private EditText etCalle;
    private EditText etCodigoPostal;

    private String nombreRecibido = "";
    private String telefonoRecibido = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setupDrawerAndToolbar(R.layout.domicilio, getString(R.string.title_domicilio));

        etCalle = findViewById(R.id.et_calle);
        etCodigoPostal = findViewById(R.id.et_codigo_postal);
        Button btnContinuar = findViewById(R.id.btn_continuar);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            nombreRecibido = extras.getString("EXTRA_NOMBRE", "");
            telefonoRecibido = extras.getString("EXTRA_TELEFONO", "");
        }

        if (btnContinuar != null) {
            btnContinuar.setOnClickListener(v -> {

                if (etCalle == null || etCodigoPostal == null) {
                    Toast.makeText(this, "Error: No se encontraron los campos en el diseño XML", Toast.LENGTH_SHORT).show();
                    return;
                }

                String calle = etCalle.getText().toString().trim();
                String cp = etCodigoPostal.getText().toString().trim();

                // 1. VALIDAMOS
                if (calle.isEmpty()) {
                    etCalle.setError("La calle es obligatoria");
                    etCalle.requestFocus();
                    return;
                }

                if (cp.isEmpty()) {
                    etCodigoPostal.setError("El código postal es obligatorio");
                    etCodigoPostal.requestFocus();
                    return;
                }

                // 2. ENVIAR DATOS
                Intent intent = new Intent(DomicilioActivity.this, IngresosActivity.class);
                intent.putExtra("EXTRA_NOMBRE", nombreRecibido);
                intent.putExtra("EXTRA_TELEFONO", telefonoRecibido);
                intent.putExtra("EXTRA_CALLE", calle);
                intent.putExtra("EXTRA_CP", cp);
                startActivity(intent);
            });
        }
    }
}