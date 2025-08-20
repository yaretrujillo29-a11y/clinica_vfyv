package com.example.clinica;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

public class AtenderPacienteActivity extends AppCompatActivity {

    TextView tvDatos;
    EditText etMedicamento, etObservacion, etHorario;
    Spinner spinnerHorario;
    Button btnGuardarCita;

    String nombre, apellidos, edad, sexo, contacto, padecimiento, folio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_atender_paciente);

        tvDatos = findViewById(R.id.tvDatos);
        etMedicamento = findViewById(R.id.etMedicamento);
        etHorario = findViewById(R.id.etHorario);
        etObservacion = findViewById(R.id.etObservacion);
        spinnerHorario = findViewById(R.id.spinnerHorario);
        btnGuardarCita = findViewById(R.id.btnGuardarCita);

        // Obtener datos del intent
        nombre = getIntent().getStringExtra("nombre");
        apellidos = getIntent().getStringExtra("apellidos");
        edad = getIntent().getStringExtra("edad");
        sexo = getIntent().getStringExtra("sexo");
        contacto = getIntent().getStringExtra("contacto");
        padecimiento = getIntent().getStringExtra("padecimiento");
        folio = getIntent().getStringExtra("folio");

        String datos = "Nombre: " + nombre + " " + apellidos + "\n" +
                "Edad: " + edad + "\n" +
                "Sexo: " + sexo + "\n" +
                "Contacto: " + contacto + "\n" +
                "Padecimiento: " + padecimiento + "\n" +
                "Folio: " + folio;

        tvDatos.setText(datos);

        // Opciones del spinner
        String[] opcionesHorario = {
                "Cada 4 horas",
                "Cada 6 horas",
                "Cada 8 horas",
                "Cada 12 horas",
                "Cada 24 horas",
                "Otro..."
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, opcionesHorario);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerHorario.setAdapter(adapter);

        spinnerHorario.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String seleccion = opcionesHorario[position];
                if ("Otro...".equals(seleccion)) {
                    etHorario.setVisibility(View.VISIBLE);
                    etHorario.setText("");
                } else {
                    etHorario.setVisibility(View.GONE);
                    etHorario.setText(seleccion); // Guarda la selección en el campo oculto
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });

        btnGuardarCita.setOnClickListener(v -> {
            String medicamento = etMedicamento.getText().toString().trim();
            String horario = etHorario.getText().toString().trim();
            String observacion = etObservacion.getText().toString().trim();

            if (TextUtils.isEmpty(medicamento) || TextUtils.isEmpty(horario)) {
                Toast.makeText(AtenderPacienteActivity.this, "Complete medicamento y horario", Toast.LENGTH_SHORT).show();
                return;
            }

            guardarCita(nombre, apellidos, edad, sexo, contacto, padecimiento, folio, medicamento, horario, observacion);
        });
    }

    private void guardarCita(String nombre, String apellidos, String edad, String sexo,
                             String contacto, String padecimiento, String folio,
                             String medicamento, String horario, String observacion) {

        String url = constantes.URL_GUARDAR_CITA;

        RequestQueue queue = Volley.newRequestQueue(this);

        StringRequest request = new StringRequest(Request.Method.POST, url,
                response -> {
                    Toast.makeText(AtenderPacienteActivity.this, response, Toast.LENGTH_LONG).show();
                    etMedicamento.setText("");
                    etHorario.setText("");
                    etObservacion.setText("");
                },
                error -> Toast.makeText(AtenderPacienteActivity.this, "Error al guardar cita", Toast.LENGTH_LONG).show()
        ) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("nombre", nombre);
                params.put("apellidos", apellidos);
                params.put("edad", edad);
                params.put("sexo", sexo);
                params.put("contacto", contacto);
                params.put("padecimiento", padecimiento);
                params.put("folio", folio);
                params.put("medicamento", medicamento);
                params.put("horario", horario);
                params.put("observacion", observacion);
                return params;
            }
        };

        queue.add(request);
    }
}
