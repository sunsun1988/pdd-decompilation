package com.xunmeng.pinduoduo.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.xunmeng.pinduoduo.a;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class DividerLinearLayout extends LinearLayout {
    private int dividerColor;
    private int dividerHeight;
    private Paint paint;

    private void init(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.ay);
        if (obtainStyledAttributes != null) {
            this.dividerHeight = obtainStyledAttributes.getDimensionPixelSize(1, 0);
            this.dividerColor = obtainStyledAttributes.getColor(0, 0);
            obtainStyledAttributes.recycle();
        }
    }

    public DividerLinearLayout(Context context) {
        super(context);
        this.dividerHeight = 0;
        this.dividerColor = 0;
        this.paint = new Paint();
        init(context, null);
    }

    public DividerLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.dividerHeight = 0;
        this.dividerColor = 0;
        this.paint = new Paint();
        init(context, attributeSet);
    }

    public DividerLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.dividerHeight = 0;
        this.dividerColor = 0;
        this.paint = new Paint();
        init(context, attributeSet);
    }

    public DividerLinearLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.dividerHeight = 0;
        this.dividerColor = 0;
        this.paint = new Paint();
        init(context, attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.dividerHeight > 0 && this.dividerColor != 0) {
            int measuredHeight = getMeasuredHeight();
            int measuredWidth = getMeasuredWidth();
            this.paint.setColor(this.dividerColor);
            canvas.drawRect(0.0f, measuredHeight - this.dividerHeight, measuredWidth, measuredHeight, this.paint);
        }
    }

    public void setDividerColor(int i) {
        this.dividerColor = i;
    }

    public void setDividerHeight(int i) {
        this.dividerHeight = i;
    }

    public int getDividerColor() {
        return this.dividerColor;
    }

    public int getDividerHeight() {
        return this.dividerHeight;
    }
}
