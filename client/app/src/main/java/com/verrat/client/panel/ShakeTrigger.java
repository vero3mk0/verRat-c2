package com.verrat.client.panel;

import android.content.Context;
import android.hardware.*;

/**
 * Detects 3 rapid shakes → opens hidden operator panel.
 * Registered inside RatService (runs even when app icon is hidden).
 */
public class ShakeTrigger implements SensorEventListener {
    private static final float THRESHOLD   = 18f;
    private static final long  WINDOW_MS   = 600;
    private static final int   COUNT_NEED  = 3;

    private final SensorManager sm;
    private final Context       ctx;
    private long lastTime  = 0;
    private int  cnt       = 0;

    public ShakeTrigger(Context ctx) {
        this.ctx = ctx;
        this.sm  = (SensorManager) ctx.getSystemService(Context.SENSOR_SERVICE);
    }

    public void register() {
        Sensor a = sm.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        if (a != null) sm.registerListener(this, a, SensorManager.SENSOR_DELAY_UI);
    }

    public void unregister() { sm.unregisterListener(this); }

    @Override
    public void onSensorChanged(SensorEvent e) {
        float x = e.values[0], y = e.values[1], z = e.values[2];
        double force = Math.sqrt(x*x + y*y + z*z) - SensorManager.GRAVITY_EARTH;
        if (force > THRESHOLD) {
            long now = System.currentTimeMillis();
            if (now - lastTime < WINDOW_MS) {
                if (++cnt >= COUNT_NEED) { cnt = 0; PanelActivity.launch(ctx); }
            } else {
                cnt = 1;
            }
            lastTime = now;
        }
    }

    @Override public void onAccuracyChanged(Sensor s, int a) {}
}
