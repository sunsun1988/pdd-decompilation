package com.xunmeng.pinduoduo.search.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SortBarRecyclerView extends RecyclerView {

    /* renamed from: a  reason: collision with root package name */
    private int f20502a;
    private int b;
    private Paint c;

    private void d(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.cR);
        if (obtainStyledAttributes != null) {
            this.f20502a = obtainStyledAttributes.getDimensionPixelSize(1, 0);
            this.b = obtainStyledAttributes.getColor(0, 0);
            obtainStyledAttributes.recycle();
        }
    }

    public SortBarRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20502a = 0;
        this.b = 0;
        this.c = new Paint();
        d(context, attributeSet);
    }

    public SortBarRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f20502a = 0;
        this.b = 0;
        this.c = new Paint();
        d(context, attributeSet);
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f20502a > 0 && this.b != 0) {
            int measuredHeight = getMeasuredHeight();
            int measuredWidth = getMeasuredWidth();
            this.c.setColor(this.b);
            canvas.drawRect(0.0f, measuredHeight - this.f20502a, measuredWidth, measuredHeight, this.c);
        }
    }
}
