package com.xunmeng.pinduoduo.image_search.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.makeramen.roundedimageview.RoundedImageView;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SelectedRoundedImageView extends RoundedImageView {

    /* renamed from: a  reason: collision with root package name */
    private float f16608a;
    private Paint b;
    private RectF c;
    private float d;
    private boolean e;

    public SelectedRoundedImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setBorderRadius(float f) {
        this.d = f;
        invalidate();
    }

    @Override // com.makeramen.roundedimageview.RoundedImageView
    public void setBorderWidth(float f) {
        if (this.f16608a == f) {
            return;
        }
        this.f16608a = f;
        this.b.setStrokeWidth(f);
        invalidate();
    }

    public SelectedRoundedImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f16608a = 0.0f;
        this.b = new Paint();
        this.c = new RectF();
        this.d = 0.0f;
        this.e = com.xunmeng.pinduoduo.image_search.h.d.n();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.cz, i, 0);
        this.d = obtainStyledAttributes.getDimensionPixelSize(3, com.xunmeng.pinduoduo.business_ui.a.a.d) / 2;
        obtainStyledAttributes.recycle();
        this.b.setStyle(Paint.Style.STROKE);
        this.b.setAntiAlias(true);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        float f;
        Drawable drawable = getDrawable();
        if (drawable != null && this.e) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = drawable.getIntrinsicHeight();
            float width = drawable.getBounds().width();
            float width2 = drawable.getBounds().width();
            if (intrinsicWidth > 0.0f && intrinsicHeight > 0.0f) {
                float abs = Math.abs(((intrinsicWidth / Math.max(intrinsicWidth, intrinsicHeight)) * width) - ((intrinsicHeight / Math.max(intrinsicWidth, intrinsicHeight)) * width2));
                if (abs < com.xunmeng.pinduoduo.business_ui.a.a.h) {
                    f = com.xunmeng.pinduoduo.business_ui.a.a.h - abs;
                } else {
                    f = 0.0f;
                }
                setCornerRadius(f);
            }
        }
        super.onDraw(canvas);
        if (this.f16608a > 0.0f) {
            this.b.setColor(getBorderColor());
            float f2 = this.f16608a / 2.0f;
            this.c.set(f2, f2, getWidth() - f2, getHeight() - f2);
            RectF rectF = this.c;
            float f3 = this.d;
            canvas.drawRoundRect(rectF, f3, f3, this.b);
        }
    }
}
