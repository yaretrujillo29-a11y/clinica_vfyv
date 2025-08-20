package com.example.clinica;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.*;
import com.android.volley.toolbox.*;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    EditText etUsuario, etPassword;
    Button btnLogin, btnRegistrarse; // <-- botón agregado
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etUsuario = findViewById(R.id.et_usuario);
        etPassword = findViewById(R.id.et_password);
        btnLogin = findViewById(R.id.btn_login);
        btnRegistrarse = findViewById(R.id.btn_registrarse); // <-- vincular el botón nuevo
        progressBar = findViewById(R.id.progressBar);

        btnLogin.setOnClickListener(v -> {
            String usuario = etUsuario.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();

            if (TextUtils.isEmpty(usuario) || TextUtils.isEmpty(pass)) {
                Toast.makeText(this, "Rellena todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            login(usuario, pass);
        });

        // Acción para el botón de "No estoy registrado"
        btnRegistrarse.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, NewUser.class);
            startActivity(intent);
        });
    }

    private void login(String usuario, String pass) {
        progressBar.setVisibility(View.VISIBLE);

        StringRequest request = new StringRequest(Request.Method.POST, constantes.URL_LOGIN,
                response -> {
                    progressBar.setVisibility(View.GONE);
                    try {
                        JSONObject json = new JSONObject(response);
                        String estado = json.getString("estado");
                        if (estado.equals("ok")) {
                            String rol = json.getString("rol");

                            Toast.makeText(this, "Bienvenido " + rol, Toast.LENGTH_SHORT).show();

                            if (rol.equalsIgnoreCase("doctor")) {
                                startActivity(new Intent(this, citaspacientes.class));
                            } else if (rol.equalsIgnoreCase("enfermera")) {
                                startActivity(new Intent(this, registropacientes.class));
                            } else {
                                Toast.makeText(this, "Rol no reconocido", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            Toast.makeText(this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show();
                        }
                    } catch (Exception e) {
                        Toast.makeText(this, "Error al procesar: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(this, "Error de red: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("usuario", usuario);
                params.put("pass", pass);
                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(request);
    }
}