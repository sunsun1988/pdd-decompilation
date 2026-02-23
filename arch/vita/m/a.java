package com.xunmeng.pinduoduo.arch.vita.m;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.vita.utils.f;
import com.xunmeng.pinduoduo.util.ac;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static void a(String str, String str2, String str3) {
        if (!com.xunmeng.pinduoduo.arch.vita.b.a.h().a("ab_vita_report_read_6220", true)) {
            return;
        }
        Logger.logV(com.pushsdk.a.d, "\u0005\u00072y5\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, str2, str3);
        HashMap hashMap = new HashMap();
        l.I(hashMap, "compId", f.a(str));
        l.I(hashMap, "respFileNonEmpty", String.valueOf(!ac.d(str3)));
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "reqPath", str2);
        l.I(hashMap2, "respPath", str3);
        com.xunmeng.pinduoduo.arch.vita.b.a.k().b(91127L, hashMap, hashMap2, null, null);
    }
}
