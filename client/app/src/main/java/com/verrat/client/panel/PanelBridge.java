package com.verrat.client.panel;

import android.content.Context;
import android.webkit.JavascriptInterface;
import android.widget.Toast;

/**
 * JS bridge exposed to the WebView panel as window.Android
 */
public class PanelBridge {
    private final Context ctx;
    public PanelBridge(Context ctx) { this.ctx = ctx; }

    @JavascriptInterface
    public void toast(String msg) {
        new android.os.Handler(android.os.Looper.getMainLooper())
            .post(() -> Toast.makeText(ctx, msg, Toast.LENGTH_SHORT).show());
    }

    @JavascriptInterface
    public String getC2() {
        return com.verrat.client.utils.SocketClient.C2_BASE_URL;
    }

    @JavascriptInterface
    public void closPanel() {
        if (ctx instanceof PanelActivity) ((PanelActivity) ctx).finish();
    }
}
