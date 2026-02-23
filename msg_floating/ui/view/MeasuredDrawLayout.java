package com.xunmeng.pinduoduo.msg_floating.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MeasuredDrawLayout extends RelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    private a f18215a;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a(int i, int i2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        a aVar = this.f18215a;
        if (aVar != null) {
            aVar.a(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public MeasuredDrawLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public MeasuredDrawLayout(Context context) {
        super(context);
    }

    public void setMeasureCallback(a aVar) {
        this.f18215a = aVar;
    }

    public MeasuredDrawLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
