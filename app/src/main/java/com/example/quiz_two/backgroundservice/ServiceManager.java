package com.example.quiz_two.backgroundservice;

import android.content.Context;
import android.content.Intent;

public class ServiceManager {
    
    public static void startCarMonitorService(Context context) {
        try {
            Intent serviceIntent = new Intent(context, CarMonitorService.class);
            context.startService(serviceIntent);
        } catch (Exception e) {
            // Handle error silently
        }
    }
    
    public static void stopCarMonitorService(Context context) {
        try {
            Intent serviceIntent = new Intent(context, CarMonitorService.class);
            context.stopService(serviceIntent);
        } catch (Exception e) {
            // Handle error silently
        }
    }
}