package com.xunmeng.pinduoduo.app_base_ui.a;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends Animation {
    private int b;
    private int c;
    private View d;

    public void a(int i, int i2) {
        this.b = i;
        this.c = i2 - i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.animation.Animation
    public void applyTransformation(float f, Transformation transformation) {
        this.d.getLayoutParams().height = (int) (this.b + (this.c * f));
        this.d.requestLayout();
    }

    public a(View view) {
        this.d = view;
    }

    @Override // android.view.animation.Animation
    public boolean willChangeBounds() {
        return true;
    }
}
