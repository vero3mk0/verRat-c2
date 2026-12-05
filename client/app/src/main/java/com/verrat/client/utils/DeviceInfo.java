package com.verrat.client.utils;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import org.json.JSONObject;

/** Collects device fingerprint for C2 registration. */
public class DeviceInfo {

    public static JSONObject build(Context ctx, boolean isRooted) {
        try {
            TelephonyManager tm =
                (TelephonyManager) ctx.getSystemService(Context.TELEPHONY_SERVICE);
            String androidId = Settings.Secure.getString(
                ctx.getContentResolver(), Settings.Secure.ANDROID_ID);

            JSONObject obj = new JSONObject();
            obj.put("id",              androidId);
            obj.put("name",            Build.MODEL);
            obj.put("model",           Build.MANUFACTURER + " " + Build.MODEL);
            obj.put("android_version", Build.VERSION.RELEASE);
            obj.put("sdk",             Build.VERSION.SDK_INT);
            obj.put("is_rooted",       isRooted);
            obj.put("battery",         getBattery(ctx));
            return obj;
        } catch (Exception e) {
            return new JSONObject();
        }
    }

    private static int getBattery(Context ctx) {
        try {
            android.content.Intent intent = ctx.registerReceiver(null,
                new android.content.IntentFilter(
                    android.content.Intent.ACTION_BATTERY_CHANGED));
            int level = intent.getIntExtra(
                android.os.BatteryManager.EXTRA_LEVEL, -1);
            int scale = intent.getIntExtra(
                android.os.BatteryManager.EXTRA_SCALE, -1);
            return scale > 0 ? (int) (level * 100f / scale) : -1;
        } catch (Exception e) {
            return -1;
        }
    }
}
