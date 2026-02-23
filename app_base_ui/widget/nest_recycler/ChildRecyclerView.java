package com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler;

import android.content.Context;
import android.graphics.Canvas;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ChildRecyclerView extends ProductListView {
    private a h;
    private int i;
    private int j;
    private boolean k;
    private int l;
    private ParentProductListView m;
    private int n;

    public boolean a() {
        return !canScrollVertically(-1);
    }

    static /* synthetic */ int g(ChildRecyclerView childRecyclerView, int i) {
        int i2 = childRecyclerView.l + i;
        childRecyclerView.l = i2;
        return i2;
    }

    private void o(Context context) {
        a aVar = new a(context);
        this.h = aVar;
        this.i = aVar.b(ScreenUtil.getScreenHeight() * 4.0f);
        setOverScrollMode(2);
        p();
    }

    private void p() {
        addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ChildRecyclerView.1
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                if (i == 0) {
                    ChildRecyclerView.this.q();
                }
                ChildRecyclerView.this.n = i;
                super.onScrollStateChanged(recyclerView, i);
            }

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                if (ChildRecyclerView.this.k) {
                    ChildRecyclerView.this.l = 0;
                    ChildRecyclerView.this.k = false;
                }
                ChildRecyclerView.g(ChildRecyclerView.this, i2);
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0) {
            this.j = 0;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public ChildRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i = 0;
        this.j = 0;
        this.k = false;
        this.l = 0;
        this.m = null;
        o(context);
    }

    public ChildRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = 0;
        this.j = 0;
        this.k = false;
        this.l = 0;
        this.m = null;
        o(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        int i;
        ParentProductListView r = r();
        this.m = r;
        if (r != null && a() && (i = this.j) != 0) {
            double a2 = this.h.a(i);
            if (a2 > Math.abs(this.l)) {
                ParentProductListView parentProductListView = this.m;
                a aVar = this.h;
                double d = this.l;
                Double.isNaN(d);
                parentProductListView.fling(0, -aVar.b(a2 + d));
            }
            this.l = 0;
            this.j = 0;
        }
    }

    private ParentProductListView r() {
        ViewParent parent = getParent();
        if (parent == null) {
            return null;
        }
        while (!(parent instanceof ParentProductListView)) {
            if (parent == null) {
                return null;
            }
            parent = parent.getParent();
        }
        return (ParentProductListView) parent;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView, android.support.v7.widget.RecyclerView
    public boolean fling(int i, int i2) {
        if (!isAttachedToWindow()) {
            return false;
        }
        boolean fling = super.fling(i, i2);
        if (fling && i2 < 0) {
            this.k = true;
            this.j = i2;
        } else {
            this.j = 0;
        }
        return fling;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView, android.support.v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView, android.support.v7.widget.RecyclerView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.support.v7.widget.RecyclerView
    public void scrollToPosition(int i) {
        super.scrollToPosition(i);
    }
}
