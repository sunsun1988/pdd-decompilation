package com.xunmeng.pinduoduo.checkout_core.view.paymentchannel;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.efix.e;
import com.xunmeng.pinduoduo.adapter_sdk.BotLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.checkout_core.data.pay.PayChannel;
import com.xunmeng.pinduoduo.checkout_core.data.pay.d;
import com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.CreditCardPaymentView;
import com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.k;
import com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.m;
import com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.n;
import com.xunmeng.pinduoduo.checkout_core_compat.PluginCompatUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.pay_core.common.PayMethod;
import com.xunmeng.pinduoduo.pay_core.entity.HuabeiInstallment;
import com.xunmeng.pinduoduo.pay_core.unipayment.item.InstallmentItemInfo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends com.xunmeng.pinduoduo.checkout_core.view.b.b {
    public static com.android.efix.a g;
    private LayoutInflater D;
    private List<n> E;
    private View F;
    private View G;
    private ImageView H;
    private HuabeiInstallment I;
    private d.a J;
    private InstallmentItemInfo K;
    private boolean L;
    public PayMethod h;
    public InterfaceC0569a i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0569a {
        void a(b bVar);

        void b(b bVar);

        void c(b bVar, String str);

        void d(boolean z, String str);

        void e(n nVar);
    }

    private void M() {
        int i;
        if (com.android.efix.d.c(new Object[0], this, g, false, 5588).f1422a) {
            return;
        }
        Iterator V = l.V(this.E);
        boolean z = false;
        boolean z2 = false;
        while (V.hasNext()) {
            n nVar = (n) V.next();
            if (nVar.A) {
                if (PayMethod.isAlternativeType(nVar.z.type, 1)) {
                    z = true;
                    z2 = true;
                } else {
                    z = true;
                }
            }
        }
        View view = this.F;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        l.T(view, i);
        l.T(this.G, z2 ? 0 : 8);
    }

    private void N() {
        if (!com.android.efix.d.c(new Object[0], this, g, false, 5589).f1422a && this.h != null) {
            Iterator V = l.V(this.E);
            while (V.hasNext()) {
                n nVar = (n) V.next();
                if (PayMethod.isAlternativeType(this.h.type, nVar.z.type) && nVar.Q()) {
                    y(this.h);
                    return;
                }
            }
        }
    }

    private void O() {
        if (com.android.efix.d.c(new Object[0], this, g, false, 5590).f1422a || this.E.isEmpty()) {
            return;
        }
        List<n> list = this.E;
        ((n) l.y(list, l.u(list) - 1)).R();
    }

    private void P(PayMethod payMethod) {
        boolean z;
        k kVar;
        if (!com.android.efix.d.c(new Object[]{payMethod}, this, g, false, 5593).f1422a && !this.E.isEmpty()) {
            Iterator V = l.V(this.E);
            while (V.hasNext()) {
                n nVar = (n) V.next();
                if (nVar != null) {
                    if (PayMethod.isAlternativeType(payMethod.type, nVar.z.type) && !this.L) {
                        z = true;
                    } else {
                        z = false;
                    }
                    nVar.j(z);
                    if (z && nVar.A) {
                        w();
                    }
                    if (PayMethod.isAlternativeType(nVar.z.type, 7)) {
                        ((com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.l) nVar).e(nVar.z, this.I);
                    }
                    if (PayMethod.isAlternativeType(nVar.z.type, 14) && (nVar instanceof CreditCardPaymentView)) {
                        ((CreditCardPaymentView) nVar).k(nVar.z, this.J);
                    }
                    if (PayMethod.isAlternativeType(nVar.z.type, 15) && (nVar instanceof m)) {
                        ((m) nVar).d(nVar.z, this.K);
                    }
                    if (nVar instanceof k) {
                        kVar = (k) nVar;
                    } else {
                        kVar = null;
                    }
                    if (com.xunmeng.pinduoduo.checkout_core.a.b.c() && PayMethod.isAlternativeType(nVar.z.type, 10) && kVar != null && !kVar.b) {
                        if (z) {
                            nVar.O();
                            Map<String, Object> map = payMethod.extra;
                            if (map != null && l.h(map, "select_bank_code") != null) {
                                kVar.g(String.valueOf(l.h(map, "select_bank_code")), false);
                            } else {
                                kVar.g(null, true);
                            }
                        } else {
                            kVar.g(null, false);
                        }
                        kVar.k();
                    }
                }
            }
        }
    }

    private void Q() {
        if (!com.android.efix.d.c(new Object[0], this, g, false, 5594).f1422a && !this.E.isEmpty()) {
            Iterator V = l.V(this.E);
            while (V.hasNext()) {
                n nVar = (n) V.next();
                if (nVar != null && PayMethod.isAlternativeType(nVar.z.type, 7)) {
                    ((com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.l) nVar).e(nVar.z, this.I);
                }
            }
        }
    }

    private void R() {
        if (!com.android.efix.d.c(new Object[0], this, g, false, 5595).f1422a && !this.E.isEmpty()) {
            Iterator V = l.V(this.E);
            while (V.hasNext()) {
                n nVar = (n) V.next();
                if (nVar != null && PayMethod.isAlternativeType(nVar.z.type, 14)) {
                    ((CreditCardPaymentView) nVar).k(nVar.z, this.J);
                }
            }
        }
    }

    private void S() {
        if (!com.android.efix.d.c(new Object[0], this, g, false, 5596).f1422a && !this.E.isEmpty()) {
            Iterator V = l.V(this.E);
            while (V.hasNext()) {
                n nVar = (n) V.next();
                if (nVar != null && PayMethod.isAlternativeType(nVar.z.type, 15)) {
                    ((m) nVar).d(nVar.z, this.K);
                }
            }
        }
    }

    public void A(b bVar) {
        InterfaceC0569a interfaceC0569a;
        if (!com.android.efix.d.c(new Object[]{bVar}, this, g, false, 5598).f1422a && (interfaceC0569a = this.i) != null) {
            interfaceC0569a.b(bVar);
        }
    }

    public void B(b bVar, String str) {
        InterfaceC0569a interfaceC0569a;
        if (!com.android.efix.d.c(new Object[]{bVar, str}, this, g, false, 5599).f1422a && (interfaceC0569a = this.i) != null) {
            interfaceC0569a.c(bVar, str);
        }
    }

    public void C(boolean z, String str) {
        InterfaceC0569a interfaceC0569a;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str}, this, g, false, 5600).f1422a && (interfaceC0569a = this.i) != null) {
            interfaceC0569a.d(z, str);
        }
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.view.b.b
    public void f(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, g, false, 5579).f1422a) {
            return;
        }
        View inflate = n().inflate(R.layout.pdd_res_0x7f0c016a, (ViewGroup) m(), false);
        this.F = inflate;
        this.G = inflate.findViewById(R.id.pdd_res_0x7f090cc0);
        this.H = (ImageView) this.F.findViewById(R.id.pdd_res_0x7f090b78);
        GlideUtils.with(this.c.getContext()).load(PluginCompatUtil.getPaymentTypeDefaultUrl(1)).build().into(this.H);
        this.F.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f13212a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (com.android.efix.d.c(new Object[]{view2}, this, f13212a, false, 5569).f1422a) {
                    return;
                }
                a.this.w();
            }
        });
        if (this.d) {
            ViewGroup.LayoutParams layoutParams = this.F.getLayoutParams();
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                layoutParams.height = ScreenUtil.dip2px(40.0f);
                this.F.setLayoutParams(layoutParams);
                ((TextView) this.F.findViewById(R.id.pdd_res_0x7f091be7)).setTextSize(1, 16.0f);
                ((TextView) this.F.findViewById(R.id.pdd_res_0x7f091a2e)).setTextSize(1, 16.0f);
                ((TextView) this.F.findViewById(R.id.pdd_res_0x7f091a2d)).setTextSize(1, 16.0f);
                ((IconView) this.F.findViewById(R.id.pdd_res_0x7f090a92)).setTextSize(1, 13.0f);
            }
        }
    }

    public LayoutInflater n() {
        e c = com.android.efix.d.c(new Object[0], this, g, false, 5578);
        if (c.f1422a) {
            return (LayoutInflater) c.b;
        }
        if (this.D == null) {
            this.D = LayoutInflater.from(this.c.getContext());
        }
        return this.D;
    }

    public void o(c cVar, boolean z) {
        if (com.android.efix.d.c(new Object[]{cVar, new Byte(z ? (byte) 1 : (byte) 0)}, this, g, false, 5580).f1422a) {
            return;
        }
        q(cVar, false, false, false);
    }

    public void p(c cVar, boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{cVar, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, g, false, 5581).f1422a) {
            return;
        }
        q(cVar, false, z2, false);
    }

    public void q(c cVar, boolean z, boolean z2, boolean z3) {
        if (com.android.efix.d.c(new Object[]{cVar, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, g, false, 5582).f1422a) {
            return;
        }
        this.L = z2;
        if (cVar == null) {
            l.T(this.c, 8);
            return;
        }
        List<b> g2 = cVar.g();
        if (g2 == null || g2.isEmpty()) {
            l.T(this.c, 8);
            return;
        }
        this.I = cVar.c;
        this.J = cVar.d;
        this.K = cVar.e;
        this.h = cVar.f13215a;
        this.E.clear();
        HashSet hashSet = new HashSet();
        Iterator V = l.V(g2);
        while (V.hasNext()) {
            b bVar = (b) V.next();
            if (bVar != null) {
                PayMethod payMethod = bVar.b;
                if (!payMethod.isHidden && !hashSet.contains(Integer.valueOf(payMethod.type))) {
                    PayChannel payChannel = bVar.f13214a;
                    hashSet.add(Integer.valueOf(bVar.b.type));
                    if (PayMethod.isAlternativeType(payMethod.type, 7)) {
                        this.E.add(new com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.l(bVar, this, this.l));
                    } else if (PayMethod.isAlternativeType(payMethod.type, 14)) {
                        CreditCardPaymentView creditCardPaymentView = new CreditCardPaymentView(bVar, this, this.l);
                        creditCardPaymentView.e = cVar.f;
                        this.E.add(creditCardPaymentView);
                    } else if (z3 && PayMethod.isAlternativeType(payMethod.type, 10) && payChannel != null && payChannel.isValidDuoDuoAvBindCard() && com.xunmeng.pinduoduo.checkout_core.a.b.c()) {
                        this.E.add(new k(bVar, this, this.l, false, z3));
                    } else if (PayMethod.isAlternativeType(payMethod.type, 10) && payChannel != null && payChannel.isValidDuoDuoBindCardVO() && com.xunmeng.pinduoduo.checkout_core.a.b.d()) {
                        this.E.add(new k(bVar, this, this.l, true, z3));
                    } else if (com.xunmeng.pinduoduo.checkout_core.a.b.f() && PayMethod.isAlternativeType(payMethod.type, 15)) {
                        this.E.add(new m(bVar, this, this.l));
                    } else {
                        this.E.add(new n(bVar, this, this.l, z3));
                    }
                }
            }
        }
        m().removeAllViewsInLayout();
        Iterator V2 = l.V(this.E);
        while (V2.hasNext()) {
            m().addView(((n) V2.next()).E);
        }
        m().addView(this.F);
        if (z) {
            M();
        } else {
            w();
        }
        N();
    }

    public void s(c cVar, boolean z) {
        if (com.android.efix.d.c(new Object[]{cVar, new Byte(z ? (byte) 1 : (byte) 0)}, this, g, false, 5583).f1422a) {
            return;
        }
        this.j = true;
        o(cVar, z);
    }

    public void t(c cVar) {
        HuabeiInstallment huabeiInstallment;
        if (com.android.efix.d.c(new Object[]{cVar}, this, g, false, 5584).f1422a) {
            return;
        }
        if (cVar != null) {
            huabeiInstallment = cVar.c;
        } else {
            huabeiInstallment = null;
        }
        this.I = huabeiInstallment;
        Q();
    }

    public void u(c cVar) {
        d.a aVar;
        if (com.android.efix.d.c(new Object[]{cVar}, this, g, false, 5585).f1422a) {
            return;
        }
        if (cVar != null) {
            aVar = cVar.d;
        } else {
            aVar = null;
        }
        this.J = aVar;
        R();
    }

    public void v(c cVar) {
        InstallmentItemInfo installmentItemInfo;
        if (com.android.efix.d.c(new Object[]{cVar}, this, g, false, 5586).f1422a) {
            return;
        }
        if (cVar != null) {
            installmentItemInfo = cVar.e;
        } else {
            installmentItemInfo = null;
        }
        this.K = installmentItemInfo;
        S();
    }

    public void w() {
        if (com.android.efix.d.c(new Object[0], this, g, false, 5587).f1422a) {
            return;
        }
        Iterator V = l.V(this.E);
        while (V.hasNext()) {
            n nVar = (n) V.next();
            InterfaceC0569a interfaceC0569a = this.i;
            if (interfaceC0569a != null) {
                interfaceC0569a.e(nVar);
            }
            nVar.P(false);
        }
        l.T(this.F, 8);
        O();
    }

    public void x(b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, g, false, 5591).f1422a) {
            return;
        }
        y(bVar.b);
        InterfaceC0569a interfaceC0569a = this.i;
        if (interfaceC0569a != null) {
            interfaceC0569a.a(bVar);
        }
    }

    public void y(PayMethod payMethod) {
        if (com.android.efix.d.c(new Object[]{payMethod}, this, g, false, 5592).f1422a) {
            return;
        }
        if (payMethod == null) {
            BotLog.w("app_checkout_payment_channel_view", "update selected pay method, but selected is null");
            return;
        }
        BotLog.i("app_checkout_payment_channel_view", "update selected pay method: %s", payMethod.toString());
        this.h = payMethod;
        P(payMethod);
    }

    public void z() {
        if (!com.android.efix.d.c(new Object[0], this, g, false, 5597).f1422a && !this.E.isEmpty()) {
            Iterator V = l.V(this.E);
            while (V.hasNext()) {
                n nVar = (n) V.next();
                if (nVar != null && PayMethod.isAlternativeType(nVar.z.type, 14)) {
                    ((CreditCardPaymentView) nVar).g(true);
                }
            }
        }
    }

    public LinearLayout m() {
        return (LinearLayout) this.c;
    }

    public a(LinearLayout linearLayout, com.xunmeng.pinduoduo.checkout_core.view.b.a aVar) {
        super(linearLayout.getContext(), linearLayout, aVar);
        this.E = new ArrayList();
        this.k = false;
        this.L = false;
    }

    public List<n> r() {
        return this.E;
    }
}
