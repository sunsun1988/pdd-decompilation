package com.xunmeng.pinduoduo.image_search.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.support.v7.widget.AppCompatTextView;
import android.util.AttributeSet;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CaptureHintView extends AppCompatTextView {

    /* renamed from: a  reason: collision with root package name */
    float[] f16603a;
    int[] b;
    private RectF d;
    private Paint e;

    private void f() {
        Paint paint = new Paint();
        this.e = paint;
        paint.setAntiAlias(true);
        this.e.setStyle(Paint.Style.FILL);
        setLayerType(1, null);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        canvas.drawRect(this.d, this.e);
        super.onDraw(canvas);
    }

    public CaptureHintView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new RectF();
        this.f16603a = new float[]{0.0f, 0.27f, 1.0f};
        this.b = new int[]{0, 1711276032, 1711276032};
        f();
    }

    public CaptureHintView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = new RectF();
        this.f16603a = new float[]{0.0f, 0.27f, 1.0f};
        this.b = new int[]{0, 1711276032, 1711276032};
        f();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.d.set(0.0f, 0.0f, i, i2);
        this.e.setShader(new LinearGradient(0.0f, 0.0f, this.d.right / 2.0f, 0.0f, this.b, this.f16603a, Shader.TileMode.MIRROR));
    }
}
