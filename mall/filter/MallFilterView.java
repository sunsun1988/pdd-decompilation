package com.xunmeng.pinduoduo.mall.filter;

import android.app.Activity;
import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.c.ac;
import com.xunmeng.pinduoduo.mall.c.s;
import com.xunmeng.pinduoduo.mall.filter.i;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui.widget.ScrollingWrapperVerticalView;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallFilterView extends RelativeLayout implements View.OnClickListener {
    private static final int q = ScreenUtil.dip2px(148.0f);
    private static final int r = getSearchFilterContainerMaxHeight();
    private Object A;
    private View.OnClickListener B;
    private View.OnClickListener C;
    private i D;
    private m E;
    private boolean F;
    private boolean G;
    private ImpressionTracker H;
    private h I;
    private PDDFragment J;
    private View K;
    private boolean L;
    private a M;
    private int N;
    private final Runnable O;
    private final boolean P;
    private Context s;
    private ViewGroup t;
    private FrameLayout u;
    private TextView v;
    private TextView w;
    private RecyclerView x;
    private RecyclerView y;
    private LoadingViewHolder z;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a(boolean z);
    }

    public MallFilterView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void b() {
        setVisibility(0);
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Mall, "MallFilterView#show", this.O, 30L);
        ImpressionTracker impressionTracker = this.H;
        if (impressionTracker != null) {
            impressionTracker.startTracking();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(int i) {
        S(i, true);
    }

    private void Q(Context context, View view) {
        this.s = context;
        this.u = (FrameLayout) findViewById(R.id.pdd_res_0x7f090730);
        this.v = (TextView) findViewById(R.id.pdd_res_0x7f09187d);
        this.w = (TextView) findViewById(R.id.pdd_res_0x7f091aea);
        this.y = (RecyclerView) findViewById(R.id.pdd_res_0x7f091380);
        this.x = (RecyclerView) findViewById(R.id.pdd_res_0x7f090ce9);
        this.t = (ViewGroup) findViewById(R.id.pdd_res_0x7f090071);
        this.z = new LoadingViewHolder();
        setOnClickListener(this);
        this.v.setOnClickListener(this);
        this.w.setOnClickListener(this);
        R();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.t.getLayoutParams();
        layoutParams.height = r;
        this.t.setLayoutParams(layoutParams);
        RecyclerView recyclerView = this.x;
        i iVar = this.D;
        this.H = new ImpressionTracker(new RecyclerViewTrackableManager(recyclerView, iVar, iVar));
        this.t.addOnLayoutChangeListener(new View.OnLayoutChangeListener(this) { // from class: com.xunmeng.pinduoduo.mall.filter.a

            /* renamed from: a  reason: collision with root package name */
            private final MallFilterView f17631a;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17631a = this;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                this.f17631a.i(view2, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
        if (s.b() && (context instanceof Activity)) {
            Window window = ((Activity) context).getWindow();
            if (window == null) {
                return;
            }
            ViewGroup viewGroup = (ViewGroup) window.getDecorView();
            View view2 = new View(context);
            this.K = view2;
            view2.setBackgroundColor(ac.b("#99000000"));
            W();
            if (this.K.getParent() == null && viewGroup != null) {
                viewGroup.addView(this.K);
            }
            this.K.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.filter.b

                /* renamed from: a  reason: collision with root package name */
                private final MallFilterView f17632a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    this.f17632a.h(view3);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17632a = this;
                }
            });
            return;
        }
        view.setBackgroundColor(ac.b("#99000000"));
    }

    private void R() {
        i iVar = new i(this.s);
        this.D = iVar;
        iVar.h(new i.a(this) { // from class: com.xunmeng.pinduoduo.mall.filter.c
            private final MallFilterView b;

            @Override // com.xunmeng.pinduoduo.mall.filter.i.a
            public void a(int i) {
                this.b.g(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.x.setLayoutManager(new LinearLayoutManager(this.s));
        this.x.setAdapter(this.D);
        this.E = new m(this.s, this.y, this.J);
        this.y.setLayoutManager(new LinearLayoutManager(this.s));
        this.y.setAdapter(this.E);
        this.y.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.mall.filter.MallFilterView.1
            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                super.onScrollStateChanged(recyclerView, i);
                if (i != 1 && i != 2) {
                    MallFilterView.this.F = false;
                    return;
                }
                MallFilterView mallFilterView = MallFilterView.this;
                mallFilterView.F = true ^ mallFilterView.G;
                MallFilterView.this.G = false;
            }

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                MallFilterView.this.T(recyclerView);
            }
        });
    }

    private void S(int i, boolean z) {
        int b = com.xunmeng.pinduoduo.mall.c.j.b(this.y);
        int c = com.xunmeng.pinduoduo.mall.c.j.c(this.y);
        this.G = true;
        if (i <= c && i >= b) {
            int i2 = i - b;
            if (i2 >= 0 && i2 < this.y.getChildCount()) {
                int top = this.y.getChildAt(i2).getTop();
                if (z) {
                    this.y.smoothScrollBy(0, top);
                    return;
                } else {
                    this.y.scrollBy(0, top);
                    return;
                }
            }
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.y.getLayoutManager();
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(i, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T(RecyclerView recyclerView) {
        int i;
        if (!this.F) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        int i2 = 0;
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            i = linearLayoutManager.findLastVisibleItemPosition();
            if (com.xunmeng.pinduoduo.mall.c.j.a(linearLayoutManager.getChildAt(0)) <= ScreenUtil.dip2px(38.0f)) {
                i2 = Math.min(findFirstVisibleItemPosition + 1, i);
            } else {
                i2 = findFirstVisibleItemPosition;
            }
        } else {
            i = 0;
        }
        this.D.g(i2);
        if (this.E != null) {
            if (recyclerView.canScrollVertically(1) && i != this.E.getItemCount()) {
                this.x.smoothScrollToPosition(i2);
            } else {
                this.x.smoothScrollToPosition(this.D.getItemCount() - 1);
            }
        }
        this.D.notifyDataSetChanged();
    }

    private void U(boolean z) {
        int i;
        if (z) {
            i = r;
        } else {
            i = 0;
        }
        int d = com.xunmeng.pinduoduo.mall.c.j.d(this.y);
        this.N = d;
        int i2 = r;
        if (d < i2) {
            if (d >= i) {
                this.N = Math.min(i2, d);
            } else {
                this.N = Math.max(q, d);
            }
        } else if (d > i2 && i <= i2) {
            this.N = i2;
        }
        ViewGroup.LayoutParams layoutParams = this.t.getLayoutParams();
        layoutParams.height = this.N;
        this.t.setLayoutParams(layoutParams);
    }

    private void V(View view) {
        h hVar = this.I;
        if (hVar != null) {
            hVar.e();
        }
        View.OnClickListener onClickListener = this.C;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    private void W() {
        if (this.P) {
            ThreadPool.getInstance().removeUiTask(this.O);
        }
        View view = this.K;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        }
    }

    private static int getSearchFilterContainerMaxHeight() {
        int i = com.xunmeng.pinduoduo.app_search_common.b.a.N;
        return (ScreenUtil.getDisplayWidth() - i) - com.xunmeng.pinduoduo.app_search_common.b.a.I;
    }

    public void a(h hVar, boolean z) {
        boolean z2;
        this.I = hVar;
        List<f> j = hVar.j();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(j) == 0) {
            return;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(j) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.L = z2;
        if (!z) {
            U(z);
            return;
        }
        d(true);
        this.D.c(j, true);
        this.E.b(j, this.L);
        U(z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ViewGroup.LayoutParams layoutParams = this.u.getLayoutParams();
        layoutParams.height = this.t.getMeasuredHeight();
        this.u.setLayoutParams(layoutParams);
    }

    public void setConfirmListener(View.OnClickListener onClickListener) {
        this.C = onClickListener;
        if (this.B != null) {
            return;
        }
        View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.filter.d

            /* renamed from: a  reason: collision with root package name */
            private final MallFilterView f17633a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f17633a.f(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17633a = this;
            }
        };
        this.B = onClickListener2;
        m mVar = this.E;
        if (mVar != null) {
            mVar.c(onClickListener2);
        }
    }

    public void setFragment(PDDFragment pDDFragment) {
        this.J = pDDFragment;
        m mVar = this.E;
        if (mVar != null) {
            mVar.a(pDDFragment);
        }
    }

    public MallFilterView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.F = false;
        this.G = false;
        this.H = null;
        this.L = false;
        this.O = new Runnable() { // from class: com.xunmeng.pinduoduo.mall.filter.MallFilterView.2
            @Override // java.lang.Runnable
            public void run() {
                if (MallFilterView.this.K == null) {
                    return;
                }
                int[] iArr = new int[2];
                MallFilterView.this.t.getLocationOnScreen(iArr);
                MallFilterView.this.K.setTranslationY(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1) + MallFilterView.this.N + ScreenUtil.dip2px(49.0f));
                com.xunmeng.pinduoduo.aop_defensor.l.T(MallFilterView.this.K, 0);
            }
        };
        this.P = s.bK();
        Q(context, LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c02fa, (ViewGroup) this, true));
    }

    public void c() {
        W();
        setVisibility(8);
        ImpressionTracker impressionTracker = this.H;
        if (impressionTracker != null) {
            impressionTracker.stopTracking();
        }
    }

    public void d(boolean z) {
        int i;
        ScrollingWrapperVerticalView scrollingWrapperVerticalView = (ScrollingWrapperVerticalView) findViewById(R.id.pdd_res_0x7f090ce2);
        if (scrollingWrapperVerticalView != null) {
            scrollingWrapperVerticalView.setOnClickListener(e.f17634a);
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            scrollingWrapperVerticalView.setVisibility(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(View view) {
        this.A = (f) view.getTag();
        if (this.C != null) {
            if (view.getId() == R.id.pdd_res_0x7f09187d && (this.s instanceof Activity)) {
                this.A = new Object();
                c();
            }
            this.C.onClick(view);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener;
        if (view.getId() == R.id.pdd_res_0x7f09187d && (onClickListener = this.B) != null) {
            onClickListener.onClick(view);
        } else if (view.getId() == R.id.pdd_res_0x7f091aea) {
            V(view);
        } else {
            c();
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        boolean z;
        super.onVisibilityChanged(view, i);
        if (view instanceof MallFilterView) {
            h hVar = this.I;
            boolean z2 = true;
            if (hVar != null) {
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                hVar.n(z);
            }
            a aVar = this.M;
            if (aVar != null) {
                if (i != 0) {
                    z2 = false;
                }
                aVar.a(z2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(View view) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(View view) {
        c();
    }

    public void setChangeListener(a aVar) {
        this.M = aVar;
    }

    public PDDFragment getFragment() {
        return this.J;
    }
}
