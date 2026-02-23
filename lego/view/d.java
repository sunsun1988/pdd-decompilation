package com.xunmeng.pinduoduo.lego.view;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d extends ViewOutlineProvider {

    /* renamed from: a  reason: collision with root package name */
    private final int f16985a;
    private final float b;
    private final int c;
    private final int d;
    private int e = 0;
    private boolean f = false;

    public d(int i, float f, int i2, int i3) {
        this.f16985a = i;
        this.b = f;
        this.c = i2;
        this.d = i3;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        int i;
        int width = view.getWidth();
        int height = view.getHeight();
        if (width != 0 && height != 0) {
            int max = Math.max(1, height);
            int i2 = 0;
            if (this.f) {
                i = view.getPaddingLeft() + 0;
                i2 = 0 + view.getPaddingTop();
                width = Math.max(i + 1, width - view.getPaddingRight());
                max = Math.max(i2 + 1, max - view.getPaddingBottom());
            } else {
                i = 0;
            }
            float f = this.b;
            float f2 = 1.0f;
            if (f > 1.0f) {
                f = 1.0f;
            }
            if (this.c != 0) {
                f2 = f;
            }
            outline.setAlpha(f2);
            int i3 = this.e;
            outline.setRoundRect(i + i3, i2 + i3, width + i3, max + i3, this.d);
        }
    }
}
