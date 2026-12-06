package com.verrat.client.modules;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import com.verrat.client.service.RatService;

import java.util.concurrent.TimeUnit;

/**
 * WorkManager layer — restarts RatService every 15 min if killed.
 */
public class WorkerPersist extends Worker {
    public WorkerPersist(@NonNull Context context, @NonNull WorkerParameters params) {
        super(context, params);
    }

    @NonNull
    @Override
    public Result doWork() {
        Context ctx = getApplicationContext();
        Intent i = new Intent(ctx, RatService.class);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
            ctx.startForegroundService(i);
        else
            ctx.startService(i);
        return Result.success();
    }

    public static void schedule(Context ctx) {
        PeriodicWorkRequest req = new PeriodicWorkRequest.Builder(
            WorkerPersist.class, 15, TimeUnit.MINUTES
        ).build();
        WorkManager.getInstance(ctx).enqueueUniquePeriodicWork(
            "verrat_persist",
            ExistingPeriodicWorkPolicy.KEEP,
            req
        );
    }
}
