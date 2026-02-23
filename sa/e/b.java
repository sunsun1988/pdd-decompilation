package com.xunmeng.pinduoduo.sa.e;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static String f20062a = "AppOpsMonitor";
    private static boolean c;

    public static void b() {
        if (c) {
            return;
        }
        try {
            com.xunmeng.pinduoduo.sensitive_api.e.b.h().c().newInstance().a();
            c = true;
        } catch (Throwable th) {
            Logger.i(f20062a, th);
        }
    }
}
