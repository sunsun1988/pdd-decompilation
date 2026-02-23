package com.xunmeng.pinduoduo.mall.filter;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    private int f17636a;
    private int b;
    private int c;
    private int d;
    private Rect[] e;
    private int f;

    private void g() {
        this.e = new Rect[this.f17636a];
        for (int i = 0; i < this.f17636a; i++) {
            this.e[i] = new Rect();
        }
        int displayWidth = (ScreenUtil.getDisplayWidth() - (this.d * 2)) / this.f17636a;
        int i2 = 0;
        while (true) {
            int i3 = this.f17636a;
            if (i2 < i3) {
                if (i2 == 0) {
                    this.e[0].right = displayWidth - this.f;
                } else if (i2 == i3 - 1) {
                    Rect[] rectArr = this.e;
                    rectArr[i2].left = this.c - rectArr[i2 - 1].right;
                } else {
                    int i4 = this.c - this.e[i2 - 1].right;
                    this.e[i2].left = i4;
                    int i5 = (displayWidth - i4) - this.f;
                    if (i5 >= 0) {
                        this.e[i2].right = i5;
                    }
                }
                i2++;
            } else {
                return;
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, int i, RecyclerView recyclerView) {
        int i2;
        int i3 = this.f17636a;
        Rect rect2 = this.e[i % i3];
        if (i >= i3) {
            i2 = this.b;
        } else {
            i2 = 0;
        }
        rect.set(0, i2, this.d, 0);
    }

    public g(int i, int i2, int i3, int i4, int i5) {
        this.f17636a = i;
        this.b = i2;
        this.f = i5;
        this.d = i3;
        this.c = i3;
        g();
    }
}
