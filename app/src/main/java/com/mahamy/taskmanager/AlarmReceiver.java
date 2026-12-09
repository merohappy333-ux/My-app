package com.mahamy.taskmanager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PowerManager;

public class AlarmReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        PowerManager pm = (PowerManager) context.getSystemService(Context.POWER_SERVICE);
        if (pm != null) {
            PowerManager.WakeLock wl = pm.newWakeLock(
                PowerManager.PARTIAL_WAKE_LOCK,
                "Mahamy:AlarmWakeLock"
            );
            wl.acquire(15000);
        }

        String id = intent.getStringExtra("alarm_id");
        String title = intent.getStringExtra("alarm_title");
        String body = intent.getStringExtra("alarm_body");

        if (id != null) {
            AlarmStore.removeAlarm(context, id);
        }

        Intent serviceIntent = new Intent(context, AlarmService.class);
        serviceIntent.setAction(AlarmService.ACTION_START);
        serviceIntent.putExtra("alarm_id", id);
        serviceIntent.putExtra("alarm_title", title != null ? title : "تنبيه مهامي");
        serviceIntent.putExtra("alarm_body", body != null ? body : "حان الآن الموعد");

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            context.startForegroundService(serviceIntent);
        } else {
            context.startService(serviceIntent);
        }
    }
}
