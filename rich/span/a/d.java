package com.xunmeng.pinduoduo.rich.span.a;

import android.graphics.Paint;
import com.xunmeng.pinduoduo.rich.span.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends com.xunmeng.pinduoduo.rich.span.g implements l {
    private boolean j;
    private int k;
    private int l;
    private int m;

    @Override // com.xunmeng.pinduoduo.rich.span.g
    public int c() {
        if (this.j) {
            return this.k;
        }
        return super.c();
    }

    @Override // com.xunmeng.pinduoduo.rich.span.g
    public int d() {
        if (this.j) {
            return this.l;
        }
        return super.d();
    }

    @Override // com.xunmeng.pinduoduo.rich.span.l
    public void e(boolean z) {
        this.j = z;
    }

    public void g(int i) {
        this.k = i;
    }

    public void h(int i) {
        this.l = i;
    }

    public void i(int i) {
        this.m = i;
    }

    public d(Paint.FontMetricsInt fontMetricsInt, int i, int i2, float f, int i3) {
        super(fontMetricsInt, i, i2, f, i3);
    }

    @Override // com.xunmeng.pinduoduo.rich.span.l
    public int f() {
        return this.m;
    }
}
