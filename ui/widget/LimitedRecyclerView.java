package com.xunmeng.pinduoduo.ui.widget;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class LimitedRecyclerView extends RecyclerView {
    private int mMaxHeight;

    @Override // android.support.v7.widget.RecyclerView, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int i3 = this.mMaxHeight;
        if (size > i3) {
            size = i3;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, mode));
    }

    public LimitedRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LimitedRecyclerView(Context context) {
        super(context);
    }

    public void setMaxHeight(int i) {
        this.mMaxHeight = i;
    }

    public LimitedRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
