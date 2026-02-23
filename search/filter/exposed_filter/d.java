package com.xunmeng.pinduoduo.search.filter.exposed_filter;

import android.support.v7.widget.RecyclerView;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.c;
import com.xunmeng.pinduoduo.app_search_common.filter.outside.a;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.search.s.ab;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    public final com.xunmeng.pinduoduo.app_search_common.filter.c f20152a;
    public e b;
    public View.OnClickListener c;
    public String d;
    private boolean m;
    private final ViewGroup n;
    private final RecyclerView o;
    private final View p;
    private final View q;
    private List<com.xunmeng.pinduoduo.app_search_common.filter.outside.b> r;
    private List<a.C0422a> s;
    private TextPaint t;
    public int e = -1;
    private final com.xunmeng.pinduoduo.app_search_common.filter.f u = new com.xunmeng.pinduoduo.app_search_common.filter.f() { // from class: com.xunmeng.pinduoduo.search.filter.exposed_filter.d.1
        @Override // com.xunmeng.pinduoduo.app_search_common.filter.f
        public void a(int i, int i2, View view) {
            Object tag = view.getTag();
            boolean z = false;
            if (tag instanceof a.C0422a) {
                a.C0422a c0422a = (a.C0422a) tag;
                c0422a.k = true;
                d.this.j(i, c0422a);
                String str = null;
                if (c0422a.isTemporarySelected()) {
                    d.this.e = i2;
                    str = ImString.getStringForAop(view.getContext(), R.string.app_search_selected_sku_tips, d.this.d, c0422a.getDisplayText());
                    d.this.f20152a.o().m(c0422a);
                    d.this.f20152a.t().add(c0422a);
                } else {
                    d.this.e = -1;
                    d.this.f20152a.o().n(c0422a);
                    d.this.f20152a.t().remove(c0422a);
                }
                if (d.this.f20152a instanceof com.xunmeng.pinduoduo.search.filter.g) {
                    ((com.xunmeng.pinduoduo.search.filter.g) d.this.f20152a).aP(str);
                }
                d.this.f20152a.x(c0422a, true);
            }
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(d.this.f20152a.o().s());
            while (true) {
                if (!V.hasNext()) {
                    break;
                }
                com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar = (com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V.next();
                if ((dVar instanceof a.C0422a) && ((a.C0422a) dVar).k && dVar.isTemporarySelected()) {
                    z = true;
                    break;
                }
            }
            if (d.this.b != null) {
                d.this.b.d(z);
            }
            if (d.this.c != null) {
                d.this.c.onClick(view);
            }
        }
    };

    private void v(boolean z) {
        int i;
        View view = this.q;
        int i2 = 8;
        int i3 = 0;
        if (z && !this.m) {
            i = 0;
        } else {
            i = 8;
        }
        ab.f(view, i);
        View view2 = this.p;
        if (z && !this.m) {
            i2 = 0;
        }
        ab.f(view2, i2);
        ViewGroup viewGroup = this.n;
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (!this.m && z) {
                    i3 = com.xunmeng.pinduoduo.search.d.b.S;
                }
                marginLayoutParams.rightMargin = i3;
            }
        }
    }

    public void f(View view) {
        List<a.C0422a> d;
        List<com.xunmeng.pinduoduo.app_search_common.filter.outside.b> list = this.r;
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.r);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.app_search_common.filter.outside.b bVar = (com.xunmeng.pinduoduo.app_search_common.filter.outside.b) V.next();
                if (bVar != null && (d = bVar.d()) != null && !d.isEmpty()) {
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(d);
                    while (V2.hasNext()) {
                        a.C0422a c0422a = (a.C0422a) V2.next();
                        if (c0422a.isTemporarySelected() || c0422a.isSelected()) {
                            c0422a.setTemporarySelected(false);
                            this.e = -1;
                            this.f20152a.o().n(c0422a);
                            this.f20152a.t().remove(c0422a);
                        }
                    }
                }
            }
            if (this.c != null) {
                a.C0422a c0422a2 = new a.C0422a();
                c0422a2.k = true;
                view.setTag(c0422a2);
                this.c.onClick(view);
            }
        }
    }

    public void g(boolean z) {
        int i;
        if (this.m != z && (i = this.e) != -1) {
            this.o.scrollToPosition(i);
        }
        this.m = z;
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<com.xunmeng.pinduoduo.app_search_common.filter.outside.b> list = this.r;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        if (this.m) {
            return com.xunmeng.pinduoduo.aop_defensor.l.u(this.r);
        }
        List<a.C0422a> list2 = this.s;
        if (list2 == null) {
            return 0;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(list2);
    }

    public int h() {
        int i;
        String displayText;
        int i2 = 0;
        if (this.r != null) {
            if (this.t == null) {
                this.t = new TextPaint();
            }
            this.t.setTextSize(com.xunmeng.pinduoduo.search.d.b.q);
            int displayWidth = ScreenUtil.getDisplayWidth() - com.xunmeng.pinduoduo.search.d.b.al;
            int i3 = com.xunmeng.pinduoduo.search.d.b.s;
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.r);
            int i4 = 0;
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.app_search_common.filter.outside.b bVar = (com.xunmeng.pinduoduo.app_search_common.filter.outside.b) V.next();
                if (bVar != null) {
                    i4 += com.xunmeng.pinduoduo.search.d.b.K;
                    List<a.C0422a> d = bVar.d();
                    if (d != null && !d.isEmpty()) {
                        int i5 = 1;
                        if (com.xunmeng.pinduoduo.aop_defensor.l.u(d) == 1) {
                            i = com.xunmeng.pinduoduo.search.d.b.G;
                        } else {
                            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(d);
                            while (true) {
                                int i6 = 0;
                                while (V2.hasNext()) {
                                    a.C0422a c0422a = (a.C0422a) V2.next();
                                    if (c0422a != null) {
                                        int i7 = i6 + i3;
                                        if (!TextUtils.isEmpty(c0422a.getDisplayText())) {
                                            double d2 = i3;
                                            double ceil = Math.ceil(this.t.measureText(displayText));
                                            Double.isNaN(d2);
                                            i7 += (int) (d2 + ceil);
                                        }
                                        if (i7 >= displayWidth) {
                                            break;
                                        }
                                        i6 = i7 + com.xunmeng.pinduoduo.search.d.b.m;
                                    }
                                }
                                i5++;
                            }
                            i = (com.xunmeng.pinduoduo.search.d.b.G * i5) + ((i5 - 1) * com.xunmeng.pinduoduo.search.d.b.m) + com.xunmeng.pinduoduo.search.d.b.g;
                        }
                        i4 += i;
                    }
                }
            }
            i2 = i4 + com.xunmeng.pinduoduo.search.d.b.N;
        }
        double displayHeight = ScreenUtil.getDisplayHeight();
        Double.isNaN(displayHeight);
        return (int) Math.min(i2, displayHeight * 0.6d);
    }

    public void i(com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar, boolean z) {
        boolean z2;
        int i;
        this.m = z;
        boolean z3 = false;
        if (aVar == null) {
            this.r = null;
        } else {
            List<com.xunmeng.pinduoduo.app_search_common.filter.outside.b> u = aVar.u();
            if (u != null) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(u) >= 1) {
                    List<a.C0422a> d = ((com.xunmeng.pinduoduo.app_search_common.filter.outside.b) com.xunmeng.pinduoduo.aop_defensor.l.y(u, 0)).d();
                    if (this.t == null) {
                        this.t = new TextPaint();
                    }
                    this.t.setTextSize(com.xunmeng.pinduoduo.search.d.b.ai);
                    if (d != null) {
                        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(d);
                        int i2 = 0;
                        z2 = false;
                        i = 0;
                        int i3 = 0;
                        while (V.hasNext()) {
                            a.C0422a c0422a = (a.C0422a) V.next();
                            if (c0422a != null && !TextUtils.isEmpty(c0422a.getDisplayText())) {
                                if (i < ScreenUtil.getDisplayWidth()) {
                                    i = (int) (i + this.t.measureText(c0422a.getDisplayText()) + (com.xunmeng.pinduoduo.search.d.b.m * 3));
                                }
                                if (c0422a.isTemporarySelected()) {
                                    i2 = i3;
                                    z2 = true;
                                }
                            } else {
                                V.remove();
                            }
                            i3++;
                        }
                        RecyclerView recyclerView = this.o;
                        if (recyclerView != null && !z) {
                            recyclerView.scrollToPosition(i2);
                        }
                    } else {
                        z2 = false;
                        i = 0;
                    }
                    if (i > ScreenUtil.getDisplayWidth()) {
                        z3 = true;
                    }
                    v(z3);
                    this.s = d;
                    z3 = z2;
                }
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(u);
                while (V2.hasNext()) {
                    com.xunmeng.pinduoduo.app_search_common.filter.outside.b bVar = (com.xunmeng.pinduoduo.app_search_common.filter.outside.b) V2.next();
                    if (bVar == null) {
                        V2.remove();
                    } else {
                        List<a.C0422a> d2 = bVar.d();
                        if (d2 != null && !d2.isEmpty()) {
                            if (!z3) {
                                Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(d2);
                                while (true) {
                                    if (!V3.hasNext()) {
                                        break;
                                    }
                                    a.C0422a c0422a2 = (a.C0422a) V3.next();
                                    if (c0422a2 != null && c0422a2.isTemporarySelected()) {
                                        z3 = true;
                                        break;
                                    }
                                }
                            }
                        } else {
                            V2.remove();
                        }
                    }
                }
            }
            this.d = aVar.getDisplayText();
            this.r = u;
        }
        e eVar = this.b;
        if (eVar != null) {
            eVar.d(z3);
        }
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        List<com.xunmeng.pinduoduo.app_search_common.filter.outside.b> list;
        if (viewHolder instanceof h) {
            List<a.C0422a> list2 = this.s;
            if (list2 != null) {
                ((h) viewHolder).b(i, (c.a) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, i));
            }
        } else if ((viewHolder instanceof g) && (list = this.r) != null) {
            ((g) viewHolder).c(i, (com.xunmeng.pinduoduo.app_search_common.filter.outside.b) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i));
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 0) {
            h a2 = h.a(viewGroup.getContext());
            a2.c(this.u);
            return a2;
        }
        g b = g.b(viewGroup.getContext());
        b.d(this.u);
        return b;
    }

    public d(com.xunmeng.pinduoduo.app_search_common.filter.c cVar, ViewGroup viewGroup, RecyclerView recyclerView, View view, View view2) {
        this.f20152a = cVar;
        this.n = viewGroup;
        this.o = recyclerView;
        this.p = view;
        this.q = view2;
    }

    public void j(int i, c.a aVar) {
        List<a.C0422a> d;
        if (aVar.isTemporarySelected()) {
            aVar.setTemporarySelected(false);
        } else {
            List<com.xunmeng.pinduoduo.app_search_common.filter.outside.b> list = this.r;
            if (list != null && i >= 0 && i <= com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                com.xunmeng.pinduoduo.app_search_common.filter.outside.b bVar = (com.xunmeng.pinduoduo.app_search_common.filter.outside.b) com.xunmeng.pinduoduo.aop_defensor.l.y(this.r, i);
                if (bVar != null && (d = bVar.d()) != null) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(d);
                    while (V.hasNext()) {
                        a.C0422a c0422a = (a.C0422a) V.next();
                        if (c0422a.isTemporarySelected() || c0422a.isSelected()) {
                            c0422a.setTemporarySelected(false);
                        }
                    }
                }
                aVar.setTemporarySelected(true);
            }
        }
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.m ? 1 : 0;
    }

    public void k(View.OnClickListener onClickListener) {
        this.c = onClickListener;
    }

    public void l(e eVar) {
        this.b = eVar;
    }
}
