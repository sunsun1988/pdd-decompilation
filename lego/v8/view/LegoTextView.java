package com.xunmeng.pinduoduo.lego.v8.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
class LegoTextView extends TextView {
    private d b;

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        d dVar = this.b;
        if (dVar != null) {
            return dVar.a(0, i);
        }
        return super.canScrollHorizontally(i);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        d dVar = this.b;
        if (dVar != null) {
            return dVar.a(1, i);
        }
        return super.canScrollVertically(i);
    }

    public LegoTextView(Context context) {
        super(context);
    }

    public void a(d dVar) {
        this.b = dVar;
    }

    public LegoTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LegoTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
