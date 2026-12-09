package com.mahamy.taskmanager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.List;

public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        long now = System.currentTimeMillis();
        List<AlarmStore.AlarmItem> items = AlarmStore.getAll(context);
        for (AlarmStore.AlarmItem item : items) {
            if (item.triggerAtMillis > now) {
                AlarmScheduler.schedule(context, item);
            } else {
                AlarmStore.removeAlarm(context, item.id);
            }
        }
    }
}
