package com.xunmeng.pinduoduo.app_base_ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.ImageView;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class RoundCornerImageView extends ImageView {

    /* renamed from: a  reason: collision with root package name */
    private float f7017a;
    private Path b;
    private Paint c;

    public void setCornerRadius(float f) {
        this.f7017a = f;
        f();
    }

    public RoundCornerImageView(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Paint(1);
        d(null);
    }

    public RoundCornerImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Path();
        this.c = new Paint(1);
        d(attributeSet);
    }

    public RoundCornerImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = new Path();
        this.c = new Paint(1);
        d(attributeSet);
    }

    private void d(AttributeSet attributeSet) {
        int i = (int) (getResources().getDisplayMetrics().density * 10.0f);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.cs);
            if (obtainStyledAttributes != null) {
                this.f7017a = obtainStyledAttributes.getDimensionPixelSize(0, 0);
                obtainStyledAttributes.recycle();
            } else {
                this.f7017a = i;
            }
        } else {
            this.f7017a = i;
        }
        this.c.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        setLayerType(2, null);
        e();
    }

    private void e() {
        float width = getWidth();
        float height = getHeight();
        this.b.reset();
        this.b.moveTo(0.0f, this.f7017a * 2.0f);
        Path path = this.b;
        float f = this.f7017a;
        path.arcTo(new RectF(0.0f, 0.0f, f * 2.0f, f * 2.0f), 180.0f, 90.0f);
        this.b.lineTo(width - (this.f7017a * 2.0f), 0.0f);
        Path path2 = this.b;
        float f2 = this.f7017a;
        path2.arcTo(new RectF(width - (f2 * 2.0f), 0.0f, width, f2 * 2.0f), 270.0f, 90.0f);
        this.b.lineTo(width, height - (this.f7017a * 2.0f));
        Path path3 = this.b;
        float f3 = this.f7017a;
        path3.arcTo(new RectF(width - (f3 * 2.0f), height - (f3 * 2.0f), width, height), 0.0f, 90.0f);
        this.b.lineTo(this.f7017a * 2.0f, height);
        Path path4 = this.b;
        float f4 = this.f7017a;
        path4.arcTo(new RectF(0.0f, height - (f4 * 2.0f), f4 * 2.0f, height), 90.0f, 90.0f);
        this.b.lineTo(0.0f, this.f7017a * 2.0f);
        this.b.close();
    }

    private void f() {
        e();
        postInvalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.b, this.c);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        e();
    }
}
