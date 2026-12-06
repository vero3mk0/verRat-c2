package com.verrat.client.panel;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/**
 * Intercepts outgoing call to secret number, cancels it, opens panel.
 * User dials: 99999  → call cancelled → PanelActivity opens.
 */
public class DialerReceiver extends BroadcastReceiver {
    private static final String CODE = "99999";

    @Override
    public void onReceive(Context ctx, Intent intent) {
        if (!Intent.ACTION_NEW_OUTGOING_CALL.equals(intent.getAction())) return;
        if (CODE.equals(intent.getStringExtra(Intent.EXTRA_PHONE_NUMBER))) {
            setResultData(null); // cancel call silently
            PanelActivity.launch(ctx);
        }
    }
}
