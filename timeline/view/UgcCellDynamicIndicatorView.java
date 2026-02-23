package com.xunmeng.pinduoduo.timeline.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class UgcCellDynamicIndicatorView extends View {

    /* renamed from: a  reason: collision with root package name */
    public static final int f24969a = ScreenUtil.dip2px(7.5f);
    public static final int b = ScreenUtil.dip2px(13.0f);
    private static final int c = ScreenUtil.dip2px(10.0f);
    private static final int d = ScreenUtil.dip2px(12.0f);
    private static final int e = ScreenUtil.dip2px(0.5f);
    private int[] f;
    private Paint g;
    private Path h;
    private int i;
    private int j;

    private void k(Context context) {
        Paint paint = new Paint(1);
        this.g = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.g.setStrokeWidth(e);
        this.h = new Path();
    }

    private void l() {
        this.h.reset();
        int i = this.j;
        int i2 = b;
        int i3 = (i2 / 2) + i;
        int i4 = c;
        if (i3 > i4) {
            int i5 = i - (i2 / 2);
            int i6 = this.i;
            if (i5 < i6 - i4) {
                if (i - (i2 / 2) < i4 && (i2 / 2) + i < i6 - i4) {
                    if (i - (i2 / 2) < i4) {
                        int i7 = f24969a;
                        this.h.moveTo(i4, -(((i7 * 2) / i2) * Math.abs(((i2 / 2) - i) + i4)));
                        this.h.lineTo(this.j, -i7);
                        this.h.lineTo(this.j + (i2 / 2), 0.0f);
                        this.h.lineTo(this.i - i4, 0.0f);
                        return;
                    } else if (i < i4 && (i2 / 2) + i > i4) {
                        this.h.moveTo(i4, -(((f24969a * 2) / i2) * Math.abs((i + (i2 / 2)) - i4)));
                        this.h.lineTo(this.j + (i2 / 2), 0.0f);
                        this.h.lineTo(this.i - i4, 0.0f);
                        return;
                    } else if (i < i6 - i4 && (i2 / 2) + i > i6 - i4) {
                        int i8 = f24969a;
                        int abs = ((i8 * 2) / i2) * Math.abs((i + (i2 / 2)) - (i6 - i4));
                        this.h.moveTo(i4, 0.0f);
                        this.h.lineTo(this.j - (i2 / 2), 0.0f);
                        this.h.lineTo(this.j, i8);
                        this.h.lineTo(this.i - i4, -abs);
                        return;
                    } else if (i > i6 - i4 && i - (i2 / 2) < i6 - i4) {
                        int i9 = f24969a;
                        int abs2 = ((i9 * 2) / i2) * Math.abs((i6 - i4) - (i - (i2 / 2)));
                        this.h.moveTo(i4, 0.0f);
                        this.h.lineTo(this.j - (i2 / 2), 0.0f);
                        this.h.lineTo(this.j, i9);
                        this.h.lineTo(this.i - i4, -abs2);
                        return;
                    } else {
                        this.h.moveTo(i4, 0.0f);
                        this.h.lineTo(this.i - i4, 0.0f);
                        return;
                    }
                }
                this.h.moveTo(i4, 0.0f);
                this.h.lineTo(this.j - (i2 / 2), 0.0f);
                this.h.lineTo(this.j, -f24969a);
                this.h.lineTo(this.j + (i2 / 2), 0.0f);
                this.h.lineTo(this.i - i4, 0.0f);
                return;
            }
        }
        this.h.moveTo(i4, 0.0f);
        this.h.lineTo(this.i - i4, 0.0f);
    }

    public void setCurrentX(int i) {
        this.j = i;
        if (this.i == 0) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00075qa", "0");
            return;
        }
        l();
        invalidate();
    }

    public UgcCellDynamicIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f = new int[]{13816530, -2960686, -2960686, 13816530};
        k(context);
    }

    public UgcCellDynamicIndicatorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f = new int[]{13816530, -2960686, -2960686, 13816530};
        k(context);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.translate(0.0f, f24969a);
        canvas.drawPath(this.h, this.g);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(View.MeasureSpec.getSize(i), f24969a + e);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.i = i;
        float f = d / i;
        int i5 = c;
        this.g.setShader(new LinearGradient(i5, 0.0f, this.i - i5, 0.0f, this.f, new float[]{0.0f, f, 1.0f - f, 1.0f}, Shader.TileMode.CLAMP));
    }

    public void setGradientColorArray(int[] iArr) {
        this.f = iArr;
    }
}
