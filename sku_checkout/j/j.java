package com.xunmeng.pinduoduo.sku_checkout.j;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.goods.entity.SkuSection;
import com.xunmeng.pinduoduo.sku.n.s;
import com.xunmeng.pinduoduo.sku_checkout.e.a;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21718a;
    public com.xunmeng.pinduoduo.sku_checkout.checkout.components.b b;
    boolean c;
    boolean d;
    private final IconSVGView k;
    private final TextView l;
    private final View m;
    private final TextView n;
    private final LinearLayout o;
    private final LinearLayout p;
    private final IconSVGView q;
    private final TextView r;
    private String s;
    private final a.InterfaceC0876a t;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.k.a u;
    private boolean v;

    private boolean A(com.xunmeng.pinduoduo.checkout_core.data.c cVar) {
        if (cVar == null) {
            return true;
        }
        return !cVar.c;
    }

    public static j g(ViewGroup viewGroup, LayoutInflater layoutInflater, a.InterfaceC0876a interfaceC0876a) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, layoutInflater, interfaceC0876a}, null, f21718a, true, 13529);
        if (c.f1422a) {
            return (j) c.b;
        }
        return new j(layoutInflater.inflate(R.layout.pdd_res_0x7f0c051b, viewGroup, false), interfaceC0876a, false);
    }

    private void w() {
        boolean z = false;
        if (com.android.efix.d.c(new Object[0], this, f21718a, false, 13522).f1422a) {
            return;
        }
        String str = "#FF9C9C9C";
        if (!((this.u.b == 1 || this.u.b == 2) ? true : true)) {
            if (!TextUtils.isEmpty(this.s)) {
                str = this.s;
            }
            this.q.edit().b("e7e9").c(str).g();
            return;
        }
        this.q.edit().b("ea3f").c("#FF9C9C9C").g();
    }

    private void x(SkuSection.HaiTaoAntiepidemic haiTaoAntiepidemic, com.xunmeng.pinduoduo.checkout_core.data.c cVar) {
        if (com.android.efix.d.c(new Object[]{haiTaoAntiepidemic, cVar}, this, f21718a, false, 13525).f1422a) {
            return;
        }
        if (haiTaoAntiepidemic != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, haiTaoAntiepidemic.getTxt());
            this.n.setTextColor(com.xunmeng.pinduoduo.app_base_ui.helper.b.a(this.itemView.getContext(), haiTaoAntiepidemic.getColor(), R.color.pdd_res_0x7f060363));
            this.n.setVisibility(0);
        } else {
            this.n.setVisibility(8);
        }
        if (this.n.getVisibility() == 0 && this.o.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.n.getLayoutParams();
            layoutParams.setMargins(ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(12.0f), 0);
            this.n.setLayoutParams(layoutParams);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.o.getLayoutParams();
            layoutParams2.setMargins(ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(9.0f), ScreenUtil.dip2px(12.0f), 0);
            this.o.setLayoutParams(layoutParams2);
        } else if (this.o.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.o.getLayoutParams();
            layoutParams3.setMargins(ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(12.0f), 0);
            this.o.setLayoutParams(layoutParams3);
        } else if (this.n.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) this.n.getLayoutParams();
            layoutParams4.setMargins(ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(12.0f), 0);
            this.n.setLayoutParams(layoutParams4);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
        }
        if (this.p.getVisibility() == 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
            LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) this.p.getLayoutParams();
            layoutParams5.setMargins(ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(12.0f), 0);
            this.p.setLayoutParams(layoutParams5);
            if (this.u.b == -1) {
                this.u.b = A(cVar) ? 1 : 0;
            }
            w();
            EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(8489985).impr().track();
        }
    }

    private void y() {
        if (!com.android.efix.d.c(new Object[0], this, f21718a, false, 13526).f1422a && com.xunmeng.pinduoduo.sku_checkout.i.a.aT() && this.d) {
            this.o.setGravity(5);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.o.getLayoutParams();
            layoutParams.topMargin = 0;
            layoutParams.rightMargin = ScreenUtil.dip2px(6.0f);
            this.o.setLayoutParams(layoutParams);
        }
    }

    private boolean z(com.xunmeng.pinduoduo.checkout_core.data.c cVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{cVar}, this, f21718a, false, 13528);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.aX()) {
            com.xunmeng.pinduoduo.mmkv.a a2 = com.xunmeng.pinduoduo.base_pinbridge.b.a("goods_sku");
            return !TextUtils.equals(a2.b("privacy_sku_key_" + cVar.e + "_" + com.aimi.android.common.auth.b.g()), "1");
        }
        return !s.d(cVar.e);
    }

    public void f(com.xunmeng.pinduoduo.sku_checkout.checkout.components.k.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, f21718a, false, 13527).f1422a) {
            return;
        }
        e(aVar);
    }

    public void h(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f21718a, false, 13531).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.m, i);
    }

    private boolean B() {
        return this.u.f21343a;
    }

    private void C(boolean z) {
        this.u.f21343a = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x005e, code lost:
        if (r2.contains(r3) == false) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(com.xunmeng.pinduoduo.sku_checkout.checkout.components.k.a r18) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.sku_checkout.j.j.e(com.xunmeng.pinduoduo.sku_checkout.checkout.components.k.a):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(View view, View view2) {
        int i = 1;
        if (this.u.b == 1) {
            i = 3;
        }
        this.u.b = i;
        w();
        EventTrackSafetyUtils.with(view.getContext()).pageElSn(8489985).click().track();
    }

    public j(final View view, a.InterfaceC0876a interfaceC0876a, boolean z) {
        super(view);
        this.u = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.k.a();
        this.v = false;
        this.c = false;
        this.d = false;
        this.t = interfaceC0876a;
        this.d = z;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f23);
        this.o = linearLayout;
        this.k = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f0908bf);
        this.l = (TextView) view.findViewById(R.id.pdd_res_0x7f091a9a);
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090db7);
        this.p = linearLayout2;
        this.q = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f0908a8);
        this.r = (TextView) view.findViewById(R.id.pdd_res_0x7f0916cf);
        this.m = view.findViewById(R.id.pdd_res_0x7f09167b);
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f0918e7);
        linearLayout.setOnClickListener(new View.OnClickListener(this, view) { // from class: com.xunmeng.pinduoduo.sku_checkout.j.k

            /* renamed from: a  reason: collision with root package name */
            private final j f21721a;
            private final View b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f21721a.j(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21721a = this;
                this.b = view;
            }
        });
        linearLayout2.setOnClickListener(new View.OnClickListener(this, view) { // from class: com.xunmeng.pinduoduo.sku_checkout.j.l

            /* renamed from: a  reason: collision with root package name */
            private final j f21722a;
            private final View b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f21722a.i(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21722a = this;
                this.b = view;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(View view, View view2) {
        if (view.getVisibility() == 0) {
            if (B()) {
                this.k.edit().b("e7e9").c("#FF9C9C9C").g();
                C(false);
                this.t.bA(false);
                return;
            }
            this.k.edit().b("ea3f").c("#FFE02E24").g();
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.aX() && this.u.c != null && this.u.c.e != null) {
                com.xunmeng.pinduoduo.mmkv.a a2 = com.xunmeng.pinduoduo.base_pinbridge.b.a("goods_sku");
                a2.putString("privacy_sku_key_" + this.u.c.e + "_" + com.aimi.android.common.auth.b.g(), "1").apply();
            }
            C(true);
            this.t.bA(true);
        }
    }
}
