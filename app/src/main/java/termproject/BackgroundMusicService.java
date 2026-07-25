package termproject;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;

public class BackgroundMusicService extends Service {
    private static final String TAG = "MusicService";
    private MediaPlayer mediaPlayer;
    private AudioManager audioManager;
    private final IBinder binder = new MusicBinder();
    private boolean isMuted = false;

    public class MusicBinder extends Binder {
        BackgroundMusicService getService() {
            return BackgroundMusicService.this;
        }
    }

    @Override
    public void onCreate() {
        super.onCreate();
        audioManager = (AudioManager) getSystemService(Context.AUDIO_SERVICE);
        initializeMediaPlayer();
    }

    private void initializeMediaPlayer() {
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }

        try {
            mediaPlayer = MediaPlayer.create(this, R.raw.bg_music);
            if (mediaPlayer != null) {
                mediaPlayer.setLooping(true);
                // ตั้งความดังของตัวเล่นไว้ที่สูงสุด เพื่อให้ขึ้นอยู่กับระดับเสียงเครื่อง
                mediaPlayer.setVolume(1.0f, 1.0f);
            }
        } catch (Exception e) {
            Log.e(TAG, "Error: " + e.getMessage());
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

    // เพิ่มระดับเสียงของเครื่อง
    public void volumeUp() {
        audioManager.adjustStreamVolume(
                AudioManager.STREAM_MUSIC,
                AudioManager.ADJUST_RAISE,
                AudioManager.FLAG_SHOW_UI // แสดงแถบเสียงของเครื่องด้วย
        );
    }

    // ลดระดับเสียงของเครื่อง
    public void volumeDown() {
        audioManager.adjustStreamVolume(
                AudioManager.STREAM_MUSIC,
                AudioManager.ADJUST_LOWER,
                AudioManager.FLAG_SHOW_UI
        );
    }

    public boolean toggleMute() {
        isMuted = !isMuted;
        if (mediaPlayer != null) {
            if (isMuted) {
                mediaPlayer.setVolume(0, 0);
            } else {
                mediaPlayer.setVolume(1.0f, 1.0f);
            }
        }
        return isMuted;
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
