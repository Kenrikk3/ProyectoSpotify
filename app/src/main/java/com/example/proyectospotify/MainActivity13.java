package com.example.proyectospotify;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity13 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main13);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnRegresar = findViewById(R.id.btnRegresar13);
        Button btnVolverMenu = findViewById(R.id.btnVolverMenu13);
        ImageView ivCodigoQR = findViewById(R.id.ivCodigoQR);

        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> {
                SoundHelper.playNav(this);
                finish();
            });
        }

        if (btnVolverMenu != null) {
            btnVolverMenu.setOnClickListener(v -> {
                SoundHelper.playNav(this);
                Toast.makeText(this, "Volviendo al Menú Principal", Toast.LENGTH_SHORT).show();
                finish();
            });
        }

        if (ivCodigoQR != null) {
            ivCodigoQR.setOnClickListener(v -> {
                SoundHelper.playClick(this);
                Toast.makeText(this, "Abriendo enlace del proyecto...", Toast.LENGTH_SHORT).show();
                try {
                    Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/"));
                    startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
        }
    }
}
