package com.example.proyectospotify;

import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.MediaController;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity10 extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private VideoView videoView;
    private TextView tvEstadoAudio, tvEstadoVideo;
    private Button btnPlayAudio, btnPauseAudio, btnStopAudio;
    private Button btnPlayVideo, btnPauseVideo, btnRegresar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main10);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Asegurar que la música de fondo de las secciones se detenga para escuchar este tema
        SoundHelper.stopBackgroundMusic();

        // Enlace de vistas
        tvEstadoAudio = findViewById(R.id.tvEstadoAudio10);
        tvEstadoVideo = findViewById(R.id.tvEstadoVideo10);
        btnPlayAudio = findViewById(R.id.btnPlayAudio10);
        btnPauseAudio = findViewById(R.id.btnPauseAudio10);
        btnStopAudio = findViewById(R.id.btnStopAudio10);
        btnPlayVideo = findViewById(R.id.btnPlayVideo10);
        btnPauseVideo = findViewById(R.id.btnPauseVideo10);
        btnRegresar = findViewById(R.id.btnRegresar10);
        videoView = findViewById(R.id.videoView10);

        // 1. Configuración de MediaPlayer (Audio MP3)
        mediaPlayer = MediaPlayer.create(this, R.raw.ya_no_hay_jardin_mp3);
        if (mediaPlayer != null) {
            mediaPlayer.setOnCompletionListener(mp -> {
                tvEstadoAudio.setText("Estado: Cancion finalizada");
            });
        }

        btnPlayAudio.setOnClickListener(v -> {
            SoundHelper.playClick(this);
            // Si el video está reproduciéndose, pausarlo
            if (videoView != null && videoView.isPlaying()) {
                videoView.pause();
                tvEstadoVideo.setText("Video en pausa (se activo el audio)");
            }
            if (mediaPlayer != null) {
                if (!mediaPlayer.isPlaying()) {
                    mediaPlayer.start();
                    tvEstadoAudio.setText("Estado: Reproduciendo musica");
                    Toast.makeText(this, "Reproduciendo Ya no hay jardin - Los Vaguens", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnPauseAudio.setOnClickListener(v -> {
            SoundHelper.playClick(this);
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
                tvEstadoAudio.setText("Estado: Audio en pausa");
                Toast.makeText(this, "Musica en pausa", Toast.LENGTH_SHORT).show();
            }
        });

        btnStopAudio.setOnClickListener(v -> {
            SoundHelper.playClick(this);
            if (mediaPlayer != null) {
                mediaPlayer.pause();
                mediaPlayer.seekTo(0);
                tvEstadoAudio.setText("Estado: Audio detenido");
                Toast.makeText(this, "Musica reiniciada", Toast.LENGTH_SHORT).show();
            }
        });

        // 2. Configuración de VideoView (Videoclip MP4)
        String videoPath = "android.resource://" + getPackageName() + "/" + R.raw.ya_no_hay_jardin_videoclip;
        Uri videoUri = Uri.parse(videoPath);
        videoView.setVideoURI(videoUri);

        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(videoView);
        videoView.setMediaController(mediaController);

        videoView.setOnPreparedListener(mp -> {
            tvEstadoVideo.setText("Videoclip listo para reproducir");
        });

        videoView.setOnCompletionListener(mp -> {
            tvEstadoVideo.setText("Videoclip finalizado");
        });

        btnPlayVideo.setOnClickListener(v -> {
            SoundHelper.playClick(this);
            // Pausar audio si se reproduce video
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
                tvEstadoAudio.setText("Estado: En pausa (se activo el video)");
            }
            videoView.start();
            tvEstadoVideo.setText("Reproduciendo videoclip oficial");
            Toast.makeText(this, "Reproduciendo Videoclip Ya no hay jardin", Toast.LENGTH_SHORT).show();
        });

        btnPauseVideo.setOnClickListener(v -> {
            SoundHelper.playClick(this);
            if (videoView.isPlaying()) {
                videoView.pause();
                tvEstadoVideo.setText("Videoclip en pausa");
                Toast.makeText(this, "Video en pausa", Toast.LENGTH_SHORT).show();
            }
        });

        // Botón Regresar
        btnRegresar.setOnClickListener(v -> {
            SoundHelper.playNav(this);
            finish();
        });
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
        }
        if (videoView != null && videoView.isPlaying()) {
            videoView.pause();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
        if (videoView != null) {
            videoView.stopPlayback();
        }
    }
}
