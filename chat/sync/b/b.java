package com.xunmeng.pinduoduo.chat.sync.b;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends com.xunmeng.pinduoduo.p.a.a {
    private static volatile b z;

    public static b y() {
        if (z == null) {
            synchronized (b.class) {
                if (z == null) {
                    z = new b();
                }
            }
        }
        return z;
    }

    private b() {
    }
}
