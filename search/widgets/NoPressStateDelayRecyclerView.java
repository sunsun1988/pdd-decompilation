package com.xunmeng.pinduoduo.search.widgets;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.View;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class NoPressStateDelayRecyclerView extends RecyclerView {

    /* renamed from: a  reason: collision with root package name */
    private int f20494a;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.RecyclerView, android.view.View
    public void onMeasure(int i, int i2) {
        int i3 = this.f20494a;
        if (i3 > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
    }

    public NoPressStateDelayRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public NoPressStateDelayRecyclerView(Context context) {
        super(context);
    }

    public void setMaxHeight(int i) {
        this.f20494a = i;
    }

    public NoPressStateDelayRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
