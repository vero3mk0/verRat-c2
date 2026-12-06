package com.verrat.client.utils;

import android.content.Context;
import android.content.IntentFilter;
import android.intent.Intent;
import android.os.BatteryManager;
import android.os.Build;
import android.provider.Settings;

import com.verrat.client.modules.RootChecker;

import org.json.JSONObject;

public class DeviceInfo {
    public static JSONObject build(Context ctx) throws Exception {
        JSONObject o = new JSONObject();
        o.put("model",        Build.MODEL);
        o.put("manufacturer", Build.MANUFACTURER);
        o.put("version",      Build.VERSION.RELEASE);
        o.put("android_id",   Settings.Secure.getString(
            ctx.getContentResolver(), Settings.Secure.ANDROID_ID));
        o.put("is_rooted",    RootChecker.isRooted());
        // battery
        IntentFilter ifilter = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
        Intent bi = ctx.registerReceiver(null, ifilter);
        int level = bi != null ? bi.getIntExtra(BatteryManager.EXTRA_LEVEL, -1) : 0;
        int scale = bi != null ? bi.getIntExtra(BatteryManager.EXTRA_SCALE, 100) : 100;
        o.put("battery", (int)(level * 100f / scale));
        return o;
    }
}
