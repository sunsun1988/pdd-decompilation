package com.xunmeng.pinduoduo.app_favorite_mall.d;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private static b d;
    private int e = 2;

    public static b a() {
        if (d == null) {
            d = new b();
        }
        return d;
    }

    private b() {
    }

    public void c(int i) {
        this.e = i;
    }

    public int b() {
        return this.e;
    }
}
