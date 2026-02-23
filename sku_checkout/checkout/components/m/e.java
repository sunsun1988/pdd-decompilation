package com.xunmeng.pinduoduo.sku_checkout.checkout.components.m;

import android.support.design.widget.AppBarLayout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.checkout_core.widget.a.c;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.a;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.b;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.h;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.r;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends com.xunmeng.pinduoduo.sku_checkout.checkout.components.a implements View.OnClickListener, b.a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21368a;
    public a b;
    public com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.b c;
    public com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.f e;
    private TextView o;
    private View p;
    private final AppBarLayout q;
    private final com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.b r;
    private final com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.f s;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.b t;
    private com.xunmeng.pinduoduo.goods.entity.a.f u;
    private int v;
    private final boolean w;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void bM();

        void bN(String str);

        void bP(String str, String str2);

        void bQ(String str);
    }

    private boolean x() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21368a, false, 23186);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.t.at("disable_service_tag_from_goods_detail", 0L) == 1;
    }

    private void y(final com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, boolean z) {
        if (com.android.efix.d.c(new Object[]{bVar, new Byte(z ? (byte) 1 : (byte) 0)}, this, f21368a, false, 23189).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar = bVar.B;
        if (aVar != null && aVar.h()) {
            l.O(this.o, ImString.getString((int) R.string.app_sku_checkout_old_for_new_title));
            z = true;
        } else {
            k(this.u, bVar);
        }
        if (this.w) {
            l.T(this.p, 8);
        } else {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final AtomicBoolean atomicBoolean2 = new AtomicBoolean(true);
            final AtomicBoolean atomicBoolean3 = new AtomicBoolean(true);
            this.q.b(new AppBarLayout.c(this, atomicBoolean3, bVar, atomicBoolean, atomicBoolean2) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.m.f
                private final e b;
                private final AtomicBoolean c;
                private final com.xunmeng.pinduoduo.sku_checkout.checkout.components.b d;
                private final AtomicBoolean e;
                private final AtomicBoolean f;

                @Override // android.support.design.widget.AppBarLayout.a
                public void a(AppBarLayout appBarLayout, int i) {
                    this.b.n(this.c, this.d, this.e, this.f, appBarLayout, i);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = atomicBoolean3;
                    this.d = bVar;
                    this.e = atomicBoolean;
                    this.f = atomicBoolean2;
                }
            });
        }
        if (z) {
            this.q.setExpanded(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.b.a, com.xunmeng.pinduoduo.sku_checkout.checkout.components.m.e.a
    public void bM() {
        a aVar;
        if (!com.android.efix.d.c(new Object[0], this, f21368a, false, 23190).f1422a && (aVar = this.b) != null) {
            aVar.bM();
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.b.a, com.xunmeng.pinduoduo.sku_checkout.checkout.components.m.e.a
    public void bN(String str) {
        a aVar;
        if (!com.android.efix.d.c(new Object[]{str}, this, f21368a, false, 23192).f1422a && (aVar = this.b) != null) {
            aVar.bN(str);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.b.a
    public void bO(JSONObject jSONObject, String str) {
        if (com.android.efix.d.c(new Object[]{jSONObject, str}, this, f21368a, false, 23201).f1422a) {
            return;
        }
        h.a(this, jSONObject, str);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.b.a, com.xunmeng.pinduoduo.sku_checkout.checkout.components.m.e.a
    public void bP(String str, String str2) {
        a aVar;
        if (!com.android.efix.d.c(new Object[]{str, str2}, this, f21368a, false, 23194).f1422a && (aVar = this.b) != null) {
            aVar.bP(str, str2);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.b.a, com.xunmeng.pinduoduo.sku_checkout.checkout.components.m.e.a
    public void bQ(String str) {
        a aVar;
        if (!com.android.efix.d.c(new Object[]{str}, this, f21368a, false, 23193).f1422a && (aVar = this.b) != null) {
            aVar.bQ(str);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.a
    public void d(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f21368a, false, 23173).f1422a) {
            return;
        }
        this.o = (TextView) view.findViewById(R.id.pdd_res_0x7f091b8e);
        this.p = view.findViewById(R.id.pdd_res_0x7f0905ce);
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.b bVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.b(view.findViewById(R.id.pdd_res_0x7f09042b), this.g, true, false);
        this.c = bVar;
        bVar.b = this;
        this.e = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.f(view.findViewById(R.id.pdd_res_0x7f090437), this.g, true);
        this.v = view.getResources().getInteger(17694721);
    }

    public void j(com.xunmeng.pinduoduo.goods.entity.a.f fVar, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, boolean z) {
        if (com.android.efix.d.c(new Object[]{fVar, bVar, new Byte(z ? (byte) 1 : (byte) 0)}, this, f21368a, false, 23176).f1422a) {
            return;
        }
        this.t = bVar;
        this.u = fVar;
        y(bVar, z);
    }

    public void k(com.xunmeng.pinduoduo.goods.entity.a.f fVar, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        if (com.android.efix.d.c(new Object[]{fVar, bVar}, this, f21368a, false, 23185).f1422a) {
            return;
        }
        this.t = bVar;
        this.u = fVar;
        if (!x() && fVar != null) {
            String str = fVar.f15792a;
            if (!TextUtils.isEmpty(str) && str != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ImString.getString((int) R.string.app_sku_checkout_title) + fVar.f15792a);
                com.xunmeng.pinduoduo.checkout_core.widget.a.c I = new c.a().r(this.o).F(this).A((float) ScreenUtil.dip2px(13.0f)).t(r.b(fVar.b, -16777216)).u(r.b(fVar.c, -16777216)).v(r.b(fVar.d, -1)).w(r.b(fVar.e, -1)).x(r.b(fVar.f, -16777216)).y(r.b(fVar.g, -16777216)).B((float) ScreenUtil.dip2px(2.0f)).C((float) ScreenUtil.dip2px(4.0f)).D((float) ScreenUtil.dip2px(2.0f)).s(ScreenUtil.dip2px(17.0f)).I();
                EventTrackSafetyUtils.with(i().getContext()).pageElSn(7608777).appendSafely("details", fVar.f15792a).impr().track();
                spannableStringBuilder.setSpan(I, spannableStringBuilder.length() - l.m(str), spannableStringBuilder.length(), 33);
                this.o.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
                return;
            }
        }
        l.O(this.o, ImString.getString((int) R.string.app_sku_checkout_title));
    }

    public void l(boolean z) {
        int i = 0;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f21368a, false, 23198).f1422a) {
            return;
        }
        View view = this.p;
        if (!z) {
            i = 8;
        }
        l.T(view, i);
    }

    public void m(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f21368a, false, 23199).f1422a) {
            return;
        }
        l.T(i(), i);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        com.xunmeng.pinduoduo.goods.entity.a.f fVar;
        if (!com.android.efix.d.c(new Object[]{view}, this, f21368a, false, 23197).f1422a && (fVar = this.u) != null && !TextUtils.isEmpty(fVar.h)) {
            AlertDialogHelper.Builder build = AlertDialogHelper.build(view.getContext());
            build.content(this.u.h);
            build.showCloseBtn(true);
            build.confirm(ImString.getString((int) R.string.app_sku_checkout_known));
            build.show();
            EventTrackSafetyUtils.with(i().getContext()).pageElSn(7608777).appendSafely("details", this.u.f15792a).click().track();
        }
    }

    public e(View view, a.InterfaceC0863a interfaceC0863a, AppBarLayout appBarLayout, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.b bVar, com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.f fVar) {
        super(view, interfaceC0863a);
        this.t = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.b();
        this.w = com.xunmeng.pinduoduo.sku_checkout.i.a.bq();
        this.q = appBarLayout;
        this.r = bVar;
        this.s = fVar;
        this.t = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(AtomicBoolean atomicBoolean, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, AtomicBoolean atomicBoolean2, AtomicBoolean atomicBoolean3, AppBarLayout appBarLayout, int i) {
        Logger.logD("CheckoutTitleView", String.valueOf(i), "0");
        double max = Math.max(this.r.i().getHeight(), this.s.i().getHeight());
        Double.isNaN(max);
        if (Math.abs(i) > ((int) (max * 0.8d))) {
            if (atomicBoolean.get()) {
                this.o.setVisibility(8);
                l.T(this.p, 8);
                if (bVar.au("receive_method_none", 0) != 1) {
                    if (bVar.z == null) {
                        this.c.m(bVar.p, atomicBoolean2.get());
                    }
                    this.e.n(bVar.z, atomicBoolean2.get());
                    this.e.p();
                }
                atomicBoolean2.set(true);
                atomicBoolean.set(false);
                atomicBoolean3.set(true);
            }
        } else if (atomicBoolean3.get()) {
            this.c.m(null, false);
            this.e.n(null, false);
            if (!atomicBoolean2.get()) {
                this.o.setVisibility(0);
                l.T(this.p, 0);
            } else {
                this.p.setAlpha(0.0f);
                this.o.setAlpha(0.0f);
                l.T(this.p, 0);
                this.o.setVisibility(0);
                this.p.animate().alpha(1.0f).setDuration(this.v).setListener(null);
                this.o.animate().alpha(1.0f).setDuration(this.v).setListener(null);
            }
            this.s.p();
            atomicBoolean2.set(true);
            atomicBoolean3.set(false);
            atomicBoolean.set(true);
        }
    }
}
