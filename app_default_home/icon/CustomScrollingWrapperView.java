package com.xunmeng.pinduoduo.app_default_home.icon;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.xunmeng.pinduoduo.widget.ScrollingWrapperView;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class CustomScrollingWrapperView extends ScrollingWrapperView {
    private a j;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void a(View view, int i, int i2, int i3, int i4);
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        a aVar = this.j;
        if (aVar != null) {
            aVar.a(this, i, i2, i3, i4);
        }
    }

    public CustomScrollingWrapperView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public CustomScrollingWrapperView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setCustomScrollChangedListener(a aVar) {
        this.j = aVar;
    }
}
