package com.xunmeng.pinduoduo.receiver;

import android.content.Context;
import android.content.Intent;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class NotificationBroadcastReceiver extends a {
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r1, "com.aimi.android.NOTIFICATION_CLICK") == false) goto L18;
     */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onReceive(android.content.Context r7, android.content.Intent r8) {
        /*
            r6 = this;
            if (r8 == 0) goto L50
            java.lang.String r0 = r8.getAction()
            if (r0 != 0) goto L9
            goto L50
        L9:
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r2 = r8.getAction()
            r3 = 0
            r1[r3] = r2
            java.lang.String r2 = ""
            java.lang.String r4 = "\u0005\u00074Cp\u0005\u0007%s"
            java.lang.String r5 = "0"
            com.xunmeng.core.log.Logger.logI(r2, r4, r5, r1)
            java.lang.String r1 = r8.getAction()
            r2 = -1
            int r4 = com.xunmeng.pinduoduo.aop_defensor.l.i(r1)
            r5 = -1689928206(0xffffffff9b45bdf2, float:-1.6356833E-22)
            if (r4 == r5) goto L39
            r5 = 1608377072(0x5fdde2f0, float:3.197721E19)
            if (r4 == r5) goto L30
            goto L43
        L30:
            java.lang.String r4 = "com.aimi.android.NOTIFICATION_CLICK"
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r4)
            if (r1 == 0) goto L43
            goto L44
        L39:
            java.lang.String r3 = "com.aimi.android.NOTIFICATION_CANCEL"
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r3)
            if (r1 == 0) goto L43
            r3 = 1
            goto L44
        L43:
            r3 = -1
        L44:
            if (r3 == 0) goto L4d
            if (r3 == r0) goto L49
            goto L50
        L49:
            r6.a(r7, r8)
            goto L50
        L4d:
            r6.b(r7, r8)
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.receiver.NotificationBroadcastReceiver.onReceive(android.content.Context, android.content.Intent):void");
    }

    @Override // com.xunmeng.pinduoduo.receiver.a
    public /* bridge */ /* synthetic */ void a(Context context, Intent intent) {
        super.a(context, intent);
    }

    @Override // com.xunmeng.pinduoduo.receiver.a
    public /* bridge */ /* synthetic */ void b(Context context, Intent intent) {
        super.b(context, intent);
    }
}
