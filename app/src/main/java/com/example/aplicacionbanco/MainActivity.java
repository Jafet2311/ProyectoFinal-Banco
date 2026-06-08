package com.example.aplicacionbanco;

import android.os.Bundle;
import android.widget.TextView;
import java.util.List;

public class MainActivity extends BaseActivity {

    private TextView tvDatosGuardados;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setupDrawerAndToolbar(R.layout.activity_main, getString(R.string.title_main));

        tvDatosGuardados = findViewById(R.id.tv_datos_guardados);

        DatabaseHelper dbHelper = new DatabaseHelper(this);
        List<String> registros = dbHelper.getAllRegistros();

        if (!registros.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            sb.append("Listado de Registros:\n\n");
            for (String r : registros) {
                sb.append(r).append("\n");
            }
            tvDatosGuardados.setText(sb.toString());
        } else {
            tvDatosGuardados.setText("Bienvenido al Banco.\nNo se han encontrado registros previos.");
        }
    }
}