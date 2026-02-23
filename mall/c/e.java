package com.xunmeng.pinduoduo.mall.c;

import android.content.Context;
import android.util.DisplayMetrics;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends android.support.v7.widget.aa {
    private final boolean H;
    private int s;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.aa
    public float j(DisplayMetrics displayMetrics) {
        if (this.s > 30 && this.H) {
            return super.j(displayMetrics) / this.s;
        }
        return super.j(displayMetrics);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.aa
    public int k(int i) {
        if (this.s > 30 && this.H) {
            return 500;
        }
        return super.k(i);
    }

    public e(Context context, int i) {
        super(context);
        this.H = s.aI();
        this.s = i;
    }

    @Override // android.support.v7.widget.aa
    protected int n() {
        return -1;
    }
}
