package com.xunmeng.pinduoduo.arch.vita.utils;

import com.xunmeng.core.config.Configuration;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8591a;
    private static volatile boolean c;

    public static boolean b() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], null, f8591a, true, 4589);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (c) {
            return true;
        }
        c = Configuration.getInstance().isUpdatedCurrentProcess();
        return c;
    }
}
