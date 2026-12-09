package com.mahamy.taskmanager;

import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;

public class AlarmStore {
    private static final String PREF_NAME = "mahamy_native_alarms";
    private static final String KEY_ALARMS = "alarms_json";

    public static class AlarmItem {
        public String id;
        public String title;
        public String body;
        public long triggerAtMillis;
        public boolean isPrayer;
    }

    public static synchronized void saveAlarm(Context ctx, AlarmItem item) {
        List<AlarmItem> list = getAll(ctx);
        list.removeIf(a -> a.id.equals(item.id));
        list.add(item);
        persist(ctx, list);
    }

    public static synchronized void removeAlarm(Context ctx, String id) {
        List<AlarmItem> list = getAll(ctx);
        list.removeIf(a -> a.id.equals(id));
        persist(ctx, list);
    }

    public static synchronized List<AlarmItem> removeByPrefix(Context ctx, String prefix) {
        List<AlarmItem> list = getAll(ctx);
        List<AlarmItem> removed = new ArrayList<>();
        List<AlarmItem> kept = new ArrayList<>();
        for (AlarmItem item : list) {
            if (item.id.startsWith(prefix)) {
                removed.add(item);
            } else {
                kept.add(item);
            }
        }
        persist(ctx, kept);
        return removed;
    }

    public static synchronized List<AlarmItem> getAll(Context ctx) {
        List<AlarmItem> result = new ArrayList<>();
        SharedPreferences prefs = ctx.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        String raw = prefs.getString(KEY_ALARMS, "[]");
        try {
            JSONArray arr = new JSONArray(raw);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject o = arr.getJSONObject(i);
                AlarmItem item = new AlarmItem();
                item.id = o.getString("id");
                item.title = o.getString("title");
                item.body = o.optString("body", "");
                item.triggerAtMillis = o.getLong("triggerAtMillis");
                item.isPrayer = o.optBoolean("isPrayer", false);
                result.add(item);
            }
        } catch (Exception ignored) {}
        return result;
    }

    private static void persist(Context ctx, List<AlarmItem> list) {
        JSONArray arr = new JSONArray();
        for (AlarmItem item : list) {
            try {
                JSONObject o = new JSONObject();
                o.put("id", item.id);
                o.put("title", item.title);
                o.put("body", item.body);
                o.put("triggerAtMillis", item.triggerAtMillis);
                o.put("isPrayer", item.isPrayer);
                arr.put(o);
            } catch (Exception ignored) {}
        }
        ctx.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
           .edit()
           .putString(KEY_ALARMS, arr.toString())
           .apply();
    }
}
