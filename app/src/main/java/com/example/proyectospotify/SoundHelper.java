package com.example.proyectospotify;

import android.content.Context;
import android.media.MediaPlayer;

public class SoundHelper {

    private static MediaPlayer backgroundPlayer;
    private static int currentBgResId = -1;
    private static boolean isMuted = false;

    // Efectos de sonido 100% robustos e instantáneos para botones, splash y navegación
    public static void playClick(Context context) {
        playSoundEffect(context, R.raw.snd_btn_press);
    }

    public static void playNav(Context context) {
        playSoundEffect(context, R.raw.snd_nav);
    }

    public static void playAccept(Context context) {
        playSoundEffect(context, R.raw.snd_accept);
    }

    public static void playError(Context context) {
        playSoundEffect(context, R.raw.snd_error);
    }

    public static void playChime(Context context) {
        playSoundEffect(context, R.raw.snd_chime);
    }

    private static void playSoundEffect(Context context, int rawResId) {
        if (context == null) return;
        try {
            MediaPlayer mp = MediaPlayer.create(context.getApplicationContext(), rawResId);
            if (mp != null) {
                mp.setVolume(0.6f, 0.6f);
                mp.setOnCompletionListener(MediaPlayer::release);
                mp.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================================================================
    // GESTIÓN DE MÚSICA DE FONDO (ESTILO SPOTIFY WRAPPED)
    // =========================================================================

    public static void playBackgroundMusic(Context context, int musicResId) {
        if (context == null) return;
        try {
            if (backgroundPlayer != null) {
                if (currentBgResId == musicResId && backgroundPlayer.isPlaying()) {
                    if (isMuted) {
                        backgroundPlayer.pause();
                    }
                    return; // Ya está sonando esta misma canción
                }
                stopBackgroundMusic();
            }

            currentBgResId = musicResId;
            backgroundPlayer = MediaPlayer.create(context.getApplicationContext(), musicResId);
            if (backgroundPlayer != null) {
                backgroundPlayer.setLooping(true);
                backgroundPlayer.setVolume(0.40f, 0.40f);

                if (!isMuted) {
                    backgroundPlayer.start();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void stopBackgroundMusic() {
        try {
            if (backgroundPlayer != null) {
                try {
                    if (backgroundPlayer.isPlaying()) {
                        backgroundPlayer.stop();
                    }
                } catch (Exception ignored) {}
                try {
                    backgroundPlayer.reset();
                } catch (Exception ignored) {}
                try {
                    backgroundPlayer.release();
                } catch (Exception ignored) {}
                backgroundPlayer = null;
            }
            currentBgResId = -1;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void pauseBackgroundMusic() {
        try {
            if (backgroundPlayer != null && backgroundPlayer.isPlaying()) {
                backgroundPlayer.pause();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void resumeBackgroundMusic() {
        try {
            if (!isMuted && backgroundPlayer != null && !backgroundPlayer.isPlaying()) {
                backgroundPlayer.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean toggleMute(Context context) {
        isMuted = !isMuted;
        if (isMuted) {
            if (backgroundPlayer != null && backgroundPlayer.isPlaying()) {
                backgroundPlayer.pause();
            }
        } else {
            if (backgroundPlayer != null) {
                backgroundPlayer.start();
            } else if (currentBgResId != -1 && context != null) {
                playBackgroundMusic(context, currentBgResId);
            }
        }
        return isMuted;
    }

    public static boolean isMuted() {
        return isMuted;
    }
}
