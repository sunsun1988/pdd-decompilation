package com.xunmeng.pinduoduo.mall.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallRightTriangleView extends View {

    /* renamed from: a  reason: collision with root package name */
    private final Path f17963a;
    private final Paint b;

    public MallRightTriangleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MallRightTriangleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f17963a = new Path();
        Paint paint = new Paint();
        this.b = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-872415232);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float height = getHeight();
        this.f17963a.moveTo(0.0f, 0.0f);
        this.f17963a.lineTo(height * 2.0f, 0.0f);
        float dip2px = ScreenUtil.dip2px(2.0f);
        double d = dip2px;
        double hypot = Math.hypot(1.0d, 1.0d);
        Double.isNaN(d);
        float f = (float) (d / hypot);
        this.f17963a.lineTo(height + f, height - f);
        float f2 = height - (f * 2.0f);
        this.f17963a.arcTo(new RectF(height - dip2px, f2 - dip2px, height + dip2px, f2 + dip2px), 45.0f, 90.0f, true);
        this.f17963a.lineTo(0.0f, 0.0f);
        this.f17963a.close();
        canvas.drawPath(this.f17963a, this.b);
    }
}
