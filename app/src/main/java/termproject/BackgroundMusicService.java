package termproject;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Binder;
import android.os.IBinder;

public class BackgroundMusicService extends Service {
    private MediaPlayer mediaPlayer;
    private final IBinder binder = new MusicBinder();
    private float volume = 0.5f;
    private boolean isMuted = false;

    public class MusicBinder extends Binder {
        BackgroundMusicService getService() {
            return BackgroundMusicService.this;
        }
    }

    @Override
    public void onCreate() {
        super.onCreate();
        // พยายามดึงเพลงจาก res/raw/bg_music.mp3
        try {
            int resId = getResources().getIdentifier("bg_music", "raw", getPackageName());
            if (resId != 0) {
                mediaPlayer = MediaPlayer.create(this, resId);
                mediaPlayer.setLooping(true);
                mediaPlayer.setVolume(volume, volume);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
            mediaPlayer.start();
        }
        return START_STICKY;
    }

    @Override
    public IBinder onBind(Intent intent) {
        return binder;
    }

    public void volumeUp() {
        if (volume < 1.0f) {
            volume += 0.1f;
            updateVolume();
        }
    }

    public void volumeDown() {
        if (volume > 0.0f) {
            volume -= 0.1f;
            updateVolume();
        }
    }

    public boolean toggleMute() {
        isMuted = !isMuted;
        updateVolume();
        return isMuted;
    }

    private void updateVolume() {
        if (mediaPlayer != null) {
            float v = isMuted ? 0.0f : volume;
            mediaPlayer.setVolume(v, v);
        }
    }

    @Override
    public void onDestroy() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
        }
        super.onDestroy();
    }
}
