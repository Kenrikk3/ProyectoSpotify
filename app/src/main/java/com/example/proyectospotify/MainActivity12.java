package com.example.proyectospotify;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity12 extends AppCompatActivity {

    private RadioGroup rgP1, rgP3, rgP5;
    private Spinner spP2;
    private CheckBox cbP4LosVaguens, cbP4Clairo, cbP4Rusowski, cbP4BadBunny;
    private TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main12);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Enlace de vistas
        rgP1 = findViewById(R.id.rgPregunta1);
        spP2 = findViewById(R.id.spPregunta2);
        rgP3 = findViewById(R.id.rgPregunta3);
        cbP4LosVaguens = findViewById(R.id.cbP4LosVaguens);
        cbP4Clairo = findViewById(R.id.cbP4Clairo);
        cbP4Rusowski = findViewById(R.id.cbP4Rusowski);
        cbP4BadBunny = findViewById(R.id.cbP4BadBunny);
        rgP5 = findViewById(R.id.rgPregunta5);
        tvResultado = findViewById(R.id.tvResultadoTest);
        Button btnEvaluar = findViewById(R.id.btnEvaluarTest);
        Button btnReiniciar = findViewById(R.id.btnReiniciarTest);
        Button btnRegresar = findViewById(R.id.btnRegresar12);

        // Configuración del Spinner con opciones (Taller 8 y Rúbrica)
        String[] opcionesSpinner = {
                "-- Seleccione el género #1 --",
                "Reggaeton / Urbano",
                "Indie Pop / Indie Rock",
                "Salsa Romántica",
                "Música Clásica"
        };
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, opcionesSpinner);
        spP2.setAdapter(adapter);

        btnEvaluar.setOnClickListener(v -> evaluarTest());

        btnReiniciar.setOnClickListener(v -> {
            SoundHelper.playClick(this);
            reiniciarTest();
        });

        btnRegresar.setOnClickListener(v -> {
            SoundHelper.playNav(this);
            finish();
        });
    }

    private void evaluarTest() {
        SoundHelper.playClick(this);

        // Estructura de Control: DO-WHILE (Rúbrica: verificar cíclicamente que todas las preguntas estén respondidas)
        boolean todasRespondidas = true;
        int preguntaIndex = 1;
        do {
            if (preguntaIndex == 1 && rgP1.getCheckedRadioButtonId() == -1) {
                todasRespondidas = false;
            } else if (preguntaIndex == 2 && spP2.getSelectedItemPosition() == 0) {
                todasRespondidas = false;
            } else if (preguntaIndex == 3 && rgP3.getCheckedRadioButtonId() == -1) {
                todasRespondidas = false;
            } else if (preguntaIndex == 4 && (!cbP4LosVaguens.isChecked() && !cbP4Clairo.isChecked() && !cbP4Rusowski.isChecked() && !cbP4BadBunny.isChecked())) {
                todasRespondidas = false;
            } else if (preguntaIndex == 5 && rgP5.getCheckedRadioButtonId() == -1) {
                todasRespondidas = false;
            }
            preguntaIndex++;
        } while (preguntaIndex <= 5);

        if (!todasRespondidas) {
            SoundHelper.playError(this);
            Toast.makeText(this, "Por favor responda todas las preguntas", Toast.LENGTH_SHORT).show();
            new AlertDialog.Builder(this)
                    .setTitle("Preguntas Incompletas")
                    .setMessage("Debes responder todas las preguntas y seleccionar una opción en el desplegable (Spinner).")
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setPositiveButton("Entendido", null)
                    .show();
            return;
        }

        // Ponderación de 2 puntos por pregunta (Total 10 puntos)
        int[] puntosPregunta = new int[5];
        boolean[] aciertos = new boolean[5];

        // 1. Pregunta 1: Artista #1 -> Los Vaguens (rbP1Opcion2)
        if (rgP1.getCheckedRadioButtonId() == R.id.rbP1Opcion2) {
            puntosPregunta[0] = 2;
            aciertos[0] = true;
        } else {
            puntosPregunta[0] = 0;
            aciertos[0] = false;
        }

        // 2. Pregunta 2: Estructura de Control: SWITCH (Rúbrica y Taller 9)
        int posicionGenero = spP2.getSelectedItemPosition();
        switch (posicionGenero) {
            case 1: // Reggaeton
                puntosPregunta[1] = 0;
                aciertos[1] = false;
                break;
            case 2: // "Indie Pop / Indie Rock" (Respuesta Correcta)
                puntosPregunta[1] = 2;
                aciertos[1] = true;
                break;
            case 3: // Salsa Romántica
                puntosPregunta[1] = 0;
                aciertos[1] = false;
                break;
            case 4: // Música Clásica
                puntosPregunta[1] = 0;
                aciertos[1] = false;
                break;
            default:
                puntosPregunta[1] = 0;
                aciertos[1] = false;
                break;
        }

        // 3. Pregunta 3: Canción #1 -> California (rbP3Opcion1)
        if (rgP3.getCheckedRadioButtonId() == R.id.rbP3Opcion1) {
            puntosPregunta[2] = 2;
            aciertos[2] = true;
        } else {
            puntosPregunta[2] = 0;
            aciertos[2] = false;
        }

        // 4. Pregunta 4: CheckBoxes (Top 3: Los Vaguens, Clairo, Rusowski; NO Bad Bunny)
        if (cbP4LosVaguens.isChecked() && cbP4Clairo.isChecked() && cbP4Rusowski.isChecked() && !cbP4BadBunny.isChecked()) {
            puntosPregunta[3] = 2;
            aciertos[3] = true;
        } else {
            puntosPregunta[3] = 0;
            aciertos[3] = false;
        }

        // 5. Pregunta 5: Minutos -> 50,069 (rbP5Opcion2)
        if (rgP5.getCheckedRadioButtonId() == R.id.rbP5Opcion2) {
            puntosPregunta[4] = 2;
            aciertos[4] = true;
        } else {
            puntosPregunta[4] = 0;
            aciertos[4] = false;
        }

        // Estructura de Control: FOR (Rúbrica: cálculo total acumulativo)
        int notaTotal = 0;
        for (int i = 0; i < puntosPregunta.length; i++) {
            notaTotal += puntosPregunta[i];
        }

        // Estructura de Control: WHILE (Rúbrica: reporte de aciertos)
        StringBuilder reporte = new StringBuilder();
        int idx = 0;
        int totalAciertos = 0;
        while (idx < aciertos.length) {
            reporte.append("• Pregunta ").append(idx + 1).append(": ");
            if (aciertos[idx]) {
                reporte.append("CORRECTA (+2 pts)\n");
                totalAciertos++;
            } else {
                reporte.append("INCORRECTA (0 pts)\n");
            }
            idx++;
        }

        // Mostrar resultado en TextView
        String mensajeResultado = "Calificación: " + notaTotal + " / 10 pts (" + totalAciertos + " de 5 aciertos)";
        tvResultado.setText(mensajeResultado);

        if (notaTotal >= 8) {
            SoundHelper.playAccept(this);
            tvResultado.setTextColor(0xFF1ED760); // Verde Spotify
        } else {
            SoundHelper.playError(this);
            tvResultado.setTextColor(0xFFFF5252); // Rojo
        }

        // Mostrar AlertDialog informativo
        new AlertDialog.Builder(this)
                .setTitle("Resultado de la Evaluación")
                .setMessage("Tu nota final es: " + notaTotal + " / 10\n\nDesglose de tus respuestas:\n" + reporte +
                        (notaTotal >= 8 ? "\n¡Excelente conocimiento de tu Spotify Wrapped!" : "\n¡Puedes volver a intentarlo para mejorar tu puntuación!"))
                .setIcon(notaTotal >= 8 ? android.R.drawable.ic_dialog_info : android.R.drawable.ic_dialog_alert)
                .setPositiveButton("Aceptar", null)
                .show();
    }

    private void reiniciarTest() {
        rgP1.clearCheck();
        spP2.setSelection(0);
        rgP3.clearCheck();
        cbP4LosVaguens.setChecked(false);
        cbP4Clairo.setChecked(false);
        cbP4Rusowski.setChecked(false);
        cbP4BadBunny.setChecked(false);
        rgP5.clearCheck();
        tvResultado.setText("Responde las preguntas y presiona Evaluar.");
        tvResultado.setTextColor(0xFFFFEB3B);
        Toast.makeText(this, "Formulario reiniciado", Toast.LENGTH_SHORT).show();
    }
}
