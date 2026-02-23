package com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler;

import android.content.Context;
import android.graphics.Canvas;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ParentProductListView extends ProductListView {
    public static com.android.efix.a o;

    /* renamed from: a  reason: collision with root package name */
    private int f7041a;
    private int b;
    private int c;
    private boolean d;
    private boolean e;
    private int f;
    private int g;
    private boolean h;
    private boolean i;
    private int j;
    private VelocityTracker k;
    a p;
    int q;
    int r;
    float s;
    int t;
    boolean u;
    AtomicBoolean v;

    private void childFling(int i) {
        ChildRecyclerView findNestedScrollingChildRecyclerView;
        if (!d.c(new Object[]{new Integer(i)}, this, o, false, 20441).f1422a && (findNestedScrollingChildRecyclerView = findNestedScrollingChildRecyclerView()) != null) {
            findNestedScrollingChildRecyclerView.fling(0, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchChildFling() {
        int i;
        if (d.c(new Object[0], this, o, false, 20440).f1422a) {
            return;
        }
        if (isScrollEnd() && (i = this.r) != 0) {
            double a2 = this.p.a(i);
            int i2 = this.t;
            if (a2 > i2) {
                a aVar = this.p;
                double d = i2;
                Double.isNaN(d);
                childFling(aVar.b(a2 - d));
            }
        }
        this.t = 0;
        this.r = 0;
    }

    private void init(Context context) {
        if (d.c(new Object[]{context}, this, o, false, 20424).f1422a) {
            return;
        }
        a aVar = new a(context);
        this.p = aVar;
        this.q = aVar.b(ScreenUtil.getScreenHeight() * 4.0f);
        this.v = new AtomicBoolean(true);
        addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView.1
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (i == 0) {
                    ParentProductListView.this.dispatchChildFling();
                }
            }

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                if (ParentProductListView.this.u) {
                    ParentProductListView.this.t = 0;
                    ParentProductListView.this.u = false;
                }
                ParentProductListView.this.t += i2;
            }
        });
    }

    private boolean isScrollEnd() {
        e c = d.c(new Object[0], this, o, false, 20455);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.c == 2 && this.d) {
            return !super.canScrollVertically(1);
        }
        return !canScrollVertically(1);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        ChildRecyclerView findNestedScrollingChildRecyclerView;
        e c = d.c(new Object[]{new Integer(i)}, this, o, false, 20427);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.d && this.c == 2 && (findNestedScrollingChildRecyclerView = findNestedScrollingChildRecyclerView()) != null && !findNestedScrollingChildRecyclerView.a()) {
            return findNestedScrollingChildRecyclerView.canScrollVertically(i);
        }
        return super.canScrollVertically(i);
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.View
    public int computeVerticalScrollOffset() {
        ChildRecyclerView findNestedScrollingChildRecyclerView;
        e c = d.c(new Object[0], this, o, false, 20487);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int computeVerticalScrollOffset = super.computeVerticalScrollOffset();
        if (computeVerticalScrollOffset == 0 && (findNestedScrollingChildRecyclerView = findNestedScrollingChildRecyclerView()) != null && !findNestedScrollingChildRecyclerView.a()) {
            return findNestedScrollingChildRecyclerView.computeVerticalScrollOffset() + 1000;
        }
        return computeVerticalScrollOffset;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e c = d.c(new Object[]{motionEvent}, this, o, false, 20430);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (motionEvent != null && motionEvent.getAction() == 0) {
            this.r = 0;
            stopScroll();
        }
        if (motionEvent != null && motionEvent.getAction() != 0) {
            if (!isScrollEnd()) {
                this.s = 0.0f;
            }
            if (findNestedScrollingChildRecyclerView() == null) {
                this.v.set(true);
            } else {
                this.v.set(true ^ isScrollEnd());
            }
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception e) {
            b.a("ParentRecyclerView dispatchTouchEvent", null, e);
            Logger.e("ParentRecyclerView", e);
            return false;
        }
    }

    public ChildRecyclerView findNestedScrollingChildRecyclerView() {
        e c = d.c(new Object[0], this, o, false, 20454);
        if (c.f1422a) {
            return (ChildRecyclerView) c.b;
        }
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter instanceof BaseLoadingListAdapter) {
            if (this.e && this.c == this.f) {
                RecyclerView.LayoutManager layoutManager = getLayoutManager();
                if (layoutManager instanceof StaggeredGridLayoutManager) {
                    int[] w = ((StaggeredGridLayoutManager) layoutManager).w(null);
                    if (Math.max(w[0], w[w.length - 1]) == adapter.getItemCount() - 1) {
                        return ((BaseLoadingListAdapter) adapter).getCurrentChildRecyclerView();
                    }
                }
            } else {
                return ((BaseLoadingListAdapter) adapter).getCurrentChildRecyclerView();
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView, android.support.v7.widget.RecyclerView
    public boolean fling(int i, int i2) {
        e c = d.c(new Object[]{new Integer(i), new Integer(i2)}, this, o, false, 20438);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        boolean fling = super.fling(i, i2);
        if (fling && i2 > 0) {
            this.u = true;
            this.r = i2;
        } else {
            this.r = 0;
        }
        return fling;
    }

    public void initLayoutManager(Context context) {
        if (d.c(new Object[]{context}, this, o, false, 20425).f1422a) {
            return;
        }
        setLayoutManager(new StaggeredGridLayoutManager(2, 1) { // from class: com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView.2
            public static com.android.efix.a H;

            @Override // android.support.v7.widget.RecyclerView.LayoutManager
            public void addDisappearingView(View view) {
                if (d.c(new Object[]{view}, this, H, false, 20431).f1422a) {
                    return;
                }
                try {
                    super.addDisappearingView(view);
                } catch (Exception e) {
                    b.a("ParentRecyclerView addDisappearingView", null, e);
                    Logger.e("ParentRecyclerView", e);
                }
            }

            @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                e c = d.c(new Object[0], this, H, false, 20423);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                ChildRecyclerView findNestedScrollingChildRecyclerView = ParentProductListView.this.findNestedScrollingChildRecyclerView();
                if (findNestedScrollingChildRecyclerView == null) {
                    return ParentProductListView.this.v.get();
                }
                if (findNestedScrollingChildRecyclerView.a()) {
                    return ParentProductListView.this.v.get() || findNestedScrollingChildRecyclerView.a();
                }
                return false;
            }

            @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
            public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
                if (d.c(new Object[]{recyclerView, new Integer(i), new Integer(i2)}, this, H, false, 20434).f1422a) {
                    return;
                }
                if (ParentProductListView.this.useBottomRecProtected()) {
                    try {
                        super.onItemsAdded(recyclerView, i, i2);
                        return;
                    } catch (Exception e) {
                        b.a("ParentRecyclerView onItemsAdded", null, e);
                        Logger.e("ParentRecyclerView", e);
                        return;
                    }
                }
                super.onItemsAdded(recyclerView, i, i2);
            }

            @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
            public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
                if (d.c(new Object[]{recyclerView, new Integer(i), new Integer(i2), new Integer(i3)}, this, H, false, 20451).f1422a) {
                    return;
                }
                if (ParentProductListView.this.useBottomRecProtected()) {
                    try {
                        super.onItemsMoved(recyclerView, i, i2, i3);
                        return;
                    } catch (Exception e) {
                        b.a("ParentRecyclerView onItemsMoved", null, e);
                        Logger.e("ParentRecyclerView", e);
                        return;
                    }
                }
                super.onItemsMoved(recyclerView, i, i2, i3);
            }

            @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
            public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
                if (d.c(new Object[]{recyclerView, new Integer(i), new Integer(i2)}, this, H, false, 20444).f1422a) {
                    return;
                }
                if (ParentProductListView.this.useBottomRecProtected()) {
                    try {
                        super.onItemsRemoved(recyclerView, i, i2);
                        return;
                    } catch (Exception e) {
                        b.a("ParentRecyclerView onItemsRemoved", null, e);
                        Logger.e("ParentRecyclerView", e);
                        return;
                    }
                }
                super.onItemsRemoved(recyclerView, i, i2);
            }

            @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
            public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
                if (d.c(new Object[]{recyclerView, new Integer(i), new Integer(i2), obj}, this, H, false, 20432).f1422a) {
                    return;
                }
                if (ParentProductListView.this.useBottomRecProtected()) {
                    try {
                        super.onItemsUpdated(recyclerView, i, i2, obj);
                        return;
                    } catch (Exception e) {
                        b.a("ParentRecyclerView onItemsUpdated", null, e);
                        Logger.e("ParentRecyclerView", e);
                        return;
                    }
                }
                super.onItemsUpdated(recyclerView, i, i2, obj);
            }

            @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
            public void onLayoutChildren(RecyclerView.k kVar, RecyclerView.State state) {
                if (d.c(new Object[]{kVar, state}, this, H, false, 20421).f1422a) {
                    return;
                }
                try {
                    super.onLayoutChildren(kVar, state);
                } catch (Exception e) {
                    b.a("ParentRecyclerView onLayoutChildren", null, e);
                    Logger.e("ParentRecyclerView", e);
                }
            }

            @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
            public int scrollVerticallyBy(int i, RecyclerView.k kVar, RecyclerView.State state) {
                e c = d.c(new Object[]{new Integer(i), kVar, state}, this, H, false, 20419);
                if (c.f1422a) {
                    return ((Integer) c.b).intValue();
                }
                try {
                    return super.scrollVerticallyBy(i, kVar, state);
                } catch (Exception e) {
                    b.a("ParentRecyclerView scrollVerticallyBy", null, e);
                    Logger.e("ParentRecyclerView", e);
                    return 0;
                }
            }

            @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
            public boolean supportsPredictiveItemAnimations() {
                return false;
            }
        });
    }

    public boolean isChildRecyclerViewCanScrollUp() {
        e c = d.c(new Object[0], this, o, false, 20484);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        ChildRecyclerView findNestedScrollingChildRecyclerView = findNestedScrollingChildRecyclerView();
        if (findNestedScrollingChildRecyclerView != null) {
            return !findNestedScrollingChildRecyclerView.a();
        }
        return false;
    }

    public void notifyScrollToPosition(int i) {
        if (d.c(new Object[]{new Integer(i)}, this, o, false, 20456).f1422a) {
            return;
        }
        super.scrollToPosition(i);
        if (AbTest.instance().isFlowControl("ab_enable_change_lastY_value_5420", true)) {
            this.s = 0.0f;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView, android.support.v7.widget.RecyclerView, android.view.View
    public void onDraw(Canvas canvas) {
        if (d.c(new Object[]{canvas}, this, o, false, 20497).f1422a) {
            return;
        }
        super.onDraw(canvas);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView, android.support.v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), new Integer(i2), new Integer(i3), new Integer(i4)}, this, o, false, 20495).f1422a) {
            return;
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        boolean z;
        boolean z2;
        e c = d.c(new Object[]{view, new Float(f), new Float(f2)}, this, o, false, 20478);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        ChildRecyclerView findNestedScrollingChildRecyclerView = findNestedScrollingChildRecyclerView();
        if (f2 > 0.0f && !isScrollEnd()) {
            z = true;
        } else {
            z = false;
        }
        if (f2 < 0.0f && findNestedScrollingChildRecyclerView != null && findNestedScrollingChildRecyclerView.a()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return false;
        }
        fling(0, (int) f2);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        boolean z;
        boolean z2;
        if (d.c(new Object[]{view, new Integer(i), new Integer(i2), iArr}, this, o, false, 20475).f1422a) {
            return;
        }
        ChildRecyclerView findNestedScrollingChildRecyclerView = findNestedScrollingChildRecyclerView();
        if (i2 > 0 && !isScrollEnd()) {
            z = true;
        } else {
            z = false;
        }
        if (i2 < 0 && findNestedScrollingChildRecyclerView != null && findNestedScrollingChildRecyclerView.a()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z || z2) {
            scrollBy(0, i2);
            iArr[1] = i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b5  */
    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView, android.support.v7.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void scrollToChildRecyclerViewPos(int i, int i2) {
        if (d.c(new Object[]{new Integer(i), new Integer(i2)}, this, o, false, 20429).f1422a) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            ((StaggeredGridLayoutManager) layoutManager).C(i, i2);
            this.s = 0.0f;
        }
    }

    @Override // android.support.v7.widget.RecyclerView
    public void scrollToPosition(final int i) {
        if (d.c(new Object[]{new Integer(i)}, this, o, false, 20466).f1422a) {
            return;
        }
        if (i <= this.f7041a) {
            ChildRecyclerView findNestedScrollingChildRecyclerView = findNestedScrollingChildRecyclerView();
            if (findNestedScrollingChildRecyclerView != null && !findNestedScrollingChildRecyclerView.a()) {
                findNestedScrollingChildRecyclerView.scrollToPosition(0);
            }
            postDelayed(new Runnable() { // from class: com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView.3
                @Override // java.lang.Runnable
                public void run() {
                    ParentProductListView.super.scrollToPosition(i);
                }
            }, 50L);
            return;
        }
        ChildRecyclerView findNestedScrollingChildRecyclerView2 = findNestedScrollingChildRecyclerView();
        if (findNestedScrollingChildRecyclerView2 != null) {
            findNestedScrollingChildRecyclerView2.scrollToPosition(0);
        }
        postDelayed(new Runnable() { // from class: com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView.4
            @Override // java.lang.Runnable
            public void run() {
                ParentProductListView parentProductListView = ParentProductListView.this;
                ParentProductListView.super.scrollToPosition(parentProductListView.f7041a);
            }
        }, 50L);
    }

    @Override // android.support.v7.widget.RecyclerView
    public void smoothScrollToPosition(final int i) {
        if (d.c(new Object[]{new Integer(i)}, this, o, false, 20467).f1422a) {
            return;
        }
        ChildRecyclerView findNestedScrollingChildRecyclerView = findNestedScrollingChildRecyclerView();
        if (findNestedScrollingChildRecyclerView != null && !findNestedScrollingChildRecyclerView.a() && i == 0) {
            findNestedScrollingChildRecyclerView.scrollToPosition(0);
            postDelayed(new Runnable() { // from class: com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView.5
                @Override // java.lang.Runnable
                public void run() {
                    ParentProductListView.super.smoothScrollToPosition(i);
                }
            }, 50L);
            return;
        }
        postDelayed(new Runnable() { // from class: com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView.6
            @Override // java.lang.Runnable
            public void run() {
                ParentProductListView.super.smoothScrollToPosition(i);
            }
        }, 50L);
    }

    public boolean useBottomRecProtected() {
        e c = d.c(new Object[0], this, o, false, 20501);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_use_bottom_rec_protected_5410", true);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if (view2 != null && (view2 instanceof ChildRecyclerView)) {
            return true;
        }
        return false;
    }

    public ParentProductListView(Context context) {
        super(context);
        this.q = 0;
        this.r = 0;
        this.s = 0.0f;
        this.t = 0;
        this.u = false;
        this.d = AbTest.instance().isFlowControl("ab_enable_change_scroll_logic_5440", true);
        this.e = AbTest.instance().isFlowControl("ab_app_base_ui_enable_return_recyclerview_5660", false);
        this.f = 6;
        this.g = 2;
        this.h = AbTest.instance().isFlowControl("ab_base_ui_parent_recyclerview_5890", false);
        this.i = AbTest.instance().isFlowControl("ab_base_ui_parent_new_on_touch_6320", false);
        init(context);
    }

    public ParentProductListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.q = 0;
        this.r = 0;
        this.s = 0.0f;
        this.t = 0;
        this.u = false;
        this.d = AbTest.instance().isFlowControl("ab_enable_change_scroll_logic_5440", true);
        this.e = AbTest.instance().isFlowControl("ab_app_base_ui_enable_return_recyclerview_5660", false);
        this.f = 6;
        this.g = 2;
        this.h = AbTest.instance().isFlowControl("ab_base_ui_parent_recyclerview_5890", false);
        this.i = AbTest.instance().isFlowControl("ab_base_ui_parent_new_on_touch_6320", false);
        init(context);
    }

    public ParentProductListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.q = 0;
        this.r = 0;
        this.s = 0.0f;
        this.t = 0;
        this.u = false;
        this.d = AbTest.instance().isFlowControl("ab_enable_change_scroll_logic_5440", true);
        this.e = AbTest.instance().isFlowControl("ab_app_base_ui_enable_return_recyclerview_5660", false);
        this.f = 6;
        this.g = 2;
        this.h = AbTest.instance().isFlowControl("ab_base_ui_parent_recyclerview_5890", false);
        this.i = AbTest.instance().isFlowControl("ab_base_ui_parent_new_on_touch_6320", false);
        init(context);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return true;
    }

    public void setBottomScene(int i) {
        this.c = i;
    }

    public void setChildRecyclerStartPos(int i) {
        this.f7041a = i;
    }

    public void setChildViewType(int i) {
        this.b = i;
    }
}
