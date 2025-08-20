package com.example.clinica;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class ActualizarCitaActivity extends AppCompatActivity {

    private TextView tvNombreHistorial, tvFolioHistorial, tvMedicamentoHistorial, tvObservacionHistorial, tvEstadoHistorial;
    private TextView tvTituloSeguimiento, tvMedicamentoNuevoHistorial, tvObservacionNuevaHistorial;
    private EditText etMedicamentoNuevo, etObservacionNueva;
    private Spinner spinnerEstado;
    private Button btnGuardarSeguimiento;

    private String idCita;

    private RequestQueue queue;
    private ProgressDialog progress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_actualizar_cita);

        // Vistas historial inicial
        tvNombreHistorial = findViewById(R.id.tvNombreHistorial);
        tvFolioHistorial = findViewById(R.id.tvFolioHistorial);
        tvMedicamentoHistorial = findViewById(R.id.tvMedicamentoHistorial);
        tvObservacionHistorial = findViewById(R.id.tvObservacionHistorial);
        tvEstadoHistorial = findViewById(R.id.tvEstadoHistorial);

        // Vistas seguimiento previo (ocultas por defecto)
        tvTituloSeguimiento = findViewById(R.id.tvTituloSeguimiento);
        tvMedicamentoNuevoHistorial = findViewById(R.id.tvMedicamentoNuevoHistorial);
        tvObservacionNuevaHistorial = findViewById(R.id.tvObservacionNuevaHistorial);

        // Formulario seguimiento
        etMedicamentoNuevo = findViewById(R.id.etMedicamentoNuevo);
        etObservacionNueva = findViewById(R.id.etObservacionNueva);
        spinnerEstado = findViewById(R.id.spinnerEstado);
        btnGuardarSeguimiento = findViewById(R.id.btnGuardarSeguimiento);

        queue = Volley.newRequestQueue(this);

        // Spinner sin usar resources (evita 'estados_array')
        ArrayAdapter<String> adapterSpinner = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                new String[]{"Sin Revisar", "Mejorando", "Estable", "Grave", "Recuperado"}
        );
        adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerEstado.setAdapter(adapterSpinner);

        // Id de la cita
        idCita = getIntent().getStringExtra("id");
        if (idCita == null || idCita.trim().isEmpty()) {
            Toast.makeText(this, "No se recibió el id de la cita", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        // Cargar datos desde el servidor (incluye nuevos campos)
        cargarDatosCita();

        // Guardar seguimiento
        btnGuardarSeguimiento.setOnClickListener(v -> guardarSeguimiento());
    }

    private void cargarDatosCita() {
        progress = ProgressDialog.show(this, "Cargando", "Espere...", true, false);

        String url = constantes.ROOT_URL + "ver_cita.php?id=" + idCita;

        JsonObjectRequest req = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                response -> {
                    if (progress != null) progress.dismiss();
                    try {
                        // Iniciales
                        String nombre = response.optString("nombre", "");
                        String folio = response.optString("folio", "");
                        String medicamento = response.optString("medicamento", "");
                        String observacion = response.optString("observacion", "");
                        String estadoActual = response.optString("estado_actual", "Sin Revisar");

                        tvNombreHistorial.setText("Nombre: " + nombre);
                        tvFolioHistorial.setText("Folio: " + folio);
                        tvMedicamentoHistorial.setText("Medicamento inicial: " + medicamento);
                        tvObservacionHistorial.setText("Observaciones iniciales: " + observacion);
                        tvEstadoHistorial.setText("Estado actual: " + estadoActual);

                        // Seleccionar el estado actual en el spinner
                        setSpinnerToValue(spinnerEstado, estadoActual);

                        // Nuevo seguimiento (mostrar solo si hay datos)
                        String medNuevo = safe(response.optString("medicamento_nuevo", ""));
                        String obsNueva = safe(response.optString("observacion_nueva", ""));

                        boolean hayMedNuevo = medNuevo.length() > 0;
                        boolean hayObsNueva = obsNueva.length() > 0;

                        tvTituloSeguimiento.setVisibility((hayMedNuevo || hayObsNueva) ? View.VISIBLE : View.GONE);

                        if (hayMedNuevo) {
                            tvMedicamentoNuevoHistorial.setText("Nuevo medicamento: " + medNuevo);
                            tvMedicamentoNuevoHistorial.setVisibility(View.VISIBLE);
                        } else {
                            tvMedicamentoNuevoHistorial.setVisibility(View.GONE);
                        }

                        if (hayObsNueva) {
                            tvObservacionNuevaHistorial.setText("Nueva observación: " + obsNueva);
                            tvObservacionNuevaHistorial.setVisibility(View.VISIBLE);
                        } else {
                            tvObservacionNuevaHistorial.setVisibility(View.GONE);
                        }

                    } catch (Exception e) {
                        Toast.makeText(this, "Error al procesar datos: " + e.getMessage(), Toast.LENGTH_LONG).show();
                    }
                },
                error -> {
                    if (progress != null) progress.dismiss();
                    Toast.makeText(this, "Error de red: " + error.getMessage(), Toast.LENGTH_LONG).show();
                }
        );

        queue.add(req);
    }

    private void guardarSeguimiento() {
        progress = ProgressDialog.show(this, "Guardando", "Espere...", true, false);

        String url = constantes.ROOT_URL + "actualizar_seguimiento.php";

        StringRequest req = new StringRequest(
                Request.Method.POST,
                url,
                response -> {
                    if (progress != null) progress.dismiss();
                    Toast.makeText(this, "Seguimiento guardado", Toast.LENGTH_SHORT).show();
                    // Devolvemos RESULT_OK para que ver_citas recargue al volver
                    setResult(RESULT_OK);
                    finish();
                },
                error -> {
                    if (progress != null) progress.dismiss();
                    Toast.makeText(this, "Error: " + error.getMessage(), Toast.LENGTH_LONG).show();
                }
        ) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> p = new HashMap<>();
                p.put("id", idCita);
                p.put("medicamento_nuevo", etMedicamentoNuevo.getText().toString().trim());
                p.put("observacion_nueva", etObservacionNueva.getText().toString().trim());
                p.put("estado_actual", spinnerEstado.getSelectedItem().toString());
                return p;
            }
        };

        queue.add(req);
    }

    private void setSpinnerToValue(Spinner spinner, String value) {
        for (int i = 0; i < spinner.getCount(); i++) {
            if (spinner.getItemAtPosition(i).toString().equalsIgnoreCase(value)) {
                spinner.setSelection(i, false);
                return;
            }
        }
    }

    // Trata "null" (texto) y null como vacío
    private String safe(String s) {
        if (s == null) return "";
        String t = s.trim();
        if (t.equalsIgnoreCase("null")) return "";
        return t;
    }
}
