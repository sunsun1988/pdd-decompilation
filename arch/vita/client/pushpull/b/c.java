package com.xunmeng.pinduoduo.arch.vita.client.pushpull.b;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    public static void a() {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "pullType", "dailyQuery");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072to\u0005\u0007%s", "0", hashMap);
        com.xunmeng.pinduoduo.arch.vita.b.a.k().b(91145L, hashMap, null, null, null);
    }

    public static void b() {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "pullType", "pushInValid");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072tB\u0005\u0007%s", "0", hashMap);
        com.xunmeng.pinduoduo.arch.vita.b.a.k().b(91145L, hashMap, null, null, null);
    }

    public static void c() {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "pullType", "fetchLocalEmpty");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072tU\u0005\u0007%s", "0", hashMap);
        com.xunmeng.pinduoduo.arch.vita.b.a.k().b(91145L, hashMap, null, null, null);
    }
}
