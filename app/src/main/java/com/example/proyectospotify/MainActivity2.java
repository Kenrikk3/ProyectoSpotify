package com.example.proyectospotify;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

     EditText etUsuario;
     EditText etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Enlace de componentes
        etUsuario = findViewById(R.id.editTextText);
        etPassword = findViewById(R.id.editTextTextPassword);
        Button btnIngresar = findViewById(R.id.button6);

        btnIngresar.setOnClickListener(v -> {
            SoundHelper.playClick(MainActivity2.this);
            validarLogin();
        });
    }

    public void validarLogin() {
        String usuario = etUsuario.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Estructura de control: IF para validación de campos vacíos (Rúbrica y Taller 12)
        if (usuario.isEmpty() || password.isEmpty()) {
            SoundHelper.playError(this);
            new AlertDialog.Builder(this)
                    .setTitle("Campos Incompletos")
                    .setMessage("Por favor ingrese su usuario y contraseña para continuar.")
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setPositiveButton("Aceptar", null)
                    .show();
            Toast.makeText(this, "Error: Debe llenar todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        // Validación estricta por parejas usuario/contraseña
        boolean credencialesValidas = false;

        if (usuario.equalsIgnoreCase("kenrikk") && password.equals("spotify2026")) {
            credencialesValidas = true;
        } else if (usuario.equalsIgnoreCase("spotify") && password.equals("1234")) {
            credencialesValidas = true;
        } else if (usuario.equalsIgnoreCase("admin") && password.equals("admin")) {
            credencialesValidas = true;
        }

        if (credencialesValidas) {
            SoundHelper.playAccept(this);
            Toast.makeText(this, "Bienvenido " + usuario + " - Inicio de sesion exitoso", Toast.LENGTH_LONG).show();

            // Navegación pasando el nombre de usuario (Taller 13: Pasos de valores entre Activity)
            Intent intent = new Intent(MainActivity2.this, MainActivity3.class);
            intent.putExtra("usuario", usuario);
            startActivity(intent);
            finish();
        } else {
            SoundHelper.playError(this);
            new AlertDialog.Builder(this)
                    .setTitle("Credenciales Incorrectas")
                    .setMessage("El usuario o la contrasena son incorrectos.\n\nPistas de acceso autorizadas:\n- Usuario: kenrikk | Clave: spotify2026\n- Usuario: spotify | Clave: 1234\n- Usuario: admin | Clave: admin")
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setPositiveButton("Reintentar", null)
                    .show();
            Toast.makeText(this, "Acceso Denegado: Credenciales no validas", Toast.LENGTH_SHORT).show();
        }
    }
}
