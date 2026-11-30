package com.example.proyectospotify;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

public class SpotifyApplication extends Application {

    private int activeActivityCount = 0;

    @Override
    public void onCreate() {
        super.onCreate();
        registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacks() {
            @Override
            public void onActivityCreated(Activity activity, Bundle savedInstanceState) {}

            @Override
            public void onActivityStarted(Activity activity) {
                if (activeActivityCount == 0) {
                    // La app volvió al primer plano (foreground)
                    SoundHelper.resumeBackgroundMusic();
                }
                activeActivityCount++;
            }

            @Override
            public void onActivityResumed(Activity activity) {}

            @Override
            public void onActivityPaused(Activity activity) {}

            @Override
            public void onActivityStopped(Activity activity) {
                activeActivityCount--;
                if (activeActivityCount == 0) {
                    // La app fue minimizada o enviada al fondo (background)
                    SoundHelper.pauseBackgroundMusic();
                }
            }

            @Override
            public void onActivitySaveInstanceState(Activity activity, Bundle outState) {}

            @Override
            public void onActivityDestroyed(Activity activity) {}
        });
    }
}
