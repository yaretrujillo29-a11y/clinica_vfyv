package com.example.clinica;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.*;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class registropacientes extends AppCompatActivity implements View.OnClickListener {

    private EditText etNombre, etApellidos, etEdad, etContacto, etPadecimiento, etFolio;
    private Spinner spinnerSexo;
    private Button btnGuardar;
    private ProgressDialog progressDialog;

    private RecyclerView recyclerPacientes;
    private PacienteAdapter adapter;
    private List<Paciente> listaPacientes;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registropacientes);

        etNombre = findViewById(R.id.et_nombre);
        etApellidos = findViewById(R.id.et_apellidos);
        etEdad = findViewById(R.id.et_edad);
        spinnerSexo = findViewById(R.id.spinner_sexo);
        etContacto = findViewById(R.id.et_contacto);
        etPadecimiento = findViewById(R.id.et_padecimiento);
        etFolio = findViewById(R.id.et_folio);

        btnGuardar = findViewById(R.id.btn_guardar);
        progressDialog = new ProgressDialog(this);

        btnGuardar.setOnClickListener(this);

        ArrayAdapter<CharSequence> adapterSpinner = ArrayAdapter.createFromResource(this,
                R.array.opciones_sexo, android.R.layout.simple_spinner_item);
        adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSexo.setAdapter(adapterSpinner);

        recyclerPacientes = findViewById(R.id.recyclerPacientes);
        recyclerPacientes.setLayoutManager(new LinearLayoutManager(this));
        listaPacientes = new ArrayList<>();
        adapter = new PacienteAdapter(listaPacientes);
        recyclerPacientes.setAdapter(adapter);

        cargarPacientes();
    }

    private void registroPaciente() {
        final String nombre = etNombre.getText().toString().trim();
        final String apellidos = etApellidos.getText().toString().trim();
        final String edadStr = etEdad.getText().toString().trim();
        final String sexo = spinnerSexo.getSelectedItem().toString();
        final String contacto = etContacto.getText().toString().trim();
        final String padecimiento = etPadecimiento.getText().toString().trim();
        final String folio = etFolio.getText().toString().trim();

        if (TextUtils.isEmpty(nombre) || TextUtils.isEmpty(apellidos) || TextUtils.isEmpty(edadStr) ||
                TextUtils.isEmpty(contacto) || TextUtils.isEmpty(padecimiento) || TextUtils.isEmpty(folio)) {
            Toast.makeText(this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        final int edad;
        try {
            edad = Integer.parseInt(edadStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Edad inválida", Toast.LENGTH_SHORT).show();
            return;
        }

        progressDialog.setMessage("Registrando paciente...");
        progressDialog.show();

        String url = constantes.URL_REGISTRO_PACIENTE;

        StringRequest request = new StringRequest(Request.Method.POST, url,
                response -> {
                    progressDialog.dismiss();
                    if (response.contains("success")) {
                        Toast.makeText(registropacientes.this, "Paciente registrado correctamente", Toast.LENGTH_SHORT).show();
                        limpiarCampos();
                        cargarPacientes();
                    } else {
                        Toast.makeText(registropacientes.this, "Error en el registro: " + response, Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    progressDialog.dismiss();
                    Toast.makeText(registropacientes.this, "Error en la conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("nombre", nombre);
                params.put("apellidos", apellidos);
                params.put("edad", String.valueOf(edad));
                params.put("sexo", sexo);
                params.put("contacto", contacto);
                params.put("padecimiento", padecimiento);
                params.put("folio", folio);
                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(request);
    }

    private void limpiarCampos() {
        etNombre.setText("");
        etApellidos.setText("");
        etEdad.setText("");
        spinnerSexo.setSelection(0);
        etContacto.setText("");
        etPadecimiento.setText("");
        etFolio.setText("");
    }

    private void cargarPacientes() {
        String url = constantes.URL_OBTENER_PACIENTES;

        StringRequest request = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONArray array = new JSONArray(response);
                        listaPacientes.clear();
                        for (int i = 0; i < array.length(); i++) {
                            JSONObject obj = array.getJSONObject(i);
                            Paciente p = new Paciente(
                                    obj.getString("nombre"),
                                    obj.getString("apellidos"),
                                    obj.getString("edad"),
                                    obj.getString("sexo"),
                                    obj.getString("contacto"),
                                    obj.getString("padecimiento"),
                                    obj.getString("folio")
                            );
                            listaPacientes.add(p);
                        }
                        adapter.notifyDataSetChanged();
                    } catch (JSONException e) {
                        Toast.makeText(this, "Error al procesar datos", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error en la conexión", Toast.LENGTH_SHORT).show());

        Volley.newRequestQueue(this).add(request);
    }

    @Override
    public void onClick(View v) {
        if (v == btnGuardar) {
            registroPaciente();
        }
    }
}