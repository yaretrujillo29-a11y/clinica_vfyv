package com.example.clinica;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

public class EditarCitaActivity extends AppCompatActivity {

    TextView tvId;
    EditText etNombre, etApellidos, etEdad, etSexo, etContacto,
            etPadecimiento, etFolio, etMedicamento, etHorario, etObservacion;
    Button btnEditar;

    String url = "http://192.168.1.248/clinica/editar_cita.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar_cita);

        tvId = findViewById(R.id.tvId);
        etNombre = findViewById(R.id.etNombre);
        etApellidos = findViewById(R.id.etApellidos);
        etEdad = findViewById(R.id.etEdad);
        etSexo = findViewById(R.id.etSexo);
        etContacto = findViewById(R.id.etContacto);
        etPadecimiento = findViewById(R.id.etPadecimiento);
        etFolio = findViewById(R.id.etFolio);
        etMedicamento = findViewById(R.id.etMedicamento);
        etHorario = findViewById(R.id.etHorario);
        etObservacion = findViewById(R.id.etObservacion);
        btnEditar = findViewById(R.id.btnEditar);

        // Recibe el ID desde la lista (RecyclerView)
        String citaId = getIntent().getStringExtra("id");
        if (citaId != null) tvId.setText(citaId);

        btnEditar.setOnClickListener(v -> editarCita(
                tvId.getText().toString(),
                etNombre.getText().toString(),
                etApellidos.getText().toString(),
                etEdad.getText().toString(),
                etSexo.getText().toString(),
                etContacto.getText().toString(),
                etPadecimiento.getText().toString(),
                etFolio.getText().toString(),
                etMedicamento.getText().toString(),
                etHorario.getText().toString(),
                etObservacion.getText().toString()
        ));
    }

    private void editarCita(String id, String nombre, String apellidos, String edad,
                            String sexo, String contacto, String padecimiento,
                            String folio, String medicamento, String horario, String observacion) {

        StringRequest request = new StringRequest(Request.Method.POST, url,
                response -> Toast.makeText(this, "Respuesta: " + response, Toast.LENGTH_SHORT).show(),
                error -> Toast.makeText(this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show()
        ) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("id", id);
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
        Volley.newRequestQueue(this).add(request);
    }
}
