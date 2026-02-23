package com.xunmeng.pinduoduo.pisces.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class RoundedFrameLayout extends FrameLayout {
    private static final float c = ScreenUtil.dip2px(8.0f);

    /* renamed from: a  reason: collision with root package name */
    public Path f19310a;
    public Paint b;
    private float[] d;

    public RoundedFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setRadius(float f) {
        Arrays.fill(this.d, f);
        invalidate();
    }

    public RoundedFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = new float[0];
        float[] fArr = new float[8];
        this.d = fArr;
        Arrays.fill(fArr, c);
        this.f19310a = new Path();
        Paint paint = new Paint();
        this.b = paint;
        paint.setAntiAlias(true);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        canvas.save();
        canvas.clipPath(this.f19310a);
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        RectF rectF = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        this.f19310a.reset();
        this.f19310a.addRoundRect(rectF, this.d, Path.Direction.CW);
    }
}
