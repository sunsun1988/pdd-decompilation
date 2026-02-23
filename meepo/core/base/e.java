package com.xunmeng.pinduoduo.meepo.core.base;

import com.xunmeng.pinduoduo.meepo.annotation.ThreadMode;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    private final String d;
    private final int e;
    private final String f;

    public ThreadMode c() {
        return ThreadMode.valueOf(this.f);
    }

    public e(String str, int i, String str2) {
        this.d = str;
        this.e = i;
        this.f = str2;
    }

    public String a() {
        return this.d;
    }

    public int b() {
        return this.e;
    }
}
