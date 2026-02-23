package com.xunmeng.pinduoduo.aop_defensor;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.os.Build;
import com.aimi.android.common.util.RandomUtils;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static boolean d(AlarmManager alarmManager) {
        if (com.aimi.android.common.build.a.v >= 31 && Build.VERSION.SDK_INT >= 31 && !alarmManager.canScheduleExactAlarms()) {
            if (RandomUtils.getInstance().nextInt(100) == 0) {
                com.xunmeng.pinduoduo.aop_defensor.report.a.a(117, "schedule exact alarms no android.permission.SCHEDULE_EXACT_ALARM permission", new Throwable("schedule exact alarms no android.permission.SCHEDULE_EXACT_ALARM permission"));
                return true;
            }
            return true;
        }
        return false;
    }

    public static void a(AlarmManager alarmManager, AlarmManager.AlarmClockInfo alarmClockInfo, PendingIntent pendingIntent, String str) {
        if (d(alarmManager)) {
            return;
        }
        try {
            alarmManager.setAlarmClock(alarmClockInfo, pendingIntent);
        } catch (Throwable th) {
            Logger.e("Pdd.AlarmManagerAop", th);
        }
    }

    public static void b(AlarmManager alarmManager, int i, long j, PendingIntent pendingIntent, String str) {
        if (d(alarmManager)) {
            return;
        }
        try {
            alarmManager.setExactAndAllowWhileIdle(i, j, pendingIntent);
        } catch (Throwable th) {
            Logger.e("Pdd.AlarmManagerAop", th);
        }
    }

    public static void c(AlarmManager alarmManager, int i, long j, PendingIntent pendingIntent, String str) {
        if (d(alarmManager)) {
            return;
        }
        try {
            alarmManager.setExact(i, j, pendingIntent);
        } catch (Throwable th) {
            Logger.e("Pdd.AlarmManagerAop", th);
        }
    }
}
