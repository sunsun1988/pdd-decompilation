package com.xunmeng.pinduoduo.adapter_sdk.utils;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.os.Handler;
import com.xunmeng.pinduoduo.sensitive_api.b;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotAlarmManagerUtils {
    public static void set(AlarmManager alarmManager, int i, long j, String str, AlarmManager.OnAlarmListener onAlarmListener, Handler handler, String str2) {
        b.b(alarmManager, i, j, str, onAlarmListener, handler, str2);
    }

    public static void setWindow(AlarmManager alarmManager, int i, long j, long j2, String str, AlarmManager.OnAlarmListener onAlarmListener, Handler handler, String str2) {
        b.k(alarmManager, i, j, j2, str, onAlarmListener, handler, str2);
    }

    public static void setInexactRepeating(AlarmManager alarmManager, int i, long j, long j2, PendingIntent pendingIntent, String str) {
        b.d(alarmManager, i, j, j2, pendingIntent, str);
    }

    public static void setRepeating(AlarmManager alarmManager, int i, long j, long j2, PendingIntent pendingIntent, String str) {
        b.c(alarmManager, i, j, j2, pendingIntent, str);
    }

    public static void setWindow(AlarmManager alarmManager, int i, long j, long j2, PendingIntent pendingIntent, String str) {
        b.j(alarmManager, i, j, j2, pendingIntent, str);
    }

    public static void set(AlarmManager alarmManager, int i, long j, PendingIntent pendingIntent, String str) {
        b.a(alarmManager, i, j, pendingIntent, str);
    }

    public static void setAndAllowWhileIdle(AlarmManager alarmManager, int i, long j, PendingIntent pendingIntent, String str) {
        b.f(alarmManager, i, j, pendingIntent, str);
    }

    public static void setExact(AlarmManager alarmManager, int i, long j, PendingIntent pendingIntent, String str) {
        b.h(alarmManager, i, j, pendingIntent, str);
    }

    public static void setExactAndAllowWhileIdle(AlarmManager alarmManager, int i, long j, PendingIntent pendingIntent, String str) {
        b.g(alarmManager, i, j, pendingIntent, str);
    }

    public static void setAlarmClock(AlarmManager alarmManager, AlarmManager.AlarmClockInfo alarmClockInfo, PendingIntent pendingIntent, String str) {
        b.e(alarmManager, alarmClockInfo, pendingIntent, str);
    }

    public static void setTime(AlarmManager alarmManager, long j, String str) {
        b.i(alarmManager, j, str);
    }
}
