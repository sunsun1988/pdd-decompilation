package com.xunmeng.pinduoduo.wallet.common.card.rec;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ListView;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MaxListView extends ListView {
    private float b;
    private boolean c;

    public void setMaxHeight(int i) {
        this.b = i;
        requestLayout();
    }

    public void a(boolean z) {
        this.c = z;
        requestLayout();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.c) {
            int size = View.MeasureSpec.getSize(i2);
            float f = this.b;
            if (f <= size && f > -1.0f) {
                i2 = View.MeasureSpec.makeMeasureSpec(Float.valueOf(f).intValue(), Integer.MIN_VALUE);
            }
        }
        super.onMeasure(i, i2);
    }

    public MaxListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.bD);
            this.b = obtainStyledAttributes.getDimension(1, 0.0f);
            this.c = obtainStyledAttributes.getBoolean(0, false);
            obtainStyledAttributes.recycle();
        }
    }

    public MaxListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.bD);
            this.b = obtainStyledAttributes.getDimension(1, 0.0f);
            obtainStyledAttributes.recycle();
        }
    }
}
