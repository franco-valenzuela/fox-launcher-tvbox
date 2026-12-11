package com.foxlauncher.home;

import android.app.Notification;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.IBinder;

/**
 * Keeps the launcher's process alive and applies the background-app rule.
 *
 * A foreground service lifts the process above every app left in the background, so the Home
 * key answers at once even when memory is short. While it runs it also tells Android how many
 * apps may stay cached behind the one on screen: none when "background apps closed" is on, the
 * system default otherwise. Android forgets that number on every restart, so the service sets it
 * again each time it starts, and {@link Boot} starts it when the box powers on.
 *
 * Setting the number needs android.permission.SET_PROCESS_LIMIT, a development permission that
 * is granted once over adb:
 * adb shell pm grant com.foxlauncher.home android.permission.SET_PROCESS_LIMIT
 * Without it the service still keeps the launcher alive and the rule is skipped.
 */
public final class Keeper extends Service {

    static final String PREF_BG_CLOSED = "bgClosed";
    private static final int NOTIFICATION_ID = 1;

    /** Whether apps left in the background are closed. On unless the user turned it off. */
    static boolean backgroundClosed(SharedPreferences prefs) {
        return prefs.getBoolean(PREF_BG_CLOSED, true);
    }

    /**
     * Sets Android's limit of cached background apps: 0 when the rule is on, -1 (the system
     * default) when it is off. Returns false when Android refused, usually because the
     * permission was not granted.
     */
    static boolean apply(Context context) {
        SharedPreferences prefs = context.getSharedPreferences("fox", Context.MODE_PRIVATE);
        int limit = backgroundClosed(prefs) ? 0 : -1;
        try {
            Object am = Class.forName("android.app.ActivityManagerNative").getMethod("getDefault").invoke(null);
            am.getClass().getMethod("setProcessLimit", int.class).invoke(am, limit);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    static void start(Context context) {
        context.startService(new Intent(context, Keeper.class));
    }

    @Override
    @SuppressWarnings("deprecation")
    public int onStartCommand(Intent intent, int flags, int startId) {
        Notification n = new Notification.Builder(this)
                .setSmallIcon(getApplicationInfo().icon)
                .setContentTitle("Fox Launcher")
                .setContentText(S.t("Inicio siempre listo", "Home always ready"))
                .setPriority(Notification.PRIORITY_MIN)
                .setOngoing(true)
                .build();
        startForeground(NOTIFICATION_ID, n);
        apply(this);
        return START_STICKY;
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    /** Starts {@link Keeper} when the box has finished starting up. */
    public static final class Boot extends BroadcastReceiver {
        @Override
        public void onReceive(Context context, Intent intent) {
            if (Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) {
                start(context);
            }
        }
    }
}
