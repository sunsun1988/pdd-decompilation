package com.xunmeng.pinduoduo.lego.v8.yoga;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.dynamic_so.aa;
import com.xunmeng.pinduoduo.lego.log.d;
import com.xunmeng.pinduoduo.lego.v8.core.ah;
import com.xunmeng.pinduoduo.lego.v8.utils.k;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public final class b {
    private static volatile boolean b = false;
    private static boolean c = true;

    public static boolean a() {
        StringBuilder sb;
        if (b) {
            return true;
        }
        try {
            aa.a("yoga");
            b = true;
            sb = new StringBuilder();
        } catch (Throwable th) {
            try {
                d.b("YogaLoaderTool", "lego System.loadLibrary exception in construct: " + l.r(th) + ": " + Arrays.toString(th.getStackTrace()));
                b = false;
                if (c) {
                    c = false;
                    k.m(151001, "yoga so load error: " + l.r(th));
                    ah.e(th);
                }
                sb = new StringBuilder();
            } catch (Throwable th2) {
                d.f("YogaLoaderTool", "lego System.loadLibrary success=" + b);
                throw th2;
            }
        }
        sb.append("lego System.loadLibrary success=");
        sb.append(b);
        d.f("YogaLoaderTool", sb.toString());
        return b;
    }
}
