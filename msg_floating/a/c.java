package com.xunmeng.pinduoduo.msg_floating.a;

import android.content.Context;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.msg_floating.data.FloatingData;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static void a(final Context context, final String str, final FloatingData floatingData) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000741Y", "0");
        com.xunmeng.pinduoduo.msg_base_resource.util.g.d("LFS#jumpUrl", new Runnable(context, str, floatingData) { // from class: com.xunmeng.pinduoduo.msg_floating.a.d

            /* renamed from: a  reason: collision with root package name */
            private final Context f18182a;
            private final String b;
            private final FloatingData c;

            @Override // java.lang.Runnable
            public void run() {
                c.b(this.f18182a, this.b, "8004830", this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18182a = context;
                this.b = str;
                this.c = floatingData;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(android.content.Context r16, java.lang.String r17, java.lang.String r18, com.xunmeng.pinduoduo.msg_floating.data.FloatingData r19) {
        /*
            r0 = r16
            android.content.Intent r8 = new android.content.Intent
            r8.<init>()
            boolean r1 = com.xunmeng.pinduoduo.msg_floating.biz.c.E()
            java.lang.String r9 = "LFS.ForwardUtil"
            java.lang.String r7 = "0"
            if (r1 == 0) goto L39
            java.lang.String r1 = r19.getPreloadKey()
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L39
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "append preload lego key: "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r2 = r2.toString()
            com.xunmeng.core.log.Logger.logI(r9, r2, r7)
            java.lang.String r2 = "_cs_preload_id"
            r3 = r17
            java.lang.String r1 = com.xunmeng.pinduoduo.msg_base_resource.util.d.c(r3, r2, r1)
            r2 = r1
            goto L3c
        L39:
            r3 = r17
            r2 = r3
        L3c:
            boolean r1 = com.xunmeng.pinduoduo.msg_base_resource.util.b.f()
            java.lang.String r10 = "forward_biz_a"
            java.lang.String r11 = "click"
            java.lang.String r12 = "1"
            r13 = 0
            r14 = 1
            java.lang.String r15 = ""
            if (r1 == 0) goto L7e
            java.lang.String r4 = r19.getAckId()
            java.lang.String r5 = r19.getImplId()
            r1 = r16
            r3 = r18
            r6 = r8
            java.lang.String r1 = com.xunmeng.pinduoduo.msg_base_resource.util.d.a(r1, r2, r3, r4, r5, r6)
            java.lang.Object[] r2 = new java.lang.Object[r14]
            r2[r13] = r1
            java.lang.String r1 = "\u0005\u000742k\u0005\u0007%s"
            com.xunmeng.core.log.Logger.logI(r15, r1, r7, r2)
            java.lang.String r1 = r19.getImplId()
            java.lang.String r2 = r19.getResourceType()
            java.lang.String r3 = "2"
            com.xunmeng.pinduoduo.msg_base_resource.util.h.b(r12, r1, r3, r2)
            com.xunmeng.pinduoduo.msg_floating.a.i.e(r11)
            java.lang.String r1 = r19.getAckId()
            com.xunmeng.pinduoduo.msg_base_resource.util.d.f(r0, r12, r8, r1, r10)
            return
        L7e:
            java.lang.String r4 = r19.getAckId()
            java.lang.String r5 = r19.getImplId()
            r1 = r16
            r3 = r18
            r6 = r8
            java.lang.String r1 = com.xunmeng.pinduoduo.msg_base_resource.util.d.b(r1, r2, r3, r4, r5, r6)
            java.lang.String r2 = "\u0005\u000742z\u0005\u0007%s"
            java.lang.Object[] r3 = new java.lang.Object[r14]     // Catch: java.lang.Throwable -> Ld8
            r3[r13] = r1     // Catch: java.lang.Throwable -> Ld8
            com.xunmeng.core.log.Logger.logI(r15, r2, r7, r3)     // Catch: java.lang.Throwable -> Ld8
            java.lang.String r6 = "1"
            java.lang.String r2 = "\u0005\u000742A\u0005\u0007%s"
            java.lang.Object[] r3 = new java.lang.Object[r14]     // Catch: java.lang.Throwable -> Ld8
            r3[r13] = r6     // Catch: java.lang.Throwable -> Ld8
            com.xunmeng.core.log.Logger.logI(r15, r2, r7, r3)     // Catch: java.lang.Throwable -> Ld8
            java.lang.String r2 = r19.getImplId()     // Catch: java.lang.Throwable -> Ld8
            java.lang.String r3 = r19.getResourceType()     // Catch: java.lang.Throwable -> Ld8
            com.xunmeng.pinduoduo.msg_base_resource.util.h.b(r6, r2, r12, r3)     // Catch: java.lang.Throwable -> Ld8
            java.lang.String r2 = "click_timestamp"
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Ld8
            r8.putExtra(r2, r3)     // Catch: java.lang.Throwable -> Ld8
            java.lang.String r5 = r19.getAckId()     // Catch: java.lang.Throwable -> Ld8
            java.lang.String r7 = r19.getResourceType()     // Catch: java.lang.Throwable -> Ld8
            java.lang.String r12 = r19.getImplId()     // Catch: java.lang.Throwable -> Ld8
            r2 = r6
            r3 = r16
            r4 = r8
            r13 = r6
            r6 = r7
            r7 = r12
            com.xunmeng.pinduoduo.msg_floating.a.i.c(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> Ld8
            com.xunmeng.pinduoduo.msg_floating.a.i.e(r11)     // Catch: java.lang.Throwable -> Ld8
            java.lang.String r1 = r19.getAckId()     // Catch: java.lang.Throwable -> Ld8
            com.xunmeng.pinduoduo.msg_base_resource.util.d.f(r0, r13, r8, r1, r10)     // Catch: java.lang.Throwable -> Ld8
            goto Ldc
        Ld8:
            r0 = move-exception
            com.xunmeng.core.log.Logger.e(r9, r0)
        Ldc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.msg_floating.a.c.b(android.content.Context, java.lang.String, java.lang.String, com.xunmeng.pinduoduo.msg_floating.data.FloatingData):void");
    }
}
