package com.example.quiz_two.backgroundservice;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.widget.Toast;
import com.example.quiz_two.CarManager;

public class CarMonitorService extends Service {
    private Handler handler;
    private Runnable carCheckRunnable;
    private int lastCarCount = 0;

    @Override
    public void onCreate() {
        super.onCreate();
        handler = new Handler();
        startCarMonitoring();
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        return START_STICKY;
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    private void startCarMonitoring() {
        carCheckRunnable = new Runnable() {
            @Override
            public void run() {
                try {
                    int currentCarCount = CarManager.getInstance().getCars().size();
                    
                    if (currentCarCount > lastCarCount) {
                        Toast.makeText(CarMonitorService.this, 
                            "New car registered! Total: " + currentCarCount, 
                            Toast.LENGTH_SHORT).show();
                    }
                    
                    lastCarCount = currentCarCount;
                    handler.postDelayed(this, 5000); // Check every 5 seconds
                    
                } catch (Exception e) {
                    // Handle error silently
                }
            }
        };
        handler.post(carCheckRunnable);
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (handler != null && carCheckRunnable != null) {
            handler.removeCallbacks(carCheckRunnable);
        }
    }
}