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

public class MainActivity6 extends AppCompatActivity {

    private MaterialButton btnMute;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main6);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Música de fondo de la sección Géneros (Wrapped: nene_mitu)
        SoundHelper.playBackgroundMusic(this, R.raw.nene_mitu);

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

        Button btnRegresar = findViewById(R.id.btnRegresar6);
        Button btnExplicar = findViewById(R.id.btnExplicarGenero);

        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> {
                SoundHelper.playNav(this);
                finish();
            });
        }

        if (btnExplicar != null) {
            btnExplicar.setOnClickListener(v -> {
                SoundHelper.playClick(this);
                String[] generos = {
                        "1. Indie Pop",
                        "2. Balada Romantica",
                        "3. Balada Rock",
                        "4. Folk Acustico",
                        "5. Dream Pop"
                };

                new AlertDialog.Builder(this)
                        .setTitle("Seleccione un Genero Musical")
                        .setItems(generos, (dialog, which) -> {
                            SoundHelper.playAccept(this);
                            String descripcion;

                            // Estructura de Control: SWITCH (Rúbrica y Taller 9)
                            switch (which) {
                                case 0:
                                    descripcion = "Indie Pop: Tu genero numero 1. Caracterizado por melodias contagiosas, guitarras brillantes y una produccion independiente e innovadora.";
                                    break;
                                case 1:
                                    descripcion = "Balada Romantica: Letras poeticas y emotivas sobre el amor y la nostalgia, destacando agrupaciones como Los Pasteles Verdes.";
                                    break;
                                case 2:
                                    descripcion = "Balada Rock: Fusion de la fuerza del rock clasico con baladas apasionadas y solos de guitarra expresivos.";
                                    break;
                                case 3:
                                    descripcion = "Folk Acustico: Sonidos organicos, cuerdas suaves y una atmosfera intima y reflexiva.";
                                    break;
                                case 4:
                                    descripcion = "Dream Pop: Texturas envolventes, sintetizadores vaporosos y voces etereas como las de Clairo y Rusowski.";
                                    break;
                                default:
                                    descripcion = "Genero musical variado dentro de tu Spotify Wrapped.";
                                    break;
                            }

                            new AlertDialog.Builder(this)
                                    .setTitle(generos[which])
                                    .setMessage(descripcion)
                                    .setIcon(R.drawable.topgeneros)
                                    .setPositiveButton("Entendido", null)
                                    .show();
                        })
                        .setNegativeButton("Cerrar", null)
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
        SoundHelper.playBackgroundMusic(this, R.raw.nene_mitu);
    }
}
