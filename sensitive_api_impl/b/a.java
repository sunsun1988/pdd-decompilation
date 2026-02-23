package com.xunmeng.pinduoduo.sensitive_api_impl.b;

import android.app.AlarmManager;
import android.app.PendingIntent;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements com.xunmeng.pinduoduo.sensitive_api.a.a {
    @Override // com.xunmeng.pinduoduo.sensitive_api.a.a
    public void a(AlarmManager alarmManager, AlarmManager.AlarmClockInfo alarmClockInfo, PendingIntent pendingIntent, String str) {
        com.xunmeng.pinduoduo.aop_defensor.a.a(alarmManager, alarmClockInfo, pendingIntent, str);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.a.a
    public void b(AlarmManager alarmManager, int i, long j, PendingIntent pendingIntent, String str) {
        com.xunmeng.pinduoduo.aop_defensor.a.b(alarmManager, i, j, pendingIntent, str);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.a.a
    public void c(AlarmManager alarmManager, int i, long j, PendingIntent pendingIntent, String str) {
        com.xunmeng.pinduoduo.aop_defensor.a.c(alarmManager, i, j, pendingIntent, str);
    }
}
