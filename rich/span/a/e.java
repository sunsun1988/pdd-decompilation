package com.xunmeng.pinduoduo.rich.span.a;

import com.xunmeng.pinduoduo.rich.span.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends com.xunmeng.pinduoduo.rich.span.h implements l {
    private boolean i;
    private int j;
    private int k;
    private int l;

    @Override // com.xunmeng.pinduoduo.rich.span.h
    public int a() {
        if (this.i) {
            return this.j;
        }
        return super.a();
    }

    @Override // com.xunmeng.pinduoduo.rich.span.h
    public int b() {
        if (this.i) {
            return this.k;
        }
        return super.b();
    }

    public e(int i, String str, int i2, int i3, String str2, String str3, float f, int i4, int i5, int i6, int i7, int i8, boolean z) {
        super(i, str, i2, i3, str2, str3, f, i4, i5, i6, i7, i8, z);
    }

    public void d(int i) {
        this.j = i;
    }

    @Override // com.xunmeng.pinduoduo.rich.span.l
    public void e(boolean z) {
        this.i = z;
    }

    public void g(int i) {
        this.k = i;
    }

    public void h(int i) {
        this.l = i;
    }

    @Override // com.xunmeng.pinduoduo.rich.span.l
    public int f() {
        return this.l;
    }
}
