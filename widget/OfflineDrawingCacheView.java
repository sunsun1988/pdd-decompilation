package com.xunmeng.pinduoduo.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class OfflineDrawingCacheView extends ViewGroup {
    private ViewGroup c;
    private final List<View> d;

    private Bitmap e(View view) {
        view.setDrawingCacheEnabled(true);
        return com.xunmeng.pinduoduo.util.o.c(view);
    }

    public void a(int i, int i2) {
        measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
        layout(0, 0, getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.c.layout(i, i2, i3, i4);
    }

    @Override // android.view.View
    public void setDrawingCacheEnabled(boolean z) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.d);
        while (V.hasNext()) {
            View view = (View) V.next();
            if (view != null) {
                view.setDrawingCacheEnabled(false);
            }
        }
        this.d.clear();
        super.setDrawingCacheEnabled(z);
    }

    public OfflineDrawingCacheView(Context context, ViewGroup viewGroup) {
        super(context);
        this.d = new ArrayList();
        this.c = viewGroup;
        addView(viewGroup);
    }

    public Bitmap b(int i) {
        View findViewById = findViewById(i);
        if (findViewById == null) {
            return null;
        }
        this.d.add(findViewById);
        return e(findViewById);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.c.measure(i, i2);
    }
}
