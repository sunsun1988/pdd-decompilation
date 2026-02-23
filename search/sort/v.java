package com.xunmeng.pinduoduo.search.sort;

import android.animation.Animator;
import android.content.Context;
import android.os.Build;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.view.View;
import com.aimi.android.common.stat.EventStat;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.search.SearchStaggeredGridLayoutManager;
import com.xunmeng.pinduoduo.search.c;
import com.xunmeng.pinduoduo.search.decoration.SearchDecoratedBoard;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class v extends RecyclerView.OnScrollListener implements View.OnLayoutChangeListener, c.b, o, com.xunmeng.pinduoduo.widget.nested.a.c {
    private static final int u = ScreenUtil.dip2px(60.0f);
    private int A;
    private int B;
    private int C;
    private final com.xunmeng.pinduoduo.search.filter.g D;
    private final com.xunmeng.pinduoduo.search.viewmodel.a E;
    private com.xunmeng.pinduoduo.search.left_brand_bar.c J;
    private final SearchDecoratedBoard v;
    private final RecyclerView w;
    private RecyclerView.LayoutManager x;
    private a y;
    private View z;
    private int[] F = {0, 0};
    private int[] G = null;
    private int H = 0;
    private volatile boolean I = false;
    private int K = 0;
    private r L = new r(this) { // from class: com.xunmeng.pinduoduo.search.sort.w
        private final v b;

        @Override // com.xunmeng.pinduoduo.search.sort.r
        public void a(int i, int i2) {
            this.b.t(i, i2);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.b = this;
        }
    };
    private int M = 0;

    @Override // com.xunmeng.pinduoduo.search.sort.o
    public boolean c() {
        return i(0);
    }

    public void j() {
        b(false);
    }

    public void l() {
        n(0);
    }

    public void n(int i) {
        m(i, 0);
    }

    public void r() {
        this.G = null;
    }

    private void N(int i) {
        boolean z = true;
        if (this.E.B()) {
            int[] iArr = this.G;
            if (iArr == null || com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0) + com.xunmeng.pinduoduo.aop_defensor.l.b(this.G, 1) == 0) {
                P();
            }
            this.v.a(this.G, i);
        }
        if (i > this.B) {
            z = false;
        }
        this.I = z;
    }

    private void O(int i) {
        boolean z;
        if (this.w.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (com.xunmeng.pinduoduo.search.s.u.y()) {
                if (!this.I) {
                    m(this.v.getScrollY(), i);
                }
                if (this.I) {
                    p(i);
                    m(this.v.getScrollY(), i);
                    return;
                }
                return;
            }
            if (this.I) {
                p(i);
            }
            m(this.v.getScrollY(), i);
            return;
        }
        this.v.scrollTo(0, 0);
        l();
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.y.itemView, 8);
    }

    private void P() {
        View childAt;
        RecyclerView.LayoutManager layoutManager = this.x;
        if (layoutManager == null || (childAt = layoutManager.getChildAt(0)) == null) {
            return;
        }
        RecyclerView.ViewHolder findContainingViewHolder = this.w.findContainingViewHolder(childAt);
        if (findContainingViewHolder instanceof com.xunmeng.pinduoduo.search.k.d) {
            this.G = ((com.xunmeng.pinduoduo.search.k.d) findContainingViewHolder).k(this.B);
        }
    }

    private void Q() {
        if (this.w.getScrollState() != 0) {
            this.w.stopScroll();
        }
    }

    @Override // com.xunmeng.pinduoduo.search.c.b
    public void a(int[] iArr) {
        this.G = iArr;
        N(this.H);
    }

    @Override // com.xunmeng.pinduoduo.search.sort.o
    public void b(boolean z) {
        if (this.E.ay()) {
            N(this.H);
            if (this.I) {
                this.v.scrollTo(0, 0);
                l();
                i(this.C);
            }
        } else if (z && this.E.ay()) {
            c();
        } else {
            d();
        }
    }

    @Override // com.xunmeng.pinduoduo.search.sort.o
    public boolean f(View view) {
        int[] iArr = this.F;
        iArr[1] = 0;
        iArr[0] = 0;
        view.getLocationOnScreen(iArr);
        if (com.xunmeng.pinduoduo.aop_defensor.l.b(this.F, 1) != (this.A + this.B) - this.v.getScrollY()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.search.sort.o
    public boolean g() {
        RecyclerView.Adapter adapter = this.w.getAdapter();
        if (adapter instanceof com.xunmeng.pinduoduo.search.c) {
            return ((com.xunmeng.pinduoduo.search.c) adapter).D();
        }
        if (adapter instanceof com.xunmeng.pinduoduo.search.search_mall.e) {
            return ((com.xunmeng.pinduoduo.search.search_mall.e) adapter).n();
        }
        return false;
    }

    public void h(a aVar) {
        this.y = aVar;
        aVar.M(this.L);
        this.z = aVar.itemView.findViewById(R.id.pdd_res_0x7f091572);
    }

    public boolean i(int i) {
        int Z;
        RecyclerView.Adapter adapter = this.w.getAdapter();
        if (!(adapter instanceof com.xunmeng.pinduoduo.search.k.a) || (Z = ((com.xunmeng.pinduoduo.search.k.a) adapter).Z()) < 0) {
            return false;
        }
        Q();
        RecyclerView.LayoutManager layoutManager = this.x;
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            ((StaggeredGridLayoutManager) layoutManager).C(Z, i);
            return true;
        } else if (layoutManager != null) {
            layoutManager.scrollToPosition(Z);
            return true;
        } else {
            return true;
        }
    }

    public void k() {
        N(this.H);
    }

    public void m(int i, int i2) {
        RecyclerView.Adapter adapter = this.w.getAdapter();
        if (adapter instanceof com.xunmeng.pinduoduo.search.k.a) {
            this.y.v(((com.xunmeng.pinduoduo.search.k.a) adapter).F(), i, this.B, this.A, this.J, i2);
        }
    }

    public Animator o(int i, View view) {
        RecyclerView.Adapter adapter = this.w.getAdapter();
        if (adapter instanceof com.xunmeng.pinduoduo.search.k.a) {
            return this.y.y(((com.xunmeng.pinduoduo.search.k.a) adapter).F(), i, this.B, this.A, view, this.J);
        }
        return null;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        n(this.v.getScrollY());
    }

    @Override // com.xunmeng.pinduoduo.widget.nested.a.c
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        boolean z;
        this.M = i2;
        com.xunmeng.pinduoduo.search.viewmodel.a aVar = this.E;
        if (i2 >= 0) {
            z = true;
        } else {
            z = false;
        }
        aVar.al(z);
        if (i2 != i4) {
            if (i4 <= 0 && i2 < i4) {
                this.v.scrollTo(0, 0);
            }
            n(this.v.getScrollY());
        }
    }

    public void p(int i) {
        int i2;
        int scrollY = this.v.getScrollY();
        if (com.xunmeng.pinduoduo.search.s.u.y()) {
            i2 = this.B + this.y.x();
        } else {
            i2 = this.B;
        }
        if (i > 0 && scrollY <= i2) {
            this.v.scrollBy(0, Math.min(i, i2 - scrollY));
        } else if (i < 0 && scrollY > 0) {
            this.v.scrollBy(0, Math.max(-scrollY, i));
        } else if (scrollY < 0) {
            this.v.scrollTo(0, 0);
        } else if (scrollY > i2) {
            this.v.scrollTo(0, i2);
        }
    }

    public void q() {
        this.w.scrollToPosition(15);
        this.w.smoothScrollToPosition(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(int i, int i2) {
        this.H = i2;
        N(i2);
    }

    public v(RecyclerView recyclerView, SearchDecoratedBoard searchDecoratedBoard, com.xunmeng.pinduoduo.search.viewmodel.a aVar, com.xunmeng.pinduoduo.search.filter.g gVar, int i, int i2) {
        Context context = recyclerView.getContext();
        this.w = recyclerView;
        this.x = recyclerView.getLayoutManager();
        this.v = searchDecoratedBoard;
        this.E = aVar;
        this.D = gVar;
        this.A = i;
        this.B = context.getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f080127);
        this.C = i2;
    }

    @Override // com.xunmeng.pinduoduo.search.sort.o
    public void d() {
        Q();
        this.v.scrollTo(0, 0);
        RecyclerView.LayoutManager layoutManager = this.x;
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            ((StaggeredGridLayoutManager) layoutManager).C(0, 0);
        } else if (layoutManager != null) {
            layoutManager.scrollToPosition(0);
        }
        l();
    }

    @Override // com.xunmeng.pinduoduo.search.sort.o
    public void e(int i) {
        Q();
        this.w.scrollToPosition(i);
        this.v.scrollTo(0, 0);
        l();
    }

    @Override // android.support.v7.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int i) {
        int i2;
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0 && (((i2 = this.K) == 1 || i2 == 2) && (-this.M) > u)) {
            PLog.logI("Search.SST", "onScrollStateChanged topDownSlideY:" + this.M, "0");
            EventTrackSafetyUtils.with(recyclerView.getContext()).pageElSn(8705594).op(EventStat.Op.DOWN_SLIDE).track();
        }
        this.K = i;
    }

    @Override // android.support.v7.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        super.onScrolled(recyclerView, i, i2);
        if (com.xunmeng.pinduoduo.aop_defensor.l.S("realme", Build.MANUFACTURER) && Math.abs(i2) <= 1) {
            return;
        }
        O(i2);
        if (i2 != 0 && this.D.ai()) {
            this.D.B(false);
        }
        RecyclerView.Adapter adapter = this.w.getAdapter();
        if (adapter instanceof com.xunmeng.pinduoduo.search.c) {
            RecyclerView.LayoutManager layoutManager = this.x;
            if (layoutManager instanceof SearchStaggeredGridLayoutManager) {
                int findFirstVisibleItemPosition = ((SearchStaggeredGridLayoutManager) layoutManager).findFirstVisibleItemPosition();
                for (int findLastVisibleItemPosition = ((SearchStaggeredGridLayoutManager) this.x).findLastVisibleItemPosition(); findLastVisibleItemPosition >= findFirstVisibleItemPosition; findLastVisibleItemPosition--) {
                    com.xunmeng.pinduoduo.search.c cVar = (com.xunmeng.pinduoduo.search.c) adapter;
                    int dataPosition = cVar.getDataPosition(findLastVisibleItemPosition);
                    if (dataPosition >= 0) {
                        if (dataPosition < this.E.e()) {
                            cVar.J(dataPosition);
                            com.xunmeng.pinduoduo.search.entity.b.a aVar = (com.xunmeng.pinduoduo.search.entity.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.E.d(), dataPosition);
                            if (aVar != null && aVar.e() != null) {
                                cVar.I(dataPosition, aVar);
                                return;
                            }
                        }
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public void s(com.xunmeng.pinduoduo.search.left_brand_bar.c cVar) {
        this.J = cVar;
    }
}
