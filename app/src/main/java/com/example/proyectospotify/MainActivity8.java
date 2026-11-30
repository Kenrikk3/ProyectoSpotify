package com.example.proyectospotify;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

public class MainActivity8 extends AppCompatActivity {

    private MaterialButton btnMute;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main8);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Música de fondo de la sección Artistas (Wrapped: malibu_sound)
        SoundHelper.playBackgroundMusic(this, R.raw.malibu_sound);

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

        Button btnRegresar = findViewById(R.id.btnRegresar8);
        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> {
                SoundHelper.playNav(this);
                finish();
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
        SoundHelper.playBackgroundMusic(this, R.raw.malibu_sound);
    }
}
