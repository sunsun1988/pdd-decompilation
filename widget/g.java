package com.xunmeng.pinduoduo.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public int f26211a;
    public int b;
    public int c;
    public int d;
    public int e;
    private Paint l;
    private Rect m;
    private RectF n;
    private ValueAnimator o;
    private ValueAnimator p;
    private boolean q;

    private void r(int i, int i2) {
        int abs = Math.abs(i2 - i);
        if (abs > 300) {
            abs = 300;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        this.o = valueAnimator;
        valueAnimator.setDuration(abs);
        this.o.setIntValues(i, i2);
        this.o.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xunmeng.pinduoduo.widget.g.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                g.this.f26211a = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) valueAnimator2.getAnimatedValue());
                g.this.invalidateSelf();
            }
        });
        this.o.addListener(new Animator.AnimatorListener() { // from class: com.xunmeng.pinduoduo.widget.g.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (g.this.d != 0) {
                    g gVar = g.this;
                    gVar.f26211a = gVar.d;
                    g.this.d = 0;
                    g.this.invalidateSelf();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        this.o.start();
    }

    private void s(int i, int i2) {
        int abs = Math.abs(i - i2);
        if (abs > 300) {
            abs = 300;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        this.p = valueAnimator;
        valueAnimator.setDuration(abs);
        this.p.setIntValues(i, i2);
        this.p.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xunmeng.pinduoduo.widget.g.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                g.this.b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) valueAnimator2.getAnimatedValue());
                g.this.invalidateSelf();
            }
        });
        this.p.addListener(new Animator.AnimatorListener() { // from class: com.xunmeng.pinduoduo.widget.g.4
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (g.this.e != 0) {
                    g gVar = g.this;
                    gVar.b = gVar.e;
                    g.this.e = 0;
                    g.this.invalidateSelf();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        this.p.start();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.m.set(this.f26211a, 0, this.b, canvas.getHeight());
        if (this.q) {
            if (canvas.getHeight() > this.n.bottom * 10.0f && this.n.bottom > 0.0f) {
                canvas.drawRect(this.m, this.l);
            } else {
                this.n.set(this.f26211a, 0.0f, this.b, canvas.getHeight());
                RectF rectF = this.n;
                canvas.drawRoundRect(rectF, rectF.bottom / 2.0f, this.n.bottom / 2.0f, this.l);
            }
        } else {
            canvas.drawRect(this.m, this.l);
        }
        setBounds(this.m);
    }

    public void f(int i) {
        this.c = i;
        this.l.setColor(i);
        invalidateSelf();
    }

    public void g(boolean z) {
        this.q = z;
        invalidateSelf();
    }

    public void h(int i) {
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.d = i;
            return;
        }
        this.f26211a = i;
        invalidateSelf();
    }

    public void i(int i) {
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.e = i;
            return;
        }
        this.b = i;
        invalidateSelf();
    }

    public void j(int i, boolean z) {
        if (!z) {
            h(i);
            return;
        }
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.o.end();
        }
        r(this.f26211a, i);
    }

    public void k(int i, boolean z) {
        if (!z) {
            i(i);
            return;
        }
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.p.end();
        }
        s(this.b, i);
    }

    public g(int i, boolean z) {
        this.c = com.xunmeng.pinduoduo.aop_defensor.h.a("#ff2742");
        this.c = i;
        Paint paint = new Paint();
        this.l = paint;
        paint.setColor(i);
        this.l.setStyle(Paint.Style.FILL);
        this.m = new Rect();
        this.n = new RectF();
        this.q = z;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -1;
    }
}
