package com.example.proyectospotify;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

public class MainActivity3 extends AppCompatActivity {

    private TextView tvUsuario;
    private MaterialButton btnMute;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main3);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Iniciar música de fondo del menú principal (Wrapped: plein_de_bisous - Clairo)
        SoundHelper.playBackgroundMusic(this, R.raw.plein_de_bisous);

        // Manejar botón atrás (Back) con opción de cerrar sesión o salir de la app
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                SoundHelper.playClick(MainActivity3.this);
                new AlertDialog.Builder(MainActivity3.this)
                        .setTitle("Salir o Cerrar Sesion")
                        .setMessage("¿Qué deseas hacer?")
                        .setIcon(R.drawable.salir)
                        .setPositiveButton("Cerrar Sesion", (dialog, which) -> {
                            SoundHelper.playAccept(MainActivity3.this);
                            SoundHelper.stopBackgroundMusic();
                            Toast.makeText(MainActivity3.this, "Sesion cerrada correctamente", Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(MainActivity3.this, MainActivity2.class);
                            startActivity(intent);
                            finish();
                        })
                        .setNeutralButton("Salir App", (dialog, which) -> {
                            SoundHelper.playClick(MainActivity3.this);
                            SoundHelper.stopBackgroundMusic();
                            finishAffinity();
                        })
                        .setNegativeButton("Cancelar", (dialog, which) -> {
                            SoundHelper.playClick(MainActivity3.this);
                        })
                        .show();
            }
        });

        tvUsuario = findViewById(R.id.textView10);
        Button btnResumen = findViewById(R.id.button);
        Button btnCanciones = findViewById(R.id.button2);
        Button btnGeneros = findViewById(R.id.button3);
        Button btnMinutos = findViewById(R.id.button4);
        Button btnArtistas = findViewById(R.id.button5);
        Button btnTest = findViewById(R.id.buttonTest);
        Button btnCreditos = findViewById(R.id.button7);
        Button btnLogout = findViewById(R.id.button8);
        Button btnSalir = findViewById(R.id.button9);
        btnMute = findViewById(R.id.buttonMute);

        actualizarIconoMute();

        if (btnMute != null) {
            btnMute.setOnClickListener(v -> {
                boolean silenciado = SoundHelper.toggleMute(this);
                actualizarIconoMute();
                if (silenciado) {
                    Toast.makeText(this, "Musica de fondo silenciada", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Musica de fondo activada", Toast.LENGTH_SHORT).show();
                }
            });
        }

        // Recibir parámetro de usuario (Taller 13: Pasos de valores entre Activity)
        String usuario = getIntent().getStringExtra("usuario");
        if (usuario != null && !usuario.isEmpty()) {
            tvUsuario.setText(usuario);
        }

        // Navegación con sonido para cada botón (Rúbrica: todos con sonido)
        btnResumen.setOnClickListener(v -> {
            SoundHelper.playNav(this);
            Intent intent = new Intent(MainActivity3.this, MainActivity4.class);
            startActivity(intent);
        });

        btnCanciones.setOnClickListener(v -> {
            SoundHelper.playNav(this);
            Intent intent = new Intent(MainActivity3.this, MainActivity5.class);
            startActivity(intent);
        });

        btnGeneros.setOnClickListener(v -> {
            SoundHelper.playNav(this);
            Intent intent = new Intent(MainActivity3.this, MainActivity6.class);
            startActivity(intent);
        });

        btnMinutos.setOnClickListener(v -> {
            SoundHelper.playNav(this);
            Intent intent = new Intent(MainActivity3.this, MainActivity7.class);
            startActivity(intent);
        });

        btnArtistas.setOnClickListener(v -> {
            SoundHelper.playNav(this);
            Intent intent = new Intent(MainActivity3.this, MainActivity8.class);
            startActivity(intent);
        });

        if (btnTest != null) {
            btnTest.setOnClickListener(v -> {
                SoundHelper.playNav(this);
                Intent intent = new Intent(MainActivity3.this, MainActivity12.class);
                startActivity(intent);
            });
        }

        btnCreditos.setOnClickListener(v -> {
            SoundHelper.playNav(this);
            Intent intent = new Intent(MainActivity3.this, MainActivity13.class);
            startActivity(intent);
        });

        // Botón Cierre de Sesión con confirmación (Rúbrica)
        btnLogout.setOnClickListener(v -> {
            SoundHelper.playClick(this);
            new AlertDialog.Builder(this)
                    .setTitle("Cerrar Sesion")
                    .setMessage("Esta seguro que desea cerrar la sesion actual?")
                    .setIcon(R.drawable.logout)
                    .setPositiveButton("Si, Salir", (dialog, which) -> {
                        SoundHelper.playAccept(this);
                        SoundHelper.stopBackgroundMusic();
                        Toast.makeText(this, "Sesion cerrada correctamente", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(MainActivity3.this, MainActivity2.class);
                        startActivity(intent);
                        finish();
                    })
                    .setNegativeButton("Cancelar", (dialog, which) -> SoundHelper.playClick(this))
                    .show();
        });

        // Botón Salir con confirmación (Rúbrica)
        btnSalir.setOnClickListener(v -> {
            SoundHelper.playClick(this);
            new AlertDialog.Builder(this)
                    .setTitle("Salir de la Aplicacion")
                    .setMessage("Desea salir completamente de Spotify Wrapped?")
                    .setIcon(R.drawable.salir)
                    .setPositiveButton("Salir", (dialog, which) -> {
                        SoundHelper.playClick(this);
                        SoundHelper.stopBackgroundMusic();
                        finishAffinity();
                    })
                    .setNegativeButton("Cancelar", (dialog, which) -> SoundHelper.playClick(this))
                    .show();
        });
    }

    private void actualizarIconoMute() {
        if (btnMute != null) {
            if (SoundHelper.isMuted()) {
                btnMute.setIconResource(R.drawable.ic_music_off);
                btnMute.setIconTintResource(android.R.color.holo_red_light);
            } else {
                btnMute.setIconResource(R.drawable.ic_music_note);
                btnMute.setIconTintResource(android.R.color.holo_green_light);
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        actualizarIconoMute();
        SoundHelper.playBackgroundMusic(this, R.raw.plein_de_bisous);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (isFinishing()) {
            SoundHelper.stopBackgroundMusic();
        }
    }
}
