package com.xunmeng.pinduoduo.search.left_brand_bar;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewStub;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.search.entity.n;
import com.xunmeng.pinduoduo.search.filter.g;
import com.xunmeng.pinduoduo.search.sort.v;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    private static int m;

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.search.left_brand_bar.a f20347a;
    public View b;
    private final a i;
    private ViewStub j;
    private RecyclerView k;
    private v l;
    private boolean n;
    private ImpressionTracker o;
    private com.xunmeng.pinduoduo.search.viewmodel.a p;
    private g q;
    private boolean r;
    private List<n> s;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void V(n nVar);
    }

    private void w() {
        this.s = null;
    }

    public void h() {
        this.r = true;
        w();
    }

    public static int e() {
        if (m == 0) {
            m = NewBaseApplication.getContext().getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f080126);
        }
        return m;
    }

    private void t() {
        View view;
        ImpressionTracker impressionTracker = this.o;
        if (impressionTracker != null) {
            impressionTracker.stopTracking();
        }
        if (this.j.getParent() != null || (view = this.b) == null) {
            return;
        }
        l.T(view, 8);
    }

    private void v() {
        if (this.j.getParent() != null) {
            View inflate = this.j.inflate();
            this.b = inflate;
            if (inflate != null) {
                RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.pdd_res_0x7f091328);
                this.k = recyclerView;
                if (recyclerView != null) {
                    com.xunmeng.pinduoduo.search.left_brand_bar.a aVar = new com.xunmeng.pinduoduo.search.left_brand_bar.a(this.j.getContext(), this.i);
                    this.f20347a = aVar;
                    this.k.setAdapter(aVar);
                    this.k.setLayoutManager(new SearchSafeLinearLayoutManager(this.j.getContext(), 1, false));
                    this.k.addItemDecoration(new b());
                    this.k.setNestedScrollingEnabled(false);
                    RecyclerView recyclerView2 = this.k;
                    com.xunmeng.pinduoduo.search.left_brand_bar.a aVar2 = this.f20347a;
                    this.o = new ImpressionTracker(new RecyclerViewTrackableManager(recyclerView2, aVar2, aVar2));
                    this.l.s(this);
                }
            }
        }
    }

    public void c(List<n> list) {
        com.xunmeng.pinduoduo.search.left_brand_bar.a aVar;
        this.s = list;
        this.p.aG(list);
        if (list != null && !list.isEmpty()) {
            u();
            if (this.b != null && (aVar = this.f20347a) != null) {
                this.n = true;
                if (this.r || !list.equals(aVar.g())) {
                    this.r = false;
                    this.f20347a.r();
                    this.f20347a.i(new ArrayList(list), true);
                    RecyclerView recyclerView = this.k;
                    if (recyclerView != null) {
                        recyclerView.scrollToPosition(0);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        t();
        com.xunmeng.pinduoduo.search.left_brand_bar.a aVar2 = this.f20347a;
        if (aVar2 != null) {
            aVar2.j();
        }
    }

    public void d(int i, int i2) {
        int i3;
        int i4;
        View view = this.b;
        if (view != null && view.getVisibility() == 0) {
            if (this.p.ai()) {
                i3 = 0;
            } else {
                i3 = com.xunmeng.pinduoduo.search.d.b.I;
            }
            int i5 = i3 + i;
            if (this.q.n()) {
                i4 = com.xunmeng.pinduoduo.search.d.b.I;
            } else {
                i4 = 0;
            }
            int i6 = i5 + i4;
            Logger.logI("Search.SLBH", "topPadding: " + i + ", topLocation: " + i6, "0");
            if (this.b.getPaddingTop() != i6) {
                this.b.setPadding(0, i6, 0, 0);
                com.xunmeng.pinduoduo.search.left_brand_bar.a aVar = this.f20347a;
                if (aVar != null) {
                    aVar.notifyDataSetChanged();
                }
                if (this.n && this.f20347a != null) {
                    ThreadPool.getInstance().uiTask(ThreadBiz.Search, "SearchLeftBrandHolder#setTopPadding", new Runnable() { // from class: com.xunmeng.pinduoduo.search.left_brand_bar.c.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (c.this.b != null && c.this.f20347a != null) {
                                c.this.b.setPadding(0, c.this.b.getPaddingTop(), 0, 0);
                                c.this.f20347a.notifyDataSetChanged();
                            }
                        }
                    });
                }
                this.n = false;
            }
        }
    }

    public boolean f() {
        View view;
        if (this.s == null || (view = this.b) == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public String g() {
        com.xunmeng.pinduoduo.search.left_brand_bar.a aVar = this.f20347a;
        if (aVar == null) {
            return null;
        }
        return aVar.q();
    }

    public c(ViewStub viewStub, v vVar, a aVar, com.xunmeng.pinduoduo.search.viewmodel.a aVar2, g gVar) {
        this.p = aVar2;
        this.j = viewStub;
        this.l = vVar;
        this.i = aVar;
        this.q = gVar;
    }

    private void u() {
        v();
        View view = this.b;
        if (view == null) {
            return;
        }
        l.T(view, 0);
        ImpressionTracker impressionTracker = this.o;
        if (impressionTracker != null) {
            impressionTracker.startTracking();
        }
    }
}
