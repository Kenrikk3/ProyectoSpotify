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

public class MainActivity4 extends AppCompatActivity {

    private MaterialButton btnMute;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main4);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Reproducir música de fondo de esta sección (Wrapped: las_noches_junior_h)
        SoundHelper.playBackgroundMusic(this, R.raw.las_noches_junior_h);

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

        Button btnRegresar = findViewById(R.id.btnRegresar4);
        Button btnCalculo = findViewById(R.id.btnCalculo4);

        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> {
                SoundHelper.playNav(this);
                finish();
            });
        }

        if (btnCalculo != null) {
            btnCalculo.setOnClickListener(v -> {
                SoundHelper.playClick(this);

                // Estructura de Control: WHILE (Rúbrica)
                int minutosTotales = 50069;
                int horas = 0;
                int tempMin = minutosTotales;
                while (tempMin >= 60) {
                    horas++;
                    tempMin -= 60;
                }

                int dias = 0;
                int tempHoras = horas;
                while (tempHoras >= 24) {
                    dias++;
                    tempHoras -= 24;
                }

                // Estructura de Control: FOR (Rúbrica)
                String[] topCanciones = {"California", "Ya no hay jardin", "Ya es muy tarde", "malibU", "Las noches"};
                StringBuilder ranking = new StringBuilder();
                for (int i = 0; i < topCanciones.length; i++) {
                    ranking.append((i + 1)).append(". ").append(topCanciones[i]).append("\n");
                }

                new AlertDialog.Builder(this)
                        .setTitle("Analisis de Tu Año Musical")
                        .setMessage("Tiempo total: " + minutosTotales + " minutos.\n" +
                                "Equivale exactamente a:\n" +
                                "- " + dias + " dias\n- " + tempHoras + " horas\n- " + tempMin + " minutos ininterrumpidos de musica.\n\n" +
                                "Top 5 Canciones mas escuchadas:\n" + ranking)
                        .setIcon(R.drawable.resumengeneral)
                        .setPositiveButton("Genial", null)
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
        SoundHelper.playBackgroundMusic(this, R.raw.las_noches_junior_h);
    }
}
