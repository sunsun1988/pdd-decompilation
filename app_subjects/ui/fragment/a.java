package com.xunmeng.pinduoduo.app_subjects.ui.fragment;

import android.animation.ValueAnimator;
import android.view.View;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public View f7962a;
    private com.xunmeng.pinduoduo.app_subjects.b.a f;
    private ValueAnimator h;
    private int i;
    private int g = 100;
    private int j = ScreenUtil.dip2px(20.0f);

    public void b(int i) {
        if (i >= this.j) {
            if (this.i == 0) {
                d(1);
            }
        } else if (this.i == 1) {
            d(0);
        }
    }

    public void c(int i, int i2) {
        if (this.i == i) {
            return;
        }
        this.i = i;
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.h.end();
        }
        this.f7962a.setBackgroundColor(-1);
        if (i2 == 0) {
            if (i == 0) {
                this.f7962a.getBackground().setAlpha(0);
            } else {
                this.f7962a.getBackground().setAlpha(255);
            }
        } else {
            if (i == 0) {
                this.h = ValueAnimator.ofInt(255, 0);
            } else {
                this.h = ValueAnimator.ofInt(0, 255);
            }
            this.h.setDuration(i2);
            this.h.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xunmeng.pinduoduo.app_subjects.ui.fragment.a.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    a.this.f7962a.getBackground().setAlpha(p.b((Integer) valueAnimator2.getAnimatedValue()));
                }
            });
            this.h.start();
        }
        this.f.a(i);
    }

    public void d(int i) {
        c(i, this.g);
    }

    public a(com.xunmeng.pinduoduo.app_subjects.b.a aVar, View view) {
        this.i = -1;
        this.f = aVar;
        this.f7962a = view;
        this.i = -1;
    }

    public void e(int i) {
        b(i);
    }
}
