package com.xunmeng.pinduoduo.hybrid.c;

import com.xunmeng.pinduoduo.arch.config.m;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static volatile boolean b;

    public static boolean a() {
        if (b) {
            return true;
        }
        b = m.j().s(2);
        return b;
    }
}
