package com.xunmeng.pinduoduo.apm.g;

import com.xunmeng.pinduoduo.dynamic_so.aa;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static boolean b;

    public static synchronized boolean a() {
        boolean z;
        synchronized (a.class) {
            if (!b) {
                aa.a("xdl");
                b = true;
            }
            z = b;
        }
        return z;
    }
}
