package com.xunmeng.pinduoduo.search.sort.dynamic_sort;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import com.google.gson.JsonElement;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_search_common.entity.sort.DynamicSortBarModel;
import com.xunmeng.pinduoduo.app_search_common.entity.sort.a;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.f;
import com.xunmeng.pinduoduo.app_search_common.sort.SearchSortType;
import com.xunmeng.pinduoduo.app_search_common.widgets.LimitedFrameLayout;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.search.s.o;
import com.xunmeng.pinduoduo.search.s.y;
import com.xunmeng.pinduoduo.search.sort.dynamic_sort.c;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.widget.BubbleShadowView;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f extends SimpleHolder<Object> implements e {
    public static final int b = com.xunmeng.pinduoduo.app_search_common.b.a.V;
    private com.xunmeng.pinduoduo.app_search_common.filter.c o;
    private com.xunmeng.pinduoduo.search.viewmodel.a p;
    private com.xunmeng.pinduoduo.app_search_common.sort.h q;
    private Context r;
    private LayoutInflater s;
    private DynamicSortBarModel t;
    private RecyclerView u;
    private final a v;
    private com.xunmeng.pinduoduo.app_search_common.d.c w;
    private int[] x;
    private int y;

    private void C(int i, com.xunmeng.pinduoduo.app_search_common.entity.sort.a aVar) {
        D(i, aVar, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(com.xunmeng.pinduoduo.app_search_common.entity.sort.a aVar, final View view, int i) {
        aVar.f7788a = false;
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).postDelayed("SearchDynamicSortBarViewHolder#showListWindow", new Runnable(view) { // from class: com.xunmeng.pinduoduo.search.sort.dynamic_sort.j

            /* renamed from: a  reason: collision with root package name */
            private final View f20449a;

            @Override // java.lang.Runnable
            public void run() {
                this.f20449a.setClickable(true);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20449a = view;
            }
        }, 100L);
        d(i);
    }

    private void A(int i, com.xunmeng.pinduoduo.app_search_common.entity.sort.a aVar) {
        int itemCount = this.v.getItemCount();
        for (int i2 = 0; i2 < itemCount; i2++) {
            if (i2 != i) {
                com.xunmeng.pinduoduo.app_search_common.entity.sort.a f = this.v.f(i2);
                int o = f.o();
                if (l.R("sort", f.f)) {
                    if (o != 1) {
                        if (o != 2 && o != 3) {
                            if (o != 6) {
                            }
                        } else if (f.q()) {
                            Iterator V = l.V(f.p());
                            while (V.hasNext()) {
                                a.C0421a c0421a = (a.C0421a) V.next();
                                c0421a.setTemporarySelected(false);
                                c0421a.commitSelected(true);
                            }
                            d(i2);
                        }
                    }
                    if (f.isTemporarySelected()) {
                        f.setTemporarySelected(false);
                        f.commitSelected(true);
                        d(i2);
                    }
                }
            }
        }
    }

    private void B(int i) {
        int itemCount = this.v.getItemCount();
        for (int i2 = 0; i2 < itemCount; i2++) {
            if (i2 != i) {
                com.xunmeng.pinduoduo.app_search_common.entity.sort.a f = this.v.f(i2);
                if (l.R("filter", f.f) && l.R(SearchSortType.BRAND_.sort(), f.getSearchFilterParam())) {
                    D(i2, f, true);
                }
            }
        }
    }

    private void D(int i, com.xunmeng.pinduoduo.app_search_common.entity.sort.a aVar, boolean z) {
        boolean z2;
        String str = aVar.f;
        if (l.R("sort", str)) {
            if (aVar.isTemporarySelected()) {
                return;
            }
            y.a(this.r, aVar);
            aVar.setTemporarySelected(true);
            aVar.commitSelected(true);
            d(i);
            A(i, aVar);
            F(aVar);
            com.xunmeng.pinduoduo.app_search_common.filter.c cVar = this.o;
            if ((cVar instanceof com.xunmeng.pinduoduo.search.filter.g) && ((com.xunmeng.pinduoduo.search.filter.g) cVar).O()) {
                B(i);
            }
        } else if (l.R("filter", str)) {
            Context context = this.r;
            boolean z3 = false;
            if (!z && aVar.isTemporarySelected()) {
                z2 = false;
            } else {
                z2 = true;
            }
            y.b(context, aVar, z2);
            aVar.setTemporarySelected((z || !aVar.isTemporarySelected()) ? true : true);
            RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.u.findViewHolderForAdapterPosition(i);
            if (findViewHolderForAdapterPosition instanceof com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.a) {
                ((com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.a) findViewHolderForAdapterPosition).bindData(aVar);
            } else {
                d(i);
            }
            aVar.commitSelected(true);
            this.t.m(aVar);
            this.o.B(true);
            com.xunmeng.pinduoduo.app_search_common.d.c cVar2 = this.w;
            if (cVar2 instanceof com.xunmeng.pinduoduo.search.k.j) {
                ((com.xunmeng.pinduoduo.search.k.j) cVar2).e(8, null);
            } else {
                cVar2.b(null);
            }
        }
    }

    private void E(final int i, final com.xunmeng.pinduoduo.app_search_common.entity.sort.a aVar) {
        int i2;
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.u.findViewHolderForAdapterPosition(i);
        if (findViewHolderForAdapterPosition != null && !aVar.p().isEmpty()) {
            aVar.f7788a = true;
            final View view = findViewHolderForAdapterPosition.itemView;
            if (o.d()) {
                view.getLocationInWindow(this.x);
            } else {
                view.getLocationOnScreen(this.x);
            }
            View findViewById = findViewHolderForAdapterPosition.itemView.findViewById(R.id.title);
            int b2 = l.b(this.x, 0);
            int i3 = b;
            int i4 = b2 + i3;
            int i5 = this.y;
            if (i4 > i5) {
                this.x[0] = i5 - i3;
                i2 = i3 - view.getMeasuredWidth();
            } else {
                i2 = 0;
            }
            float f = 1.0f;
            if (findViewById != null) {
                f = ((i2 + findViewById.getLeft()) + (findViewById.getMeasuredWidth() / 2.0f)) / (i3 * 1.0f);
            }
            int b3 = (com.xunmeng.pinduoduo.app_search_common.b.a.aa - l.b(this.x, 1)) - 1;
            final PopupWindow popupWindow = new PopupWindow(this.itemView.getContext());
            com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
            popupWindow.setWidth(-1);
            popupWindow.setHeight(-2);
            popupWindow.setWidth(i3);
            popupWindow.setClippingEnabled(false);
            View inflate = this.s.inflate(R.layout.pdd_res_0x7f0c04e9, (ViewGroup) null);
            inflate.setOnClickListener(new View.OnClickListener(popupWindow) { // from class: com.xunmeng.pinduoduo.search.sort.dynamic_sort.g

                /* renamed from: a  reason: collision with root package name */
                private final PopupWindow f20447a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f20447a.dismiss();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20447a = popupWindow;
                }
            });
            if (inflate.findViewById(R.id.pdd_res_0x7f091698) != null) {
                ((BubbleShadowView) inflate.findViewById(R.id.pdd_res_0x7f091698)).setTriangleShowRatio(f);
            }
            c cVar = new c(aVar.p());
            popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener(this, aVar, view, i) { // from class: com.xunmeng.pinduoduo.search.sort.dynamic_sort.h

                /* renamed from: a  reason: collision with root package name */
                private final f f20448a;
                private final com.xunmeng.pinduoduo.app_search_common.entity.sort.a b;
                private final View c;
                private final int d;

                @Override // android.widget.PopupWindow.OnDismissListener
                public void onDismiss() {
                    this.f20448a.l(this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20448a = this;
                    this.b = aVar;
                    this.c = view;
                    this.d = i;
                }
            });
            cVar.a(new c.a(this, aVar, i, popupWindow) { // from class: com.xunmeng.pinduoduo.search.sort.dynamic_sort.i
                private final f b;
                private final com.xunmeng.pinduoduo.app_search_common.entity.sort.a c;
                private final int d;
                private final PopupWindow e;

                @Override // com.xunmeng.pinduoduo.search.sort.dynamic_sort.c.a
                public void a(int i6, a.C0421a c0421a) {
                    this.b.k(this.c, this.d, this.e, i6, c0421a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = aVar;
                    this.d = i;
                    this.e = popupWindow;
                }
            });
            ((ListView) inflate.findViewById(R.id.pdd_res_0x7f091116)).setAdapter((ListAdapter) cVar);
            if (inflate instanceof LimitedFrameLayout) {
                ((LimitedFrameLayout) inflate).setMaxHeight(b3);
            }
            popupWindow.setContentView(inflate);
            popupWindow.setBackgroundDrawable(new ColorDrawable());
            popupWindow.setOutsideTouchable(true);
            popupWindow.setFocusable(true);
            try {
                popupWindow.showAtLocation(view, 8388659, l.b(this.x, 0), l.b(this.x, 1));
            } catch (Exception e) {
                Logger.e("SearchDynamicSortBarViewHolder", e);
                com.xunmeng.pinduoduo.app_search_common.g.c.a(5773, "SearchDynamicSortBarViewHolder#showListWindow" + e.toString());
            }
            view.setClickable(false);
            d(i);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074LS", "0");
    }

    private void z(int i, com.xunmeng.pinduoduo.app_search_common.entity.sort.a aVar) {
        boolean z;
        a.C0421a c0421a;
        String str = aVar.f;
        List<a.C0421a> p = aVar.p();
        if (l.u(p) != 2) {
            return;
        }
        a.C0421a c0421a2 = (a.C0421a) l.y(p, 0);
        a.C0421a c0421a3 = (a.C0421a) l.y(p, 1);
        if (!c0421a2.isTemporarySelected() && !c0421a3.isTemporarySelected()) {
            z = false;
        } else {
            z = true;
        }
        if (c0421a2.isTemporarySelected() && z) {
            c0421a2.setTemporarySelected(false);
            c0421a3.setTemporarySelected(true);
            c0421a = c0421a3;
        } else {
            c0421a2.setTemporarySelected(true);
            c0421a3.setTemporarySelected(false);
            c0421a = c0421a2;
        }
        c0421a2.commitSelected(true);
        c0421a3.commitSelected(true);
        d(i);
        if (l.R("sort", str)) {
            y.a(this.r, c0421a);
            A(i, aVar);
            F(c0421a);
            com.xunmeng.pinduoduo.app_search_common.filter.c cVar = this.o;
            if ((cVar instanceof com.xunmeng.pinduoduo.search.filter.g) && ((com.xunmeng.pinduoduo.search.filter.g) cVar).O()) {
                B(i);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.search.sort.dynamic_sort.e
    public void a(int i, int i2, com.xunmeng.pinduoduo.app_search_common.entity.sort.a aVar) {
        this.w.c();
        com.xunmeng.pinduoduo.app_search_common.sort.h hVar = this.q;
        if (hVar != null && i2 != 4 && hVar.f()) {
            this.q.e();
            if (i2 == 1) {
                return;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 6) {
                            return;
                        }
                    } else {
                        j(aVar, null, 0);
                        return;
                    }
                } else {
                    z(i, aVar);
                    return;
                }
            }
            C(i, aVar);
            return;
        }
        com.xunmeng.pinduoduo.search.viewmodel.a aVar2 = this.p;
        if (aVar2 != null && !aVar2.ak()) {
            return;
        }
        y.c(this.r, aVar);
        E(i, aVar);
    }

    public void c() {
        int itemCount = this.v.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            if (l.R("filter_old", this.v.f(i).f)) {
                RecyclerView.ViewHolder findViewHolderForAdapterPosition = this.u.findViewHolderForAdapterPosition(i);
                if (findViewHolderForAdapterPosition instanceof com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.a) {
                    ((com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.a) findViewHolderForAdapterPosition).bindData(this.v.f(i));
                    return;
                } else {
                    d(i);
                    return;
                }
            }
        }
    }

    public void d(int i) {
        if (i >= 0 && i < this.v.getItemCount()) {
            f();
        }
    }

    public void f() {
        this.v.h(this.t.l());
    }

    public boolean g() {
        if (this.itemView.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public void j(com.xunmeng.pinduoduo.app_search_common.entity.sort.a aVar, View view, int i) {
        f.a aVar2;
        Map<String, JsonElement> b2;
        List<com.xunmeng.pinduoduo.app_search_common.entity.sort.a> g;
        int u;
        com.xunmeng.pinduoduo.app_search_common.sort.h hVar = this.q;
        if (hVar != null) {
            if (hVar.a()) {
                this.q.c();
                return;
            }
            if (aVar == null && (u = l.u((g = this.v.g()))) > 0) {
                for (int i2 = u - 1; i2 > 0; i2--) {
                    com.xunmeng.pinduoduo.app_search_common.entity.sort.a aVar3 = (com.xunmeng.pinduoduo.app_search_common.entity.sort.a) l.y(g, i2);
                    if (aVar3 != null && l.R("filter_old", aVar3.f)) {
                        aVar = aVar3;
                    }
                }
            }
            if (aVar != null) {
                com.xunmeng.pinduoduo.app_search_common.filter.entity.f d = aVar.d();
                if (d != null && (aVar2 = d.f7797a) != null && (b2 = aVar2.b()) != null) {
                    l.I(b2, "filter_style", new com.google.gson.l((Number) Integer.valueOf(i)));
                }
                y.b(this.r, aVar, this.o.A());
            }
            this.q.d(view);
        }
    }

    public f(View view, com.xunmeng.pinduoduo.app_search_common.d.c cVar, com.xunmeng.pinduoduo.app_search_common.viewmodel.a aVar, com.xunmeng.pinduoduo.app_search_common.filter.c cVar2, int i) {
        super(view);
        com.xunmeng.pinduoduo.search.viewmodel.a aVar2;
        this.x = new int[2];
        this.r = view.getContext();
        this.u = (RecyclerView) view;
        if (aVar instanceof com.xunmeng.pinduoduo.search.viewmodel.a) {
            aVar2 = (com.xunmeng.pinduoduo.search.viewmodel.a) aVar;
        } else {
            aVar2 = null;
        }
        this.p = aVar2;
        this.o = cVar2;
        this.t = cVar2.z();
        this.w = cVar;
        this.y = ScreenUtil.getDisplayWidth(this.r);
        this.s = LayoutInflater.from(this.r);
        final Context context = this.r;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context) { // from class: com.xunmeng.pinduoduo.search.sort.dynamic_sort.e_0$1
            @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
            public boolean canScrollHorizontally() {
                return false;
            }
        };
        linearLayoutManager.setOrientation(0);
        this.u.setLayoutManager(linearLayoutManager);
        this.u.setClipChildren(false);
        this.u.addItemDecoration(new b());
        a aVar3 = new a(this.o, this, this.r, i, this.u);
        this.v = aVar3;
        this.u.setAdapter(aVar3);
        c();
    }

    private void F(com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar) {
        if (TextUtils.isEmpty(dVar.getSearchFilterParam())) {
            return;
        }
        this.w.a(dVar.getSearchFilterParam(), null);
    }

    public void h(boolean z) {
        int i;
        if (g() == z) {
            return;
        }
        View view = this.itemView;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        l.T(view, i);
    }

    public int i() {
        if (g()) {
            return com.xunmeng.pinduoduo.app_search_common.b.a.I;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(com.xunmeng.pinduoduo.app_search_common.entity.sort.a aVar, int i, PopupWindow popupWindow, int i2, a.C0421a c0421a) {
        boolean z = false;
        if (!c0421a.isTemporarySelected()) {
            y.a(this.r, c0421a);
            c0421a.setTemporarySelected(true);
            c0421a.commitSelected(true);
            Iterator V = l.V(aVar.p());
            while (V.hasNext()) {
                a.C0421a c0421a2 = (a.C0421a) V.next();
                if (c0421a != c0421a2) {
                    c0421a2.setTemporarySelected(false);
                    c0421a2.commitSelected(true);
                }
            }
            A(i, aVar);
            z = true;
        }
        popupWindow.dismiss();
        if (z) {
            F(c0421a);
        }
    }

    public void e(com.xunmeng.pinduoduo.app_search_common.sort.h hVar) {
        this.q = hVar;
    }
}
