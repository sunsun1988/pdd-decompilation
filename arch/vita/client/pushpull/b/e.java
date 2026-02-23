package com.xunmeng.pinduoduo.arch.vita.client.pushpull.b;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.vita.client.pushpull.PushResp;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8442a;

    public static void b(long j, PushResp pushResp) {
        if (com.android.efix.d.c(new Object[]{new Long(j), pushResp}, null, f8442a, true, 4304).f1422a) {
            return;
        }
        d(j, pushResp.getUserSeq());
    }

    public static void c(long j, long j2) {
        if (com.android.efix.d.c(new Object[]{new Long(j), new Long(j2)}, null, f8442a, true, 4317).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        l.I(hashMap, "isValid", "false");
        l.I(hashMap2, "localUserSeq", Long.valueOf(j));
        l.I(hashMap2, "pushUserSeq", Long.valueOf(j2));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072tP\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2);
        com.xunmeng.pinduoduo.arch.vita.b.a.k().b(91153L, hashMap, null, null, hashMap2);
    }

    private static void d(long j, long j2) {
        if (com.android.efix.d.c(new Object[]{new Long(j), new Long(j2)}, null, f8442a, true, 4310).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        l.I(hashMap, "isValid", "true");
        l.I(hashMap2, "localUserSeq", Long.valueOf(j));
        l.I(hashMap2, "pushUserSeq", Long.valueOf(j2));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072tk\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2);
        com.xunmeng.pinduoduo.arch.vita.b.a.k().b(91153L, hashMap, null, null, hashMap2);
    }
}
