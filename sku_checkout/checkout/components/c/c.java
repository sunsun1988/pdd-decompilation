package com.xunmeng.pinduoduo.sku_checkout.checkout.components.c;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.pay_core.common.PayMethod;
import com.xunmeng.pinduoduo.sku.n.r;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.a;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends com.xunmeng.pinduoduo.sku_checkout.checkout.components.a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21268a;
    public a b;
    private View j;
    private TextView k;
    private TextView l;
    private TextView m;
    private View n;
    private TextView o;
    private TextView p;
    private View q;
    private int r;
    private ViewGroup s;
    private int t;
    private int u;
    private b v;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void bW(boolean z);
    }

    private void A(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f21268a, false, 23129).f1422a) {
            return;
        }
        this.o = (TextView) view.findViewById(R.id.pdd_res_0x7f09172f);
        this.p = (TextView) view.findViewById(R.id.pdd_res_0x7f091730);
        this.q = view.findViewById(R.id.pdd_res_0x7f090edf);
    }

    private void B(e eVar) {
        if (com.android.efix.d.c(new Object[]{eVar}, this, f21268a, false, 23131).f1422a) {
            return;
        }
        C(this.j);
        l.T(this.j, 0);
        l.T(this.n, 8);
        if (TextUtils.isEmpty(eVar.f)) {
            this.k.setVisibility(8);
        } else {
            this.k.setVisibility(0);
            l.O(this.k, eVar.f);
        }
        if (TextUtils.isEmpty(eVar.d)) {
            this.l.setVisibility(8);
        } else {
            if (this.k.getVisibility() == 0) {
                this.l.setTextSize(1, 12.0f);
                this.j.getLayoutParams().height = this.t;
            } else {
                this.j.getLayoutParams().height = this.u;
                this.l.setTextSize(1, 14.0f);
            }
            l.O(this.l, eVar.d);
            this.l.setVisibility(0);
            this.l.setTextColor(eVar.e);
        }
        if (eVar.g) {
            this.m.setVisibility(8);
        } else {
            this.m.setVisibility(0);
        }
        if (eVar.h) {
            this.j.setOnClickListener(null);
            this.m.setOnClickListener(null);
            return;
        }
        this.j.setOnClickListener(this);
        this.m.setOnClickListener(this);
    }

    private void C(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f21268a, false, 23133).f1422a) {
            return;
        }
        this.k = (TextView) view.findViewById(R.id.pdd_res_0x7f091733);
        this.l = (TextView) view.findViewById(R.id.pdd_res_0x7f091732);
        this.m = (TextView) view.findViewById(R.id.pdd_res_0x7f09172e);
    }

    private void D(boolean z) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f21268a, false, 23151).f1422a && this.b != null) {
            r.b("CheckoutAuthView", "用户点击了商品实名登记");
            this.b.bW(z);
        }
    }

    private void w(b bVar, com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar2) {
        if (com.android.efix.d.c(new Object[]{bVar, bVar2}, this, f21268a, false, 23116).f1422a) {
            return;
        }
        this.v = bVar;
        e eVar = (e) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(d.f21269a).j(null);
        if (eVar == null) {
            x();
        } else if (eVar.i && bVar2 != null && PayMethod.isAlternativeType(bVar2.b.type, 6)) {
            x();
        } else {
            y();
            if (TextUtils.isEmpty(eVar.c)) {
                B(eVar);
            } else {
                z(eVar);
            }
        }
    }

    private void x() {
        if (com.android.efix.d.c(new Object[0], this, f21268a, false, 23117).f1422a) {
            return;
        }
        ViewParent parent = i().getParent();
        if (parent instanceof ViewGroup) {
            this.s = (ViewGroup) parent;
            for (int i = 0; i < this.s.getChildCount(); i++) {
                if (this.s.getChildAt(i) == i()) {
                    this.r = i;
                    this.s.removeViewAt(i);
                }
            }
        }
    }

    private void y() {
        ViewGroup viewGroup;
        if (!com.android.efix.d.c(new Object[0], this, f21268a, false, 23118).f1422a && i().getParent() == null && (viewGroup = this.s) != null && this.r < viewGroup.getChildCount()) {
            this.s.addView(i(), this.r);
        }
    }

    private void z(e eVar) {
        if (com.android.efix.d.c(new Object[]{eVar}, this, f21268a, false, 23127).f1422a) {
            return;
        }
        A(this.n);
        l.T(this.n, 0);
        l.T(this.j, 8);
        if (TextUtils.isEmpty(eVar.d)) {
            this.p.setVisibility(8);
        } else {
            this.p.setVisibility(0);
            l.O(this.p, eVar.d);
            this.p.setTextColor(eVar.e);
        }
        if (TextUtils.isEmpty(eVar.c)) {
            this.o.setVisibility(8);
        } else {
            if (this.p.getVisibility() == 0) {
                this.n.getLayoutParams().height = this.t;
            } else {
                this.n.getLayoutParams().height = this.u;
            }
            this.o.setVisibility(0);
            l.O(this.o, eVar.c);
        }
        if (eVar.g) {
            l.T(this.q, 8);
        } else {
            l.T(this.q, 0);
        }
        if (!eVar.h && !eVar.g) {
            this.n.setEnabled(true);
            this.n.setOnClickListener(this);
            return;
        }
        this.n.setEnabled(false);
        this.n.setOnClickListener(null);
    }

    public void c(b bVar, com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar2) {
        if (com.android.efix.d.c(new Object[]{bVar, bVar2}, this, f21268a, false, 23115).f1422a) {
            return;
        }
        w(bVar, bVar2);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.a
    public void d(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f21268a, false, 23105).f1422a) {
            return;
        }
        this.n = view.findViewById(R.id.pdd_res_0x7f090cab);
        this.j = view.findViewById(R.id.pdd_res_0x7f090caa);
    }

    public void e(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f21268a, false, 23148).f1422a) {
            return;
        }
        D(z);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f21268a, false, 23134).f1422a) {
            return;
        }
        D(false);
    }

    public c(View view, a.InterfaceC0863a interfaceC0863a) {
        super(view, interfaceC0863a);
        this.t = ScreenUtil.dip2px(60.0f);
        this.u = ScreenUtil.dip2px(44.0f);
    }
}
