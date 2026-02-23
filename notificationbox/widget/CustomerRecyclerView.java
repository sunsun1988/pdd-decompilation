package com.xunmeng.pinduoduo.notificationbox.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CustomerRecyclerView extends ProductListView {

    /* renamed from: a  reason: collision with root package name */
    private a f18570a;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a(int i, int i2, int i3, int i4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.RecyclerView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a aVar = this.f18570a;
        if (aVar != null) {
            aVar.a(i, i2, i3, i4);
        }
    }

    public CustomerRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void setOnSizeChangedListener(a aVar) {
        this.f18570a = aVar;
    }

    public CustomerRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
