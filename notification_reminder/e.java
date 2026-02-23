package com.xunmeng.pinduoduo.notification_reminder;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.m;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.notification_reminder.room.PushReminderDao;
import com.xunmeng.pinduoduo.notification_reminder.room.PushReminderRecord;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    public static void a(PushReminderDao pushReminderDao, long j) {
        List<PushReminderRecord> top;
        e("setNextAlarm");
        List fromJson2List = JSONFormatUtils.fromJson2List(com.xunmeng.pinduoduo.notification_reminder.a.a.a().d(), Long.class);
        fromJson2List.remove(Long.valueOf(j));
        if (pushReminderDao != null && (top = pushReminderDao.getTop(1)) != null && l.u(top) > 0) {
            PushReminderRecord pushReminderRecord = (PushReminderRecord) l.y(top, 0);
            long bizTime = pushReminderRecord.getBizTime();
            fromJson2List.add(Long.valueOf(bizTime));
            c(bizTime);
            com.xunmeng.pinduoduo.notification_reminder.b.a.a(pushReminderRecord, l.u(fromJson2List));
        }
        com.xunmeng.pinduoduo.notification_reminder.a.a.a().e(JSONFormatUtils.toJson(fromJson2List));
    }

    private static void c(long j) {
        e("executeAction");
        if (b("ab_disable_PushReminderAlarm_executeAction_69200", false)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074dr", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074ds", "0");
        Context context = NewBaseApplication.b;
        AlarmManager alarmManager = (AlarmManager) l.P(context, "alarm");
        if (alarmManager != null) {
            try {
                String d = d(j);
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(context.getPackageName(), "com.xunmeng.pinduoduo.receiver.AlarmReceiver"));
                intent.setAction(d);
                intent.setPackage(context.getPackageName());
                int i = 134217728;
                if (Build.VERSION.SDK_INT > 30) {
                    i = 201326592;
                }
                PendingIntent b = m.b(context, 0, intent, i);
                long mills = TimeStamp.getMills(j);
                if (Build.VERSION.SDK_INT >= 19) {
                    com.xunmeng.pinduoduo.aop_defensor.a.c(alarmManager, 0, mills, b, "com.xunmeng.pinduoduo.notification_reminder.e_2#c");
                } else {
                    com.xunmeng.pinduoduo.sensitive_api.b.a(alarmManager, 0, mills, b, "com.xunmeng.pinduoduo.notification_reminder.e_2");
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074dA\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(j), d);
            } catch (Exception e) {
                Logger.e("PushReminderAlarm", e);
            }
        }
    }

    private static String d(long j) {
        return "com.aimi.android.NEW_PUSH_REMINDER_" + j;
    }

    private static void e(String str) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "custom_event", "carpet_invoke");
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "method_name", str);
        ITracker.PMMReport().customReport(new c.a().q(91424L).l(hashMap).n(hashMap2).o(null).p(null).v());
    }

    public static boolean b(String str, boolean z) {
        String str2;
        com.xunmeng.pinduoduo.arch.config.m j = com.xunmeng.pinduoduo.arch.config.m.j();
        if (z) {
            str2 = "true";
        } else {
            str2 = "false";
        }
        return l.S("true", j.y(str, str2));
    }
}
