package com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler;

import android.content.Context;
import android.graphics.Canvas;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ChatParentProductListView extends ParentProductListView {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7033a;
    a b;
    int c;
    int d;
    float e;
    int f;
    boolean g;
    AtomicBoolean h;
    private int w;
    private int x;
    private int y;
    private boolean z;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ChatParentProductListView$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass2 extends StaggeredGridLayoutManager {
        public static com.android.efix.a H;

        public void J(RecyclerView.n nVar) {
            int A;
            if (d.c(new Object[]{nVar}, this, H, false, 20468).f1422a) {
                return;
            }
            if (nVar != null && (A = nVar.A()) < 0) {
                Logger.logI("ChatParentProductListView", "pos is " + A, "0");
                return;
            }
            super.startSmoothScroll(nVar);
        }

        @Override // android.support.v7.widget.RecyclerView.LayoutManager
        public void addDisappearingView(View view) {
            if (d.c(new Object[]{view}, this, H, false, 20428).f1422a) {
                return;
            }
            try {
                super.addDisappearingView(view);
            } catch (Exception e) {
                b.a("ChatParentProductListView addDisappearingView", null, e);
                Logger.e("ChatParentProductListView", e);
            }
        }

        @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
        public boolean canScrollVertically() {
            e c = d.c(new Object[0], this, H, false, 20426);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            ChildRecyclerView findNestedScrollingChildRecyclerView = ChatParentProductListView.this.findNestedScrollingChildRecyclerView();
            if (findNestedScrollingChildRecyclerView == null) {
                return ChatParentProductListView.this.h.get();
            }
            if (findNestedScrollingChildRecyclerView.a()) {
                return ChatParentProductListView.this.h.get() || findNestedScrollingChildRecyclerView.a();
            }
            return false;
        }

        @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
        public void onItemsAdded(RecyclerView recyclerView, int i, int i2) {
            if (d.c(new Object[]{recyclerView, new Integer(i), new Integer(i2)}, this, H, false, 20457).f1422a) {
                return;
            }
            if (ChatParentProductListView.this.useBottomRecProtected()) {
                try {
                    super.onItemsAdded(recyclerView, i, i2);
                    return;
                } catch (Exception e) {
                    b.a("ChatParentProductListView onItemsAdded", null, e);
                    Logger.e("ChatParentProductListView", e);
                    return;
                }
            }
            super.onItemsAdded(recyclerView, i, i2);
        }

        @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
        public void onItemsMoved(RecyclerView recyclerView, int i, int i2, int i3) {
            if (d.c(new Object[]{recyclerView, new Integer(i), new Integer(i2), new Integer(i3)}, this, H, false, 20459).f1422a) {
                return;
            }
            if (ChatParentProductListView.this.useBottomRecProtected()) {
                try {
                    super.onItemsMoved(recyclerView, i, i2, i3);
                    return;
                } catch (Exception e) {
                    b.a("ChatParentProductListView onItemsMoved", null, e);
                    Logger.e("ChatParentProductListView", e);
                    return;
                }
            }
            super.onItemsMoved(recyclerView, i, i2, i3);
        }

        @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
        public void onItemsRemoved(RecyclerView recyclerView, int i, int i2) {
            if (d.c(new Object[]{recyclerView, new Integer(i), new Integer(i2)}, this, H, false, 20458).f1422a) {
                return;
            }
            if (ChatParentProductListView.this.useBottomRecProtected()) {
                try {
                    super.onItemsRemoved(recyclerView, i, i2);
                    return;
                } catch (Exception e) {
                    b.a("ChatParentProductListView onItemsRemoved", null, e);
                    Logger.e("ChatParentProductListView", e);
                    return;
                }
            }
            super.onItemsRemoved(recyclerView, i, i2);
        }

        @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
        public void onItemsUpdated(RecyclerView recyclerView, int i, int i2, Object obj) {
            if (d.c(new Object[]{recyclerView, new Integer(i), new Integer(i2), obj}, this, H, false, 20439).f1422a) {
                return;
            }
            if (ChatParentProductListView.this.useBottomRecProtected()) {
                try {
                    super.onItemsUpdated(recyclerView, i, i2, obj);
                    return;
                } catch (Exception e) {
                    b.a("ChatParentProductListView onItemsUpdated", null, e);
                    Logger.e("ChatParentProductListView", e);
                    return;
                }
            }
            super.onItemsUpdated(recyclerView, i, i2, obj);
        }

        @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
        public void onLayoutChildren(RecyclerView.k kVar, RecyclerView.State state) {
            if (d.c(new Object[]{kVar, state}, this, H, false, 20420).f1422a) {
                return;
            }
            try {
                super.onLayoutChildren(kVar, state);
            } catch (Exception e) {
                b.a("ChatParentProductListView onLayoutChildren", null, e);
                Logger.e("ChatParentProductListView", e);
            }
        }

        @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
        public void scrollToPosition(int i) {
            if (d.c(new Object[]{new Integer(i)}, this, H, false, 20464).f1422a) {
                return;
            }
            super.scrollToPosition(i);
        }

        @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
        public int scrollVerticallyBy(int i, RecyclerView.k kVar, RecyclerView.State state) {
            e c = d.c(new Object[]{new Integer(i), kVar, state}, this, H, false, 20418);
            if (c.f1422a) {
                return ((Integer) c.b).intValue();
            }
            try {
                return super.scrollVerticallyBy(i, kVar, state);
            } catch (Exception e) {
                b.a("ChatParentProductListView scrollVerticallyBy", null, e);
                Logger.e("ChatParentProductListView", e);
                return 0;
            }
        }

        @Override // android.support.v7.widget.RecyclerView.LayoutManager
        public void startSmoothScroll(final RecyclerView.n nVar) {
            if (d.c(new Object[]{nVar}, this, H, false, 20465).f1422a) {
                return;
            }
            if (AbTest.instance().isFlowControl("app_chat_conv_double_click_5460", true)) {
                if (nVar != null) {
                    int A = nVar.A();
                    if (A < 0) {
                        Logger.logI("ChatParentProductListView", "pos is " + A, "0");
                        return;
                    } else if (A <= ChatParentProductListView.this.w) {
                        ChildRecyclerView findNestedScrollingChildRecyclerView = ChatParentProductListView.this.findNestedScrollingChildRecyclerView();
                        if (findNestedScrollingChildRecyclerView != null && !findNestedScrollingChildRecyclerView.a()) {
                            findNestedScrollingChildRecyclerView.scrollToPosition(0);
                        }
                        ChatParentProductListView.this.postDelayed(new Runnable() { // from class: com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ChatParentProductListView.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                AnonymousClass2.this.J(nVar);
                            }
                        }, 50L);
                        return;
                    } else {
                        super.startSmoothScroll(nVar);
                        return;
                    }
                }
                super.startSmoothScroll(nVar);
                return;
            }
            super.startSmoothScroll(nVar);
        }

        AnonymousClass2(int i, int i2) {
            super(i, i2);
        }

        @Override // android.support.v7.widget.StaggeredGridLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
        public boolean supportsPredictiveItemAnimations() {
            return false;
        }
    }

    private void A(Context context) {
        if (d.c(new Object[]{context}, this, f7033a, false, 20422).f1422a) {
            return;
        }
        a aVar = new a(context);
        this.b = aVar;
        this.c = aVar.b(ScreenUtil.getScreenHeight() * 4.0f);
        this.h = new AtomicBoolean(true);
        addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ChatParentProductListView.1
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (i == 0) {
                    ChatParentProductListView.this.B();
                }
            }

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                if (ChatParentProductListView.this.g) {
                    ChatParentProductListView.this.f = 0;
                    ChatParentProductListView.this.g = false;
                }
                ChatParentProductListView.this.f += i2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        int i;
        if (d.c(new Object[0], this, f7033a, false, 20447).f1422a) {
            return;
        }
        if (D() && (i = this.d) != 0) {
            double a2 = this.b.a(i);
            int i2 = this.f;
            if (a2 > i2) {
                a aVar = this.b;
                double d = i2;
                Double.isNaN(d);
                C(aVar.b(a2 - d));
            }
        }
        this.f = 0;
        this.d = 0;
    }

    private void C(int i) {
        ChildRecyclerView findNestedScrollingChildRecyclerView;
        if (!d.c(new Object[]{new Integer(i)}, this, f7033a, false, 20448).f1422a && (findNestedScrollingChildRecyclerView = findNestedScrollingChildRecyclerView()) != null) {
            findNestedScrollingChildRecyclerView.fling(0, i);
        }
    }

    private boolean D() {
        e c = d.c(new Object[0], this, f7033a, false, 20461);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.y == 2 && this.z) {
            return !super.canScrollVertically(1);
        }
        return !canScrollVertically(1);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView, android.view.View
    public boolean canScrollVertically(int i) {
        ChildRecyclerView findNestedScrollingChildRecyclerView;
        e c = d.c(new Object[]{new Integer(i)}, this, f7033a, false, 20435);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.z && this.y == 2 && (findNestedScrollingChildRecyclerView = findNestedScrollingChildRecyclerView()) != null && !findNestedScrollingChildRecyclerView.a()) {
            return findNestedScrollingChildRecyclerView.canScrollVertically(i);
        }
        return super.canScrollVertically(i);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView, android.support.v7.widget.RecyclerView, android.view.View
    public int computeVerticalScrollOffset() {
        ChildRecyclerView findNestedScrollingChildRecyclerView;
        e c = d.c(new Object[0], this, f7033a, false, 20489);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int computeVerticalScrollOffset = super.computeVerticalScrollOffset();
        if (computeVerticalScrollOffset == 0 && (findNestedScrollingChildRecyclerView = findNestedScrollingChildRecyclerView()) != null && !findNestedScrollingChildRecyclerView.a()) {
            return findNestedScrollingChildRecyclerView.computeVerticalScrollOffset() + 1000;
        }
        return computeVerticalScrollOffset;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        e c = d.c(new Object[]{motionEvent}, this, f7033a, false, 20442);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (motionEvent != null && motionEvent.getAction() == 0) {
            this.d = 0;
            stopScroll();
        }
        if (motionEvent != null && motionEvent.getAction() != 0) {
            if (!D()) {
                this.e = 0.0f;
            }
            if (findNestedScrollingChildRecyclerView() == null) {
                this.h.set(true);
            } else {
                this.h.set(true ^ D());
            }
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception e) {
            b.a("ChatParentProductListView dispatchTouchEvent", null, e);
            Logger.e("ChatParentProductListView", e);
            return false;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView
    public ChildRecyclerView findNestedScrollingChildRecyclerView() {
        e c = d.c(new Object[0], this, f7033a, false, 20449);
        if (c.f1422a) {
            return (ChildRecyclerView) c.b;
        }
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter != null && (adapter instanceof BaseLoadingListAdapter)) {
            return ((BaseLoadingListAdapter) adapter).getCurrentChildRecyclerView();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView, com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView, android.support.v7.widget.RecyclerView
    public boolean fling(int i, int i2) {
        e c = d.c(new Object[]{new Integer(i), new Integer(i2)}, this, f7033a, false, 20446);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        boolean fling = super.fling(i, i2);
        if (fling && i2 > 0) {
            this.g = true;
            this.d = i2;
        } else {
            this.d = 0;
        }
        return fling;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView
    public void initLayoutManager(Context context) {
        if (d.c(new Object[]{context}, this, f7033a, false, 20433).f1422a) {
            return;
        }
        setLayoutManager(new AnonymousClass2(2, 1));
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView
    public boolean isChildRecyclerViewCanScrollUp() {
        e c = d.c(new Object[0], this, f7033a, false, 20481);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        ChildRecyclerView findNestedScrollingChildRecyclerView = findNestedScrollingChildRecyclerView();
        if (findNestedScrollingChildRecyclerView != null) {
            return !findNestedScrollingChildRecyclerView.a();
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView
    public void notifyScrollToPosition(int i) {
        if (d.c(new Object[]{new Integer(i)}, this, f7033a, false, 20462).f1422a) {
            return;
        }
        super.notifyScrollToPosition(i);
        if (AbTest.instance().isFlowControl("ab_enable_change_lastY_value_5420", true)) {
            this.e = 0.0f;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView, com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView, android.support.v7.widget.RecyclerView, android.view.View
    public void onDraw(Canvas canvas) {
        if (d.c(new Object[]{canvas}, this, f7033a, false, 20493).f1422a) {
            return;
        }
        super.onDraw(canvas);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView, com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView, android.support.v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), new Integer(i2), new Integer(i3), new Integer(i4)}, this, f7033a, false, 20490).f1422a) {
            return;
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView, android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        boolean z;
        boolean z2;
        e c = d.c(new Object[]{view, new Float(f), new Float(f2)}, this, f7033a, false, 20472);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        ChildRecyclerView findNestedScrollingChildRecyclerView = findNestedScrollingChildRecyclerView();
        if (f2 > 0.0f && !D()) {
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

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView, android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        boolean z;
        boolean z2;
        if (d.c(new Object[]{view, new Integer(i), new Integer(i2), iArr}, this, f7033a, false, 20471).f1422a) {
            return;
        }
        ChildRecyclerView findNestedScrollingChildRecyclerView = findNestedScrollingChildRecyclerView();
        if (i2 > 0 && !D()) {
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

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView, com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView, android.support.v7.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ChildRecyclerView findNestedScrollingChildRecyclerView;
        e c = d.c(new Object[]{motionEvent}, this, f7033a, false, 20445);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.e == 0.0f) {
            this.e = motionEvent.getY();
        }
        if (D() && (findNestedScrollingChildRecyclerView = findNestedScrollingChildRecyclerView()) != null) {
            this.h.set(false);
            findNestedScrollingChildRecyclerView.scrollBy(0, (int) (this.e - motionEvent.getY()));
        }
        if (motionEvent.getAction() == 1) {
            this.h.set(true);
        }
        this.e = motionEvent.getY();
        try {
            return super.onTouchEvent(motionEvent);
        } catch (Exception e) {
            b.a("ChatParentProductListView onTouchEvent", null, e);
            Logger.e("ChatParentProductListView", e);
            return false;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView
    public void scrollToChildRecyclerViewPos(int i, int i2) {
        if (d.c(new Object[]{new Integer(i), new Integer(i2)}, this, f7033a, false, 20436).f1422a) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            ((StaggeredGridLayoutManager) layoutManager).C(i, i2);
            this.e = 0.0f;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView, android.support.v7.widget.RecyclerView
    public void scrollToPosition(final int i) {
        if (d.c(new Object[]{new Integer(i)}, this, f7033a, false, 20463).f1422a) {
            return;
        }
        if (i <= this.w) {
            ChildRecyclerView findNestedScrollingChildRecyclerView = findNestedScrollingChildRecyclerView();
            if (findNestedScrollingChildRecyclerView != null && !findNestedScrollingChildRecyclerView.a()) {
                findNestedScrollingChildRecyclerView.scrollToPosition(0);
            }
            postDelayed(new Runnable() { // from class: com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ChatParentProductListView.3
                @Override // java.lang.Runnable
                public void run() {
                    ChatParentProductListView.super.notifyScrollToPosition(i);
                }
            }, 50L);
            return;
        }
        ChildRecyclerView findNestedScrollingChildRecyclerView2 = findNestedScrollingChildRecyclerView();
        if (findNestedScrollingChildRecyclerView2 != null && !findNestedScrollingChildRecyclerView2.a()) {
            findNestedScrollingChildRecyclerView2.scrollToPosition(0);
            postDelayed(new Runnable() { // from class: com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ChatParentProductListView.4
                @Override // java.lang.Runnable
                public void run() {
                    ChatParentProductListView.super.notifyScrollToPosition(i);
                }
            }, 50L);
            return;
        }
        super.notifyScrollToPosition(i);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView, android.support.v7.widget.RecyclerView
    public void smoothScrollToPosition(final int i) {
        if (d.c(new Object[]{new Integer(i)}, this, f7033a, false, 20470).f1422a) {
            return;
        }
        ChildRecyclerView findNestedScrollingChildRecyclerView = findNestedScrollingChildRecyclerView();
        if (findNestedScrollingChildRecyclerView != null && !findNestedScrollingChildRecyclerView.a() && i == 0) {
            findNestedScrollingChildRecyclerView.scrollToPosition(0);
            postDelayed(new Runnable() { // from class: com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ChatParentProductListView.5
                @Override // java.lang.Runnable
                public void run() {
                    ChatParentProductListView.super.smoothScrollToPosition(i);
                }
            }, 50L);
            return;
        }
        postDelayed(new Runnable() { // from class: com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ChatParentProductListView.6
            @Override // java.lang.Runnable
            public void run() {
                ChatParentProductListView.super.smoothScrollToPosition(i);
            }
        }, 50L);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView, android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if (view2 != null && (view2 instanceof ChildRecyclerView)) {
            return true;
        }
        return false;
    }

    public ChatParentProductListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = 0;
        this.d = 0;
        this.e = 0.0f;
        this.f = 0;
        this.g = false;
        this.z = AbTest.instance().isFlowControl("ab_enable_change_scroll_logic_5440", true);
        A(context);
    }

    public ChatParentProductListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = 0;
        this.d = 0;
        this.e = 0.0f;
        this.f = 0;
        this.g = false;
        this.z = AbTest.instance().isFlowControl("ab_enable_change_scroll_logic_5440", true);
        A(context);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView, android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView
    public void setBottomScene(int i) {
        this.y = i;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView
    public void setChildRecyclerStartPos(int i) {
        this.w = i;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler.ParentProductListView
    public void setChildViewType(int i) {
        this.x = i;
    }
}
