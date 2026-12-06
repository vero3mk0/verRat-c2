package com.verrat.client.panel;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.telephony.TelephonyManager;

/**
 * Listens for a secret outgoing call number to trigger the hidden panel.
 * Secret code: *#9999# (or any sequence — configured below)
 * The call is immediately cancelled; panel opens silently.
 */
public class DialerReceiver extends BroadcastReceiver {

    private static final String SECRET_CODE = "99999"; // what user dials

    @Override
    public void onReceive(Context ctx, Intent intent) {
        if (!Intent.ACTION_NEW_OUTGOING_CALL.equals(intent.getAction())) return;
        String number = intent.getStringExtra(Intent.EXTRA_PHONE_NUMBER);
        if (SECRET_CODE.equals(number)) {
            setResultData(null); // cancel the actual call
            PanelActivity.launch(ctx);
        }
    }
}
