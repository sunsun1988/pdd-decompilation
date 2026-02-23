package com.xunmeng.pinduoduo.comment.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.xunmeng.pinduoduo.a;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class RoundedFrameLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public Path f13746a;
    public Paint b;
    private final float[] c;

    public RoundedFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setRadius(float f) {
        int i = 0;
        while (true) {
            float[] fArr = this.c;
            if (i < fArr.length) {
                fArr[i] = f;
                i++;
            } else {
                invalidate();
                return;
            }
        }
    }

    public RoundedFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = new float[8];
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.cx);
        int i2 = 0;
        float dimension = obtainStyledAttributes.getDimension(0, 0.0f);
        obtainStyledAttributes.recycle();
        while (true) {
            float[] fArr = this.c;
            if (i2 < fArr.length) {
                fArr[i2] = dimension;
                i2++;
            } else {
                this.f13746a = new Path();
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
        canvas.clipPath(this.f13746a);
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        this.f13746a.reset();
        this.f13746a.addRoundRect(rectF, this.c, Path.Direction.CW);
    }
}
