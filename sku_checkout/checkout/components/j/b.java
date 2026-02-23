package com.xunmeng.pinduoduo.sku_checkout.checkout.components.j;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleConstraintLayout;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.checkout_core.data.pay.PayChannel;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.sku.n.v;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.a;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.n;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.o;
import com.xunmeng.pinduoduo.sku_service.entity.DisplayItem;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends com.xunmeng.pinduoduo.sku_checkout.checkout.components.a implements View.OnClickListener {
    private boolean A;

    /* renamed from: a  reason: collision with root package name */
    public a f21335a;
    public boolean b;
    private FlexibleConstraintLayout o;
    private TextView p;
    private TextView q;
    private View r;
    private View s;
    private View t;
    private com.xunmeng.pinduoduo.checkout_core.a.a.a u;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.b v;
    private View.OnClickListener w;
    private int x;
    private boolean y;
    private boolean z;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void ci(String str);

        void cj();
    }

    private int D(List<DisplayItem> list) {
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                DisplayItem displayItem = (DisplayItem) V.next();
                if (displayItem.getText() != null && displayItem.getFontSize() != 0) {
                    return displayItem.getFontSize();
                }
            }
        }
        return 0;
    }

    private void F(boolean z) {
        if (z) {
            ((ViewGroup.MarginLayoutParams) this.r.getLayoutParams()).rightMargin = ScreenUtil.dip2px(9.0f);
            l.T(this.r, 0);
            i().setOnClickListener(this);
            this.o.getRender().V(this.x);
        } else {
            ((ViewGroup.MarginLayoutParams) this.r.getLayoutParams()).rightMargin = 0;
            l.T(this.r, 8);
            i().setOnClickListener(this.w);
            this.o.getRender().V(-1);
        }
        this.o.requestLayout();
    }

    private void B() {
        l.T(this.s, 0);
        l.T(this.t, 0);
    }

    private void E(List<DisplayItem> list, int i) {
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                DisplayItem displayItem = (DisplayItem) V.next();
                if (displayItem.getText() != null && displayItem.getFontSize() != i) {
                    displayItem.setFontSize(i);
                }
            }
        }
    }

    public void e(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, boolean z, final boolean z2) {
        this.b = z2;
        this.v = bVar;
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a aVar = bVar.q;
        final com.xunmeng.pinduoduo.sku_checkout.checkout.components.j.a aVar2 = bVar.r;
        final boolean z3 = false;
        if (aVar2 == null) {
            j(false);
        } else if (z) {
            l.T(this.s, 0);
            l.T(this.t, 8);
            j(false);
        } else {
            B();
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b bVar2 = (com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(g.f21341a).j(null);
            if (bVar2 != null) {
                z3 = bVar2.k();
            }
            l.O(this.q, aVar2.c);
            if (this.z && !this.A) {
                HandlerBuilder.getMainHandler(ThreadBiz.Checkout).post("CheckoutPromotionView#setData", new Runnable(this, z2, aVar2, z3) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.j.h

                    /* renamed from: a  reason: collision with root package name */
                    private final b f21342a;
                    private final boolean b;
                    private final a c;
                    private final boolean d;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f21342a.n(this.b, this.c, this.d);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f21342a = this;
                        this.b = z2;
                        this.c = aVar2;
                        this.d = z3;
                    }
                });
            } else if (z2) {
                C(aVar2, z3);
            } else {
                c(aVar2);
            }
        }
    }

    public void l(int i) {
        l.T(this.s, i);
    }

    public void m(boolean z) {
        this.f = z;
        B();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(boolean z, com.xunmeng.pinduoduo.sku_checkout.checkout.components.j.a aVar, boolean z2) {
        if (z) {
            C(aVar, z2);
        } else {
            c(aVar);
        }
        this.A = true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        a aVar = this.f21335a;
        if (aVar != null) {
            aVar.cj();
        }
    }

    public b(View view, a.InterfaceC0863a interfaceC0863a, boolean z) {
        super(view, interfaceC0863a, z);
        this.y = com.xunmeng.pinduoduo.sku_checkout.i.a.bx();
        this.z = com.xunmeng.pinduoduo.sku_checkout.i.a.by();
        this.A = false;
    }

    private void C(com.xunmeng.pinduoduo.sku_checkout.checkout.components.j.a aVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        char c;
        if (!aVar.n()) {
            j(false);
            return;
        }
        j(true);
        View view = this.r;
        if (aVar.f21334a) {
            i = 0;
        } else {
            i = 8;
        }
        l.T(view, i);
        n ae = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ae(this.v.m);
        if (ae != null && ae.a() != null) {
            Iterator V = l.V(ae.a());
            while (V.hasNext()) {
                o oVar = (o) V.next();
                if (!TextUtils.isEmpty(oVar.f21521a)) {
                    EventTrackSafetyUtils.with(i().getContext()).pageElSn(com.xunmeng.pinduoduo.basekit.commonutil.b.a(oVar.f21521a)).impr().track();
                }
            }
        }
        if (aVar.f21334a) {
            F(true);
            if (z) {
                EventTrackSafetyUtils.with(i().getContext()).pageElSn(5197364).impr().track();
            } else {
                EventTrackSafetyUtils.with(i().getContext()).pageElSn(5197359).impr().track();
            }
        } else {
            F(false);
            EventTrackSafetyUtils.with(i().getContext()).pageElSn(5197367).impr().track();
        }
        List<DisplayItem> i2 = aVar.i();
        List<DisplayItem> k = aVar.k();
        PayChannel payChannel = (PayChannel) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.v.ax()).h(c.f21337a).j(null);
        if (k != null && !k.isEmpty()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((z2 || com.xunmeng.pinduoduo.sku_checkout.i.a.J()) && payChannel != null && TextUtils.equals(payChannel.getChannel(), aVar.d)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            int b = p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.v.r).h(d.f21338a).h(e.f21339a).j(0));
            String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.v.r).h(f.f21340a).j(null);
            if (33 == b && payChannel != null && !TextUtils.equals(payChannel.getChannel(), str)) {
                if (l.i(str) == -1411767992 && l.R(str, "DUODUOPAY")) {
                    c = 0;
                } else {
                    c = 65535;
                }
                if (c == 0) {
                    EventTrackSafetyUtils.with(i().getContext()).pageElSn(6127854).impr().track();
                }
            }
        }
        List<DisplayItem> s = aVar.s();
        List<DisplayItem> q = aVar.q();
        if (!z3 || s == null) {
            s = q;
        }
        if (s != null && !s.isEmpty()) {
            TextView textView = this.q;
            l.O(textView, v.d(s, 16777215, textView));
        }
        if (z3) {
            i2 = k;
        }
        if (i2 != null && !i2.isEmpty()) {
            if (this.y) {
                boolean c2 = this.u.c(i2, this.p);
                if (c2) {
                    for (int D = D(i2) - 1; D >= 12; D--) {
                        E(i2, D);
                        c2 = this.u.c(i2, this.p);
                        if (!c2) {
                            break;
                        }
                    }
                }
                if (c2) {
                    if (s != null && !s.isEmpty()) {
                        for (int D2 = D(s) - 1; D2 >= 13; D2--) {
                            E(s, D2);
                            TextView textView2 = this.q;
                            l.O(textView2, v.d(s, 16777215, textView2));
                            if (!this.u.c(i2, this.p)) {
                                return;
                            }
                        }
                        return;
                    }
                    for (int i3 = 14; i3 >= 13; i3--) {
                        this.q.setTextSize(1, i3);
                        if (!this.u.c(i2, this.p)) {
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            this.u.c(i2, this.p);
            return;
        }
        j(false);
    }

    public void c(com.xunmeng.pinduoduo.sku_checkout.checkout.components.j.a aVar) {
        List<DisplayItem> o = aVar.o();
        if (o != null && !o.isEmpty()) {
            TextView textView = this.q;
            l.O(textView, v.d(o, 16777215, textView));
        }
        if (!aVar.m()) {
            j(false);
            return;
        }
        j(true);
        List<DisplayItem> g = aVar.g();
        if (this.y) {
            boolean c = this.u.c(g, this.p);
            if (c) {
                for (int D = D(g) - 1; D >= 12; D--) {
                    E(g, D);
                    c = this.u.c(g, this.p);
                    if (!c) {
                        break;
                    }
                }
            }
            if (c) {
                if (o != null && !o.isEmpty()) {
                    for (int D2 = D(o) - 1; D2 >= 13; D2--) {
                        E(o, D2);
                        TextView textView2 = this.q;
                        l.O(textView2, v.d(o, 16777215, textView2));
                        if (!this.u.c(g, this.p)) {
                            break;
                        }
                    }
                } else {
                    for (int i = 14; i >= 13; i--) {
                        this.q.setTextSize(1, i);
                        if (!this.u.c(g, this.p)) {
                            break;
                        }
                    }
                }
            }
        } else {
            this.u.c(g, this.p);
        }
        F(aVar.b);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.a
    protected void d(View view) {
        this.q = (TextView) view.findViewById(R.id.pdd_res_0x7f091a96);
        this.p = (TextView) view.findViewById(R.id.pdd_res_0x7f091a93);
        this.r = view.findViewById(R.id.pdd_res_0x7f090a48);
        this.s = view.findViewById(R.id.pdd_res_0x7f09167b);
        this.t = view.findViewById(R.id.pdd_res_0x7f090353);
        B();
        this.u = new com.xunmeng.pinduoduo.checkout_core.a.a.a();
        this.w = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.j.b.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (b.this.f21335a != null && !b.this.b) {
                    b.this.f21335a.ci(ImString.getString((int) R.string.app_sku_checkout_unselected_promotion_click_toast));
                }
                EventTrackSafetyUtils.with(b.this.i().getContext()).pageElSn(5197367).click().track();
            }
        };
        FlexibleConstraintLayout flexibleConstraintLayout = (FlexibleConstraintLayout) i();
        this.o = flexibleConstraintLayout;
        this.x = flexibleConstraintLayout.getRender().u;
    }

    public void j(boolean z) {
        int i;
        View i2 = i();
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        l.T(i2, i);
    }

    public void k(int i) {
        if (i().getVisibility() == 0) {
            if (i > ScreenUtil.dip2px(4.0f)) {
                if (this.s.getVisibility() == 0) {
                    l.T(this.s, 4);
                }
            } else if (this.s.getVisibility() == 4) {
                l.T(this.s, 0);
            }
        }
    }
}
