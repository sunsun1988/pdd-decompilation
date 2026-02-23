package com.xunmeng.pinduoduo.popup.base.a;

import com.xunmeng.pinduoduo.popup.j;

/* compiled from: Pdd */
@Deprecated
/* loaded from: classes5.dex */
public class b {
    private static volatile b c;

    public static b a() {
        if (c == null) {
            synchronized (b.class) {
                if (c == null) {
                    c = new b();
                }
            }
        }
        return c;
    }

    public int b() {
        return j.d().a();
    }
}
