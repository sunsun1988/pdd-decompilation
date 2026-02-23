package com.xunmeng.pinduoduo.chat.base.db;

import com.aimi.android.common.util.k;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    private static volatile Boolean b;

    public static synchronized boolean a() {
        boolean g;
        synchronized (d.class) {
            if (b == null) {
                b = Boolean.valueOf(k.s(NewBaseApplication.getContext(), "wcdb", true));
            }
            g = p.g(b);
        }
        return g;
    }
}
