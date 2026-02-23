package com.xunmeng.pinduoduo.glide.b;

import com.xunmeng.core.log.Logger;
import okhttp3.af;
import okhttp3.ah;
import okhttp3.ai;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g {
    public static boolean a(String str) {
        AutoCloseable autoCloseable = null;
        String str2 = (String) com.xunmeng.pinduoduo.glide.config.c.c().e(str, null).first;
        long b = com.bumptech.glide.i.e.b();
        try {
            try {
                af.a l = new af.a().l(str2);
                l.n("User-Agent", com.xunmeng.pinduoduo.glide.e.a.f());
                ah execute = d.a().b().aQ(l.y()).execute();
                if (execute == null) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00073xi\u0005\u0007%d\u0005\u0007%s", "0", Long.valueOf(com.bumptech.glide.i.e.c(b)), str2);
                    if (execute != null) {
                        execute.close();
                    }
                    return false;
                }
                ai x = execute.x();
                if (x != null) {
                    String l2 = x.l();
                    Logger.logD(com.pushsdk.a.d, "\u0005\u00073xy\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", l2, Long.valueOf(com.bumptech.glide.i.e.c(b)), str2);
                    boolean equalsIgnoreCase = "pdd".equalsIgnoreCase(l2);
                    if (execute != null) {
                        execute.close();
                    }
                    return equalsIgnoreCase;
                }
                Logger.logW(com.pushsdk.a.d, "\u0005\u00073xz\u0005\u0007%d\u0005\u0007%s", "0", Long.valueOf(com.bumptech.glide.i.e.c(b)), str2);
                if (execute != null) {
                    execute.close();
                }
                return false;
            } catch (Exception e) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073xW\u0005\u0007%s\u0005\u0007%s", "0", e.toString(), str2);
                if (0 != 0) {
                    autoCloseable.close();
                }
                return false;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                autoCloseable.close();
            }
            throw th;
        }
    }
}
