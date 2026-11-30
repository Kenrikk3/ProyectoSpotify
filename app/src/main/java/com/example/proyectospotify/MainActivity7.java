package com.example.proyectospotify;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

public class MainActivity7 extends AppCompatActivity {

    private MaterialButton btnMute;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main7);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Música de fondo de la sección Minutos (Wrapped: california_mp3)
        SoundHelper.playBackgroundMusic(this, R.raw.california_mp3);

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

        Button btnRegresar = findViewById(R.id.btnRegresar7);
        Button btnCalcular = findViewById(R.id.btnCalcularMinutos);

        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> {
                SoundHelper.playNav(this);
                finish();
            });
        }

        if (btnCalcular != null) {
            btnCalcular.setOnClickListener(v -> {
                SoundHelper.playClick(this);

                // Estructura de Control: DO - WHILE (Rúbrica y Taller 10)
                int minutos = 50069;
                int contadorHoras = 0;
                int acumulador = minutos;

                if (acumulador >= 60) {
                    do {
                        contadorHoras++;
                        acumulador -= 60;
                    } while (acumulador >= 60);
                }

                int contadorDias = 0;
                int tempHoras = contadorHoras;
                if (tempHoras >= 24) {
                    do {
                        contadorDias++;
                        tempHoras -= 24;
                    } while (tempHoras >= 24);
                }

                new AlertDialog.Builder(this)
                        .setTitle("Desglose Musical de Escucha")
                        .setMessage("Total acumulado: " + minutos + " minutos.\n\n" +
                                "Tu tiempo en detalle:\n" +
                                "- Horas totales: " + contadorHoras + " hrs\n" +
                                "- Dias completos: " + contadorDias + " dias\n" +
                                "- Horas restantes: " + tempHoras + " hrs\n" +
                                "- Minutos restantes: " + acumulador + " min\n\n" +
                                "Superas al 90% de los usuarios de Spotify a nivel mundial!")
                        .setIcon(R.drawable.topminutos)
                        .setPositiveButton("Aceptar", null)
                        .show();
            });
        }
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
        SoundHelper.playBackgroundMusic(this, R.raw.california_mp3);
    }
}
