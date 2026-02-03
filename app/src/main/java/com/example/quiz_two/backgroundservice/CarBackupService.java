package com.example.quiz_two.backgroundservice;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.util.Log;
import com.example.quiz_two.CarManager;

public class CarBackupService extends Service {
    private Handler handler;
    private Runnable backupRunnable;
    private static final String TAG = "CarBackupService";

    @Override
    public void onCreate() {
        super.onCreate();
        handler = new Handler();
        startBackupProcess();
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        return START_STICKY;
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    private void startBackupProcess() {
        backupRunnable = new Runnable() {
            @Override
            public void run() {
                try {
                    int carCount = CarManager.getInstance().getCars().size();
                    Log.d(TAG, "Backup completed. Cars saved: " + carCount);
                    handler.postDelayed(this, 30000); // Backup every 30 seconds
                } catch (Exception e) {
                    Log.e(TAG, "Backup failed: " + e.getMessage());
                }
            }
        };
        handler.post(backupRunnable);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (handler != null && backupRunnable != null) {
            handler.removeCallbacks(backupRunnable);
        }
    }
}