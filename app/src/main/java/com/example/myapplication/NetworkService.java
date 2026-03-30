package com.example.NetworkService;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;

public class NetworkService extends Service {
    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent != null && intent.hasExtra("status")) {
            boolean isConnected = intent.getBooleanExtra("status", false);


            if (isConnected) {
                Log.d("NetworkService", "Internet changed: Connected");
            } else {
                Log.d("NetworkService", "Internet changed: No Internet");
            }
        }
        return START_STICKY;
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}