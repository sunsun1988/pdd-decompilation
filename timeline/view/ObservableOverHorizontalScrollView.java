package com.xunmeng.pinduoduo.timeline.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.xunmeng.pinduoduo.social.common.view.OverHorizontalScrollView;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ObservableOverHorizontalScrollView extends OverHorizontalScrollView {
    private a h;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a(View view, int i, int i2, int i3, int i4);
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        a aVar = this.h;
        if (aVar != null) {
            aVar.a(this, i, i2, i3, i4);
        }
    }

    public ObservableOverHorizontalScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setOnObservableScrollListener(a aVar) {
        this.h = aVar;
    }

    public ObservableOverHorizontalScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
