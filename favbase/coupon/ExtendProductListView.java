package com.xunmeng.pinduoduo.favbase.coupon;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.favbase.q;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ExtendProductListView extends ProductListView {

    /* renamed from: a  reason: collision with root package name */
    private q f15032a;

    @Override // android.support.v7.widget.RecyclerView
    public void addItemDecoration(RecyclerView.ItemDecoration itemDecoration) {
        if (com.xunmeng.pinduoduo.favbase.n.a.x() && (itemDecoration instanceof q)) {
            this.f15032a = (q) itemDecoration;
        }
        super.addItemDecoration(itemDecoration);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView, android.support.v7.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (com.xunmeng.pinduoduo.favbase.n.a.x() && this.f15032a != null) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1 && this.f15032a.c(motionEvent)) {
                    return true;
                }
            } else {
                this.f15032a.b(motionEvent);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public ExtendProductListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ExtendProductListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
