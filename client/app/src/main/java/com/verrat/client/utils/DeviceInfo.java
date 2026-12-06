package com.verrat.client.utils;

import android.content.Context;
import android.content.IntentFilter;
import android.content.Intent;
import android.os.*;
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
        IntentFilter f = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
        Intent bi = ctx.registerReceiver(null, f);
        int lvl   = bi != null ? bi.getIntExtra(BatteryManager.EXTRA_LEVEL, 0)  : 0;
        int sc    = bi != null ? bi.getIntExtra(BatteryManager.EXTRA_SCALE, 100): 100;
        o.put("battery", (int)(lvl * 100f / sc));
        return o;
    }
}
