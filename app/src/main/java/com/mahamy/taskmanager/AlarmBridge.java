package com.mahamy.taskmanager;

import android.content.Context;
import android.content.Intent;
import android.webkit.JavascriptInterface;
import java.util.List;

public class AlarmBridge {
    private final Context ctx;

    public AlarmBridge(Context ctx) {
        this.ctx = ctx.getApplicationContext();
    }

    @JavascriptInterface
    public boolean isNativeApp() {
        return true;
    }

    @JavascriptInterface
    public void scheduleAlarm(String id, String title, String body, long triggerAtMillis, boolean isPrayer) {
        if (triggerAtMillis <= System.currentTimeMillis()) return;
        AlarmStore.AlarmItem item = new AlarmStore.AlarmItem();
        item.id = id;
        item.title = title;
        item.body = body;
        item.triggerAtMillis = triggerAtMillis;
        item.isPrayer = isPrayer;

        AlarmStore.saveAlarm(ctx, item);
        AlarmScheduler.schedule(ctx, item);
    }

    @JavascriptInterface
    public void cancelAlarm(String id) {
        AlarmStore.removeAlarm(ctx, id);
        AlarmScheduler.cancel(ctx, id);
    }

    @JavascriptInterface
    public void cancelByPrefix(String prefix) {
        List<AlarmStore.AlarmItem> removed = AlarmStore.removeByPrefix(ctx, prefix);
        for (AlarmStore.AlarmItem item : removed) {
            AlarmScheduler.cancel(ctx, item.id);
        }
    }

    @JavascriptInterface
    public void stopRinging() {
        Intent stopIntent = new Intent(ctx, AlarmService.class);
        stopIntent.setAction(AlarmService.ACTION_STOP);
        ctx.startService(stopIntent);
    }
}
