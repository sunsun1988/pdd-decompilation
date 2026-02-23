package com.xunmeng.pinduoduo.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class OnSizeChangedFrameLayout extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private a f26193a;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void dd(int i, int i2, int i3, int i4);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a aVar = this.f26193a;
        if (aVar != null) {
            aVar.dd(i, i2, i3, i4);
        }
    }

    public OnSizeChangedFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setOnSizeChangedListener(a aVar) {
        this.f26193a = aVar;
    }

    public OnSizeChangedFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
