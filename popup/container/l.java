package com.xunmeng.pinduoduo.popup.container;

import android.graphics.Rect;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class l extends h {
    private String s;
    private int t;
    private int u;

    public l(String str, int i, Rect rect) {
        this.s = str;
        this.t = i;
        this.m = rect;
    }

    @Override // com.xunmeng.pinduoduo.popup.container.b
    public String a() {
        return this.s;
    }

    @Override // com.xunmeng.pinduoduo.popup.container.h, com.xunmeng.pinduoduo.popup.container.b
    public int c() {
        return this.u;
    }

    @Override // com.xunmeng.pinduoduo.popup.container.b
    public int d() {
        return this.t;
    }

    public void r(int i) {
        this.u = i;
    }
}
