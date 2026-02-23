package com.xunmeng.pinduoduo.notification_reminder.b;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c A[Catch: Exception -> 0x00e2, TryCatch #0 {Exception -> 0x00e2, blocks: (B:6:0x0010, B:8:0x0020, B:18:0x004c, B:20:0x005a, B:10:0x0027, B:12:0x003a), top: B:25:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005a A[Catch: Exception -> 0x00e2, TRY_LEAVE, TryCatch #0 {Exception -> 0x00e2, blocks: (B:6:0x0010, B:8:0x0020, B:18:0x004c, B:20:0x005a, B:10:0x0027, B:12:0x003a), top: B:25:0x0010 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(com.xunmeng.pinduoduo.notification_reminder.room.PushReminderRecord r10, int r11) {
        /*
            boolean r0 = com.xunmeng.pinduoduo.notification_reminder.b.b.a()
            java.lang.String r1 = "0"
            java.lang.String r2 = ""
            if (r0 != 0) goto L10
            java.lang.String r10 = "\u0005\u00074cm"
            com.xunmeng.core.log.Logger.logI(r2, r10, r1)
            return
        L10:
            com.xunmeng.pinduoduo.notification_reminder.a.a r0 = com.xunmeng.pinduoduo.notification_reminder.a.a.a()     // Catch: java.lang.Exception -> Le2
            java.lang.String r0 = r0.b()     // Catch: java.lang.Exception -> Le2
            boolean r3 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> Le2
            r4 = 0
            r5 = 1
            if (r3 == 0) goto L27
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> Le2
            r0.<init>()     // Catch: java.lang.Exception -> Le2
        L25:
            r3 = 1
            goto L4a
        L27:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> Le2
            r3.<init>(r0)     // Catch: java.lang.Exception -> Le2
            java.lang.String r0 = r10.getRemindId()     // Catch: java.lang.Exception -> Le2
            long r6 = r3.optLong(r0)     // Catch: java.lang.Exception -> Le2
            r8 = 0
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 == 0) goto L48
            long r8 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Le2
            boolean r0 = com.xunmeng.pinduoduo.basekit.date.DateUtil.isSameDay(r6, r8)     // Catch: java.lang.Exception -> Le2
            if (r0 != 0) goto L45
            goto L48
        L45:
            r0 = r3
            r3 = 0
            goto L4a
        L48:
            r0 = r3
            goto L25
        L4a:
            if (r3 != 0) goto L5a
            java.lang.String r11 = "\u0005\u00074cn\u0005\u0007%s"
            java.lang.Object[] r0 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> Le2
            java.lang.String r10 = r10.getRemindId()     // Catch: java.lang.Exception -> Le2
            r0[r4] = r10     // Catch: java.lang.Exception -> Le2
            com.xunmeng.core.log.Logger.logI(r2, r11, r1, r0)     // Catch: java.lang.Exception -> Le2
            return
        L5a:
            java.util.HashMap r3 = new java.util.HashMap     // Catch: java.lang.Exception -> Le2
            r3.<init>()     // Catch: java.lang.Exception -> Le2
            java.lang.String r6 = "alarmId"
            java.lang.String r7 = r10.getRemindId()     // Catch: java.lang.Exception -> Le2
            r3.put(r6, r7)     // Catch: java.lang.Exception -> Le2
            java.lang.String r6 = "serviceId"
            java.lang.String r7 = r10.getServiceId()     // Catch: java.lang.Exception -> Le2
            r3.put(r6, r7)     // Catch: java.lang.Exception -> Le2
            java.lang.String r6 = "alarmCount"
            java.lang.String r11 = java.lang.String.valueOf(r11)     // Catch: java.lang.Exception -> Le2
            r3.put(r6, r11)     // Catch: java.lang.Exception -> Le2
            java.lang.String r11 = "bizTime"
            long r6 = r10.getBizTime()     // Catch: java.lang.Exception -> Le2
            java.lang.String r6 = java.lang.String.valueOf(r6)     // Catch: java.lang.Exception -> Le2
            r3.put(r11, r6)     // Catch: java.lang.Exception -> Le2
            java.lang.String r11 = "extra"
            java.lang.String r6 = r10.getExtra()     // Catch: java.lang.Exception -> Le2
            r3.put(r11, r6)     // Catch: java.lang.Exception -> Le2
            java.lang.String r11 = "localData"
            java.lang.String r6 = r10.getLocalData()     // Catch: java.lang.Exception -> Le2
            r3.put(r11, r6)     // Catch: java.lang.Exception -> Le2
            com.xunmeng.pinduoduo.common.track.a$a r11 = com.xunmeng.pinduoduo.common.track.a.a()     // Catch: java.lang.Exception -> Le2
            java.lang.String r6 = "30029"
            int r6 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(r6)     // Catch: java.lang.Exception -> Le2
            com.xunmeng.pinduoduo.common.track.a$a r11 = r11.e(r6)     // Catch: java.lang.Exception -> Le2
            com.xunmeng.pinduoduo.common.track.a$a r11 = r11.b(r5)     // Catch: java.lang.Exception -> Le2
            r6 = 601(0x259, float:8.42E-43)
            com.xunmeng.pinduoduo.common.track.a$a r11 = r11.d(r6)     // Catch: java.lang.Exception -> Le2
            java.lang.String r6 = "new alarm"
            com.xunmeng.pinduoduo.common.track.a$a r11 = r11.f(r6)     // Catch: java.lang.Exception -> Le2
            com.xunmeng.pinduoduo.common.track.a$a r11 = r11.g(r3)     // Catch: java.lang.Exception -> Le2
            r11.l()     // Catch: java.lang.Exception -> Le2
            java.lang.String r11 = "\u0005\u00074cu\u0005\u0007%s"
            java.lang.Object[] r3 = new java.lang.Object[r5]     // Catch: java.lang.Exception -> Le2
            java.lang.String r5 = r10.getRemindId()     // Catch: java.lang.Exception -> Le2
            r3[r4] = r5     // Catch: java.lang.Exception -> Le2
            com.xunmeng.core.log.Logger.logI(r2, r11, r1, r3)     // Catch: java.lang.Exception -> Le2
            java.lang.String r10 = r10.getRemindId()     // Catch: java.lang.Exception -> Le2
            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Le2
            r0.put(r10, r1)     // Catch: java.lang.Exception -> Le2
            com.xunmeng.pinduoduo.notification_reminder.a.a r10 = com.xunmeng.pinduoduo.notification_reminder.a.a.a()     // Catch: java.lang.Exception -> Le2
            java.lang.String r11 = r0.toString()     // Catch: java.lang.Exception -> Le2
            r10.c(r11)     // Catch: java.lang.Exception -> Le2
            goto Le8
        Le2:
            r10 = move-exception
            java.lang.String r11 = "CmtNotificationUtil"
            com.xunmeng.core.log.Logger.e(r11, r10)
        Le8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.notification_reminder.b.a.a(com.xunmeng.pinduoduo.notification_reminder.room.PushReminderRecord, int):void");
    }
}
