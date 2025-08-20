package com.example.clinica;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class ver_citas extends AppCompatActivity {

    private RecyclerView recyclerView;
    private CitasAdapter adapter;
    private List<Citas> listaCitas;
    private ProgressBar progressBar;

    private ActivityResultLauncher<Intent> actualizarCitaLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ver_citas);

        recyclerView = findViewById(R.id.recyclerViewCitas);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        progressBar = findViewById(R.id.progressBarCitas);

        listaCitas = new ArrayList<>();
        adapter = new CitasAdapter(this, listaCitas, this::abrirActualizarCita);
        recyclerView.setAdapter(adapter);

        cargarCitas();

        actualizarCitaLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if(result.getResultCode() == RESULT_OK){
                        cargarCitas();
                    }
                }
        );
    }

    private void abrirActualizarCita(Citas cita){
        Intent intent = new Intent(this, ActualizarCitaActivity.class);
        intent.putExtra("id", cita.getId());
        intent.putExtra("nombre", cita.getNombre());
        intent.putExtra("apellidos", cita.getApellidos());
        intent.putExtra("edad", cita.getEdad());
        intent.putExtra("sexo", cita.getSexo());
        intent.putExtra("contacto", cita.getContacto());
        intent.putExtra("padecimiento", cita.getPadecimiento());
        intent.putExtra("folio", cita.getFolio());
        intent.putExtra("medicamento", cita.getMedicamento());
        intent.putExtra("horario", cita.getHorario());
        intent.putExtra("observacion", cita.getObservacion());
        intent.putExtra("estado", cita.getEstado_actual());
        actualizarCitaLauncher.launch(intent);
    }

    private void cargarCitas() {
        progressBar.setVisibility(View.VISIBLE);

        StringRequest request = new StringRequest(Request.Method.GET, constantes.URL_VER_CITAS,
                response -> {
                    progressBar.setVisibility(View.GONE);
                    try {
                        JSONArray array = new JSONArray(response);
                        listaCitas.clear();

                        for (int i = 0; i < array.length(); i++) {
                            JSONObject obj = array.getJSONObject(i);
                            Citas cita = new Citas(
                                    obj.getString("id"),
                                    obj.getString("nombre"),
                                    obj.getString("apellidos"),
                                    obj.getString("edad"),
                                    obj.getString("sexo"),
                                    obj.getString("contacto"),
                                    obj.getString("padecimiento"),
                                    obj.getString("folio"),
                                    obj.getString("medicamento"),
                                    obj.getString("horario"),
                                    obj.getString("observacion"),
                                    obj.getString("fecha_registro"),
                                    obj.optString("estado_actual", "Sin Revisar")
                            );
                            listaCitas.add(cita);
                        }

                        adapter.notifyDataSetChanged();
                    } catch (JSONException e) {
                        Toast.makeText(ver_citas.this, "Error al procesar los datos: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                        e.printStackTrace();
                    }
                },
                error -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(ver_citas.this, "Error en la conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                });

        Volley.newRequestQueue(this).add(request);
    }
}
