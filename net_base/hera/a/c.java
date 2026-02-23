package com.xunmeng.pinduoduo.net_base.hera.a;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public final class c {
    public static String a(Throwable th) {
        if (th == null) {
            return com.pushsdk.a.d;
        }
        try {
            return "exceptionType:" + th.getClass().getSimpleName() + " exceptionStr:" + th.getMessage();
        } catch (Throwable unused) {
            return com.pushsdk.a.d;
        }
    }
}
