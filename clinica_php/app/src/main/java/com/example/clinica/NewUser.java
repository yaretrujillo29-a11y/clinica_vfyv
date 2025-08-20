package com.example.clinica;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

public class NewUser extends AppCompatActivity implements View.OnClickListener {

    private EditText etNombre, etUsuario, etPass, etRol;
    private TextView tvTogglePass;
    private boolean isPassVisible = false;
    private Button btnGuardar;
    private ProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_user);

        etNombre = findViewById(R.id.et_nombre);
        etUsuario = findViewById(R.id.et_usuario);
        etPass = findViewById(R.id.et_password);
        etRol = findViewById(R.id.et_rol);
        tvTogglePass = findViewById(R.id.tv_toggle_password);
        btnGuardar = findViewById(R.id.btn_Guardar);
        progressDialog = new ProgressDialog(this);

        btnGuardar.setOnClickListener(this);

        tvTogglePass.setOnClickListener(v -> {
            if (isPassVisible) {
                etPass.setTransformationMethod(PasswordTransformationMethod.getInstance());
                tvTogglePass.setText("👁");
            } else {
                etPass.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                tvTogglePass.setText("🙈");
            }
            isPassVisible = !isPassVisible;
            etPass.setSelection(etPass.length());
        });
    }

    private void registroUser() {
        final String nombre = etNombre.getText().toString().trim();
        final String usuario = etUsuario.getText().toString().trim();
        final String pass = etPass.getText().toString().trim();
        final String rol = etRol.getText().toString().trim();

        if (TextUtils.isEmpty(nombre) || TextUtils.isEmpty(usuario) || TextUtils.isEmpty(pass) || TextUtils.isEmpty(rol)) {
            Toast.makeText(this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        progressDialog.setMessage("Registrando usuario...");
        progressDialog.show();

        StringRequest request = new StringRequest(Request.Method.POST, constantes.URL_REGISTRO_USER,
                response -> {
                    progressDialog.dismiss();
                    if (response.trim().equalsIgnoreCase("Datos insertados")) {
                        Toast.makeText(NewUser.this, "Usuario registrado correctamente", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(NewUser.this, MainActivity.class));
                        finish();
                    } else {
                        Toast.makeText(NewUser.this, "Error: " + response, Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    progressDialog.dismiss();
                    Toast.makeText(NewUser.this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                }) {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("nombre", nombre);
                params.put("usuario", usuario);
                params.put("pass", pass);
                params.put("rol", rol);
                return params;
            }
        };

        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(request);
    }

    @Override
    public void onClick(View v) {
        if (v == btnGuardar) {
            registroUser();
        }
    }
}