package com.xunmeng.pinduoduo.search.filter.exposed_filter;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.xunmeng.pinduoduo.app_search_common.filter.outside.a;
import com.xunmeng.pinduoduo.search.s.ab;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchExposedFilterItemView extends FrameLayout {
    private static final int h = com.xunmeng.pinduoduo.app_search_common.b.a.M;
    private List<com.xunmeng.pinduoduo.app_search_common.filter.k> A;
    private com.xunmeng.pinduoduo.app_search_common.filter.g B;
    private View.OnClickListener C;
    private boolean D;
    private int E;
    private Context i;
    private com.xunmeng.pinduoduo.app_search_common.filter.c j;
    private com.xunmeng.pinduoduo.app_search_common.filter.entity.d k;
    private View.OnClickListener l;
    private com.xunmeng.pinduoduo.app_search_common.filter.outside.a m;
    private boolean n;
    private com.xunmeng.pinduoduo.app_search_common.filter.a.a o;
    private ViewGroup p;
    private RecyclerView q;
    private View r;
    private o s;
    private GridLayoutManager t;
    private e u;
    private boolean v;
    private View w;
    private View x;
    private ViewStub y;
    private View z;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a extends RecyclerView.ItemDecoration {
        @Override // android.support.v7.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, int i, RecyclerView recyclerView) {
            rect.set(com.xunmeng.pinduoduo.app_search_common.b.a.o, com.xunmeng.pinduoduo.app_search_common.b.a.o, 0, 0);
        }

        private a() {
        }
    }

    public SearchExposedFilterItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void F(Context context) {
        this.i = context;
        this.A = new LinkedList();
        this.n = com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.apollo.a.l().y("search.enable_exposed_filter_item_custom_column", "false"));
    }

    private boolean H() {
        List<com.xunmeng.pinduoduo.app_search_common.filter.outside.b> u;
        com.xunmeng.pinduoduo.app_search_common.filter.outside.b bVar;
        List<a.C0422a> d;
        com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar = this.m;
        if (aVar == null || !aVar.z() || (u = this.m.u()) == null || u.isEmpty() || (bVar = (com.xunmeng.pinduoduo.app_search_common.filter.outside.b) com.xunmeng.pinduoduo.aop_defensor.l.y(u, 0)) == null || (d = bVar.d()) == null || d.isEmpty()) {
            return false;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(d);
        while (V.hasNext()) {
            a.C0422a c0422a = (a.C0422a) V.next();
            if (c0422a == null || TextUtils.isEmpty(c0422a.getDisplayText())) {
                V.remove();
            }
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(d) <= 0) {
            return false;
        }
        return true;
    }

    private void I(com.xunmeng.pinduoduo.app_search_common.filter.c cVar) {
        ViewStub viewStub;
        if (this.m != null && this.z == null && this.j != null && (viewStub = this.y) != null) {
            View inflate = viewStub.inflate();
            this.z = inflate;
            this.u = new e(cVar, inflate);
        }
    }

    private boolean J(com.xunmeng.pinduoduo.app_search_common.filter.c cVar, com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar, boolean z) {
        LinkedList linkedList;
        boolean z2;
        GridLayoutManager gridLayoutManager = this.t;
        if (gridLayoutManager != null) {
            gridLayoutManager.setSpanCount(getColumn());
        }
        if (aVar != null) {
            linkedList = new LinkedList(aVar.p());
        } else {
            linkedList = null;
        }
        o oVar = this.s;
        if (oVar != null) {
            oVar.f(z);
            this.s.e(linkedList);
        }
        int i = 0;
        if (linkedList != null && !linkedList.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        RecyclerView recyclerView = this.q;
        if (z2) {
            i = 8;
        }
        ab.f(recyclerView, i);
        return z2;
    }

    private void L(boolean z) {
        int i;
        if (this.E == 0) {
            this.E = this.i.getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f080129);
        }
        View view = this.w;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int i2 = this.E;
            if (z) {
                i = com.xunmeng.pinduoduo.search.d.b.I;
            } else {
                i = 0;
            }
            layoutParams.height = i2 + i;
            this.w.setLayoutParams(layoutParams);
        }
    }

    private int getColumn() {
        com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar;
        if (this.n && (aVar = this.m) != null && aVar.f7799a > 0) {
            return this.m.f7799a;
        }
        return 2;
    }

    public void b(com.xunmeng.pinduoduo.app_search_common.filter.k kVar) {
        if (kVar == null) {
            return;
        }
        this.A.add(kVar);
    }

    public void c() {
        setVisibility(8);
        ab.f(this.x, 8);
        com.xunmeng.pinduoduo.app_search_common.filter.c cVar = this.j;
        if (cVar instanceof com.xunmeng.pinduoduo.search.filter.g) {
            ((com.xunmeng.pinduoduo.search.filter.g) cVar).aN(false);
        }
        e eVar = this.u;
        if (eVar != null) {
            eVar.b();
        }
        L(false);
    }

    public void d() {
        GridLayoutManager gridLayoutManager = this.t;
        if (gridLayoutManager != null) {
            gridLayoutManager.scrollToPositionWithOffset(0, 0);
        }
        setVisibility(0);
    }

    public boolean e() {
        View view = this.z;
        if (view != null && view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public void f(boolean z) {
        e eVar = this.u;
        if (eVar != null) {
            eVar.c(z);
        }
    }

    public int getEvaluatedHeight() {
        com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar;
        if (this.D) {
            return ab.b(this.p);
        }
        RecyclerView recyclerView = this.q;
        int i = 0;
        if (recyclerView != null && recyclerView.getVisibility() == 0 && (aVar = this.m) != null && !aVar.p().isEmpty()) {
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.m.p());
            if (u > 8) {
                int column = 8 / getColumn();
                if (8 % getColumn() != 0) {
                    i = 1;
                }
                return (column + i) * h;
            }
            int column2 = u / getColumn();
            if (u % getColumn() != 0) {
                i = 1;
            }
            return (column2 + i) * h;
        }
        View view = this.z;
        if (view == null || view.getVisibility() != 0) {
            return 0;
        }
        return ab.b(this.z);
    }

    public void setConfirmListener(final View.OnClickListener onClickListener) {
        this.C = onClickListener;
        View.OnClickListener onClickListener2 = new View.OnClickListener(this, onClickListener) { // from class: com.xunmeng.pinduoduo.search.filter.exposed_filter.a

            /* renamed from: a  reason: collision with root package name */
            private final SearchExposedFilterItemView f20149a;
            private final View.OnClickListener b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f20149a.g(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20149a = this;
                this.b = onClickListener;
            }
        };
        this.l = onClickListener2;
        setOnClickListener(onClickListener2);
        o oVar = this.s;
        if (oVar != null) {
            oVar.g(this.l);
        }
    }

    public void setOnDeleteFilterListener(com.xunmeng.pinduoduo.app_search_common.filter.h hVar) {
        com.xunmeng.pinduoduo.app_search_common.filter.a.a aVar = this.o;
        if (aVar != null) {
            aVar.f = hVar;
        }
    }

    public SearchExposedFilterItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.v = true;
        this.i = context;
        F(context);
    }

    private void G() {
        this.q = (RecyclerView) findViewById(R.id.pdd_res_0x7f091328);
        this.r = findViewById(R.id.pdd_res_0x7f0919d6);
        this.p = (ViewGroup) findViewById(R.id.pdd_res_0x7f091621);
        this.o = new com.xunmeng.pinduoduo.app_search_common.filter.a.a(this, LayoutInflater.from(this.i));
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.i, getColumn(), 1, false);
        this.t = gridLayoutManager;
        RecyclerView recyclerView = this.q;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(gridLayoutManager);
            this.q.addItemDecoration(new a());
            o oVar = new o(false, this.i, this.l);
            this.s = oVar;
            this.q.setAdapter(oVar);
        }
        this.y = (ViewStub) findViewById(R.id.pdd_res_0x7f0910c2);
    }

    private void K(com.xunmeng.pinduoduo.app_search_common.filter.c cVar, int i, com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar) {
        I(cVar);
        boolean z = false;
        ab.f(this.z, 0);
        e eVar = this.u;
        if (eVar != null) {
            eVar.e(this.x);
            this.u.g(this.B);
            this.u.f(this.C);
            if (cVar instanceof com.xunmeng.pinduoduo.search.filter.g) {
                com.xunmeng.pinduoduo.search.filter.g gVar = (com.xunmeng.pinduoduo.search.filter.g) cVar;
                boolean aM = gVar.aM();
                gVar.aN(false);
                z = aM;
            }
            this.u.a(i, aVar, z);
        }
    }

    public void a(com.xunmeng.pinduoduo.app_search_common.filter.c cVar, int i, boolean z) {
        int i2;
        if (i < com.xunmeng.pinduoduo.aop_defensor.l.u(cVar.k()) && i >= 0) {
            this.j = cVar;
            this.m = (com.xunmeng.pinduoduo.app_search_common.filter.outside.a) com.xunmeng.pinduoduo.aop_defensor.l.y(cVar.k(), i);
            if (z) {
                boolean H = H();
                this.v = !H;
                L(H);
                int i3 = 0;
                if (H) {
                    this.D = false;
                    ab.f(this.q, 8);
                    K(cVar, i, this.m);
                } else {
                    ab.f(this.z, 8);
                    this.D = J(cVar, this.m, false);
                }
                View view = this.r;
                if (this.D) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                ab.f(view, i2);
                com.xunmeng.pinduoduo.app_search_common.filter.a.a aVar = this.o;
                if (aVar != null) {
                    TagCloudLayout tagCloudLayout = aVar.b;
                    if (!this.D) {
                        i3 = 8;
                    }
                    ab.f(tagCloudLayout, i3);
                    if (this.D) {
                        this.o.bindData(cVar);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View.OnClickListener onClickListener, View view) {
        Object tag = view.getTag();
        if (tag instanceof a.C0422a) {
            a.C0422a c0422a = (a.C0422a) tag;
            this.k = c0422a;
            if (this.j != null) {
                if (c0422a.isTemporarySelected()) {
                    this.j.o().m(c0422a);
                    this.j.t().add(c0422a);
                } else {
                    this.j.o().n(c0422a);
                    this.j.t().remove(c0422a);
                }
                this.j.x(c0422a, true);
            }
        }
        onClickListener.onClick(view);
        if (this.i instanceof Activity) {
            setVisibility(8);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        G();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        int i2;
        super.onVisibilityChanged(view, i);
        if (view instanceof SearchExposedFilterItemView) {
            if (i != 8 && i != 4) {
                this.k = null;
            } else {
                com.xunmeng.pinduoduo.app_search_common.filter.c cVar = this.j;
                if (cVar != null) {
                    cVar.y(false);
                }
            }
            view.setTag(this.k);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.A);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.app_search_common.filter.k kVar = (com.xunmeng.pinduoduo.app_search_common.filter.k) V.next();
                if (kVar != null) {
                    if (this.v) {
                        i2 = 2;
                    } else {
                        i2 = 3;
                    }
                    kVar.b(view, i2, i);
                }
            }
        }
    }

    public void setAnchorSortView(View view) {
        this.w = view;
    }

    public void setMaskView(View view) {
        this.x = view;
    }

    public void setOnCollapseExposedFilterListener(com.xunmeng.pinduoduo.app_search_common.filter.g gVar) {
        this.B = gVar;
    }
}
