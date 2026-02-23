package com.xunmeng.pinduoduo.event_impl.i;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import okhttp3.ag;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    public static QuickCall.a a(String str, String str2, f fVar, Map<String, String> map) throws GeneralSecurityException, IOException {
        HashMap<String, String> c = com.xunmeng.pinduoduo.aj.c.c();
        if (map != null) {
            c.putAll(map);
        }
        QuickCall.a x = QuickCall.o(str).F(true).p(c).x(false);
        com.xunmeng.pinduoduo.event_impl.d.a.b(x, str2);
        return x;
    }

    public static QuickCall.a b(String str, String str2, f fVar, Map<String, String> map) {
        HashMap<String, String> c = com.xunmeng.pinduoduo.aj.c.c();
        if (map != null) {
            c.putAll(map);
        }
        QuickCall.a x = QuickCall.o(str).F(true).p(c).t(str2).x(true);
        if (fVar.h()) {
            x.o("X-Log-Degraded", fVar.i() + com.pushsdk.a.d);
        }
        return x;
    }

    public static QuickCall.a c(String str, String str2, f fVar, Map<String, String> map) {
        HashMap<String, String> c = com.xunmeng.pinduoduo.aj.c.c();
        if (map != null) {
            c.putAll(map);
        }
        ag l = ag.l(QuickCall.b, str2);
        QuickCall.a x = QuickCall.o(str).F(true).p(c).u(l).x(false);
        if (fVar.h()) {
            x.o("X-Log-Degraded", fVar.i() + com.pushsdk.a.d);
        }
        try {
            x.o("t-len", String.valueOf(l.b()));
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        return x;
    }
}
