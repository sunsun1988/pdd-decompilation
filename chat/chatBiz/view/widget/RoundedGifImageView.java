package com.xunmeng.pinduoduo.chat.chatBiz.view.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.support.v7.widget.AppCompatImageView;
import android.util.AttributeSet;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class RoundedGifImageView extends AppCompatImageView {

    /* renamed from: a  reason: collision with root package name */
    public Path f10545a;
    public Paint b;
    private float[] c;

    public RoundedGifImageView(Context context) {
        this(context, null);
    }

    public RoundedGifImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setRiv(float f) {
        int i = 0;
        while (true) {
            float[] fArr = this.c;
            if (i < fArr.length) {
                fArr[i] = f;
                i++;
            } else {
                return;
            }
        }
    }

    public RoundedGifImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = new float[8];
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.cy);
        int i2 = 0;
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        while (true) {
            float[] fArr = this.c;
            if (i2 < fArr.length) {
                fArr[i2] = dimensionPixelSize;
                i2++;
            } else {
                this.f10545a = new Path();
                Paint paint = new Paint();
                this.b = paint;
                paint.setAntiAlias(true);
                return;
            }
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.f10545a);
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        this.f10545a.reset();
        this.f10545a.addRoundRect(rectF, this.c, Path.Direction.CW);
    }
}
