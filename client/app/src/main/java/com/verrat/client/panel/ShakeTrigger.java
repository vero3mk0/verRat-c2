package com.verrat.client.panel;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/**
 * Detects 3 rapid shakes and launches the hidden control panel.
 * Registered inside RatService so it works even when app is hidden.
 */
public class ShakeTrigger implements SensorEventListener {

    private static final float SHAKE_THRESHOLD    = 18f;
    private static final long  SHAKE_TIME_MS      = 500;
    private static final int   SHAKES_REQUIRED    = 3;

    private final SensorManager sm;
    private final Context       ctx;
    private long  lastShakeTime  = 0;
    private int   shakeCount     = 0;

    public ShakeTrigger(Context ctx) {
        this.ctx = ctx;
        this.sm  = (SensorManager) ctx.getSystemService(Context.SENSOR_SERVICE);
    }

    public void register() {
        Sensor acc = sm.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        if (acc != null) sm.registerListener(this, acc, SensorManager.SENSOR_DELAY_UI);
    }

    public void unregister() {
        sm.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent e) {
        float x = e.values[0];
        float y = e.values[1];
        float z = e.values[2];
        double acc = Math.sqrt(x * x + y * y + z * z) - SensorManager.GRAVITY_EARTH;
        if (acc > SHAKE_THRESHOLD) {
            long now = System.currentTimeMillis();
            if (now - lastShakeTime < SHAKE_TIME_MS) {
                shakeCount++;
                if (shakeCount >= SHAKES_REQUIRED) {
                    shakeCount = 0;
                    PanelActivity.launch(ctx);
                }
            } else {
                shakeCount = 1;
            }
            lastShakeTime = now;
        }
    }

    @Override
    public void onAccuracyChanged(Sensor s, int a) {}
}
