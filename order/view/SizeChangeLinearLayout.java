package com.xunmeng.pinduoduo.order.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SizeChangeLinearLayout extends LinearLayout {
    private final List<a> c;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void d(int i, int i2);
    }

    public void a(a aVar) {
        this.c.add(aVar);
    }

    public void b() {
        this.c.clear();
    }

    public SizeChangeLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new ArrayList();
    }

    public SizeChangeLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = new ArrayList();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        for (int i5 = 0; i5 < l.u(this.c); i5++) {
            ((a) l.y(this.c, i5)).d(i3 - i, i4 - i2);
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }
}
