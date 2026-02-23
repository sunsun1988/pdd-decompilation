package com.xunmeng.pinduoduo.app_search_common.widgets;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BreathCircleView extends View implements ValueAnimator.AnimatorUpdateListener {
    private float e;
    private final Paint f;
    private int g;
    private float h;
    private final ValueAnimator i;
    private final ValueAnimator j;
    private final AnimatorSet k;
    private a l;
    private static final float d = ScreenUtil.dip2px(5.0f);

    /* renamed from: a  reason: collision with root package name */
    public static final float f7840a = ScreenUtil.dip2px(10.0f);

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void a(View view, int i);
    }

    public BreathCircleView(Context context) {
        this(context, null);
    }

    public BreathCircleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.i;
        if (valueAnimator == valueAnimator2) {
            this.g = p.b((Integer) valueAnimator2.getAnimatedValue());
        } else {
            ValueAnimator valueAnimator3 = this.j;
            if (valueAnimator == valueAnimator3) {
                this.h = p.d((Float) valueAnimator3.getAnimatedValue());
            }
        }
        invalidate();
    }

    public BreathCircleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        AnimatorSet animatorSet = new AnimatorSet();
        this.k = animatorSet;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.I);
        float dimension = obtainStyledAttributes.getDimension(0, d);
        float f = 1.2f * dimension;
        float dimension2 = obtainStyledAttributes.getDimension(2, f7840a);
        this.e = dimension2;
        if (dimension >= dimension2) {
            this.e = 2.0f * dimension;
        }
        int color = obtainStyledAttributes.getColor(1, -1);
        obtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(color);
        ValueAnimator ofInt = ValueAnimator.ofInt(255, 0);
        this.i = ofInt;
        ofInt.setRepeatCount(-1);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(dimension, f, dimension);
        this.j = ofFloat;
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(2);
        animatorSet.playTogether(ofInt, ofFloat);
        animatorSet.setDuration(1000L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.xunmeng.pinduoduo.app_search_common.widgets.BreathCircleView.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                BreathCircleView.this.i.removeUpdateListener(BreathCircleView.this);
                BreathCircleView.this.j.removeUpdateListener(BreathCircleView.this);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                BreathCircleView.this.i.removeUpdateListener(BreathCircleView.this);
                BreathCircleView.this.i.addUpdateListener(BreathCircleView.this);
                BreathCircleView.this.j.removeUpdateListener(BreathCircleView.this);
                BreathCircleView.this.j.addUpdateListener(BreathCircleView.this);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        this.f.setAlpha(255);
        canvas.drawCircle(width, height, this.h, this.f);
        this.f.setAlpha(this.g);
        canvas.drawCircle(width, height, (this.e / 2.0f) * (2.0f - (this.g / 255.0f)), this.f);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.k.cancel();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            size = (int) Math.max(size, this.e * 2.0f);
        }
        if (mode2 == Integer.MIN_VALUE || mode2 == 0) {
            size2 = (int) Math.max(size, this.e * 2.0f);
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        a aVar = this.l;
        if (aVar != null) {
            aVar.a(view, i);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            if (!this.k.isStarted()) {
                this.k.start();
                return;
            }
            return;
        }
        this.k.cancel();
    }

    public void setVisibilityStatusListener(a aVar) {
        this.l = aVar;
    }
}
