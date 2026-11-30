package com.example.proyectospotify;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

public class MainActivity5 extends AppCompatActivity {

    private MaterialButton btnMute;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main5);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Reproducir música de fondo de esta sección (Wrapped: desvelado_bobby_pulido)
        SoundHelper.playBackgroundMusic(this, R.raw.desvelado_bobby_pulido);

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

        Button btnSong1 = findViewById(R.id.button10);
        Button btnSong2 = findViewById(R.id.button11);
        Button btnSong3 = findViewById(R.id.button12);
        Button btnSong4 = findViewById(R.id.button13);
        Button btnRegresar = findViewById(R.id.btnRegresar5);

        // Canción 1: California (Los Vaguens) -> MainActivity9
        btnSong1.setOnClickListener(v -> {
            SoundHelper.playNav(this);
            Intent intent = new Intent(MainActivity5.this, MainActivity9.class);
            startActivity(intent);
        });

        // Canción 2: Ya no hay jardín (Los Vaguens) -> MainActivity10
        btnSong2.setOnClickListener(v -> {
            SoundHelper.playNav(this);
            Intent intent = new Intent(MainActivity5.this, MainActivity10.class);
            startActivity(intent);
        });

        // Canción 3: Ya es muy tarde (Los Pasteles Verdes) -> MainActivity11
        btnSong3.setOnClickListener(v -> {
            SoundHelper.playNav(this);
            Intent intent = new Intent(MainActivity5.this, MainActivity11.class);
            startActivity(intent);
        });

        // Canción 4: malibU (Rusowski) -> MainActivity14
        if (btnSong4 != null) {
            btnSong4.setOnClickListener(v -> {
                SoundHelper.playNav(this);
                Intent intent = new Intent(MainActivity5.this, MainActivity14.class);
                startActivity(intent);
            });
        }

        btnRegresar.setOnClickListener(v -> {
            SoundHelper.playNav(this);
            finish();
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
        SoundHelper.playBackgroundMusic(this, R.raw.desvelado_bobby_pulido);
    }
}
