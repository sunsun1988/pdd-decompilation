package com.xunmeng.pinduoduo.sku_checkout.checkout.components.b;

import android.app.Activity;
import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.checkout_core.data.CssVO;
import com.xunmeng.pinduoduo.checkout_core.data.address.AddressTipContent;
import com.xunmeng.pinduoduo.checkout_core.data.address.RichTextLabelVo;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.StyleTextEntity;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sku.n.s;
import com.xunmeng.pinduoduo.sku.n.v;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.a;
import com.xunmeng.pinduoduo.sku_checkout.i.b;
import com.xunmeng.pinduoduo.ui.widget.rich.RichTextUtil;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.r;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends com.xunmeng.pinduoduo.sku_checkout.checkout.components.a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21259a;
    private ViewGroup A;
    private boolean B;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a C;
    private boolean D;
    private int E;
    private final boolean F;
    private int G;
    private final boolean H;
    private final boolean I;
    private TextView J;
    public a b;
    private ViewGroup t;
    private ViewGroup u;
    private TextView v;
    private TextView w;
    private LinearLayout x;
    private ViewStub y;
    private View z;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void bM();

        void bN(String str);

        void bO(JSONObject jSONObject, String str);

        void bP(String str, String str2);

        void bQ(String str);
    }

    private void K(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a aVar, boolean z) {
        if (com.android.efix.d.c(new Object[]{aVar, new Byte(z ? (byte) 1 : (byte) 0)}, this, f21259a, false, 12774).f1422a) {
            return;
        }
        this.C = aVar;
        if (aVar == null) {
            this.G = 0;
            l.T(i(), 8);
            return;
        }
        if (!this.F && !this.I) {
            if (this.H) {
                this.u.setPadding(0, ScreenUtil.dip2px(5.0f), 0, ScreenUtil.dip2px(11.0f));
            } else {
                this.u.setPadding(0, ScreenUtil.dip2px(9.0f), 0, ScreenUtil.dip2px(11.0f));
            }
        }
        if (!this.D) {
            this.D = true;
            EventTrackSafetyUtils.with(i().getContext()).pageElSn(4259115).impr().track();
        }
        this.B = aVar.e;
        if (!this.I) {
            if (z) {
                i().setAlpha(0.0f);
                l.T(i(), 0);
                i().animate().alpha(1.0f).setDuration(this.E).setListener(null);
            } else {
                l.T(i(), 0);
            }
        }
        if (aVar.b) {
            O();
        } else if (aVar.x()) {
            R(aVar);
        } else {
            V();
        }
        L(aVar.t);
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.bN() && !this.F) {
            if (aVar.v == 1) {
                if (this.I) {
                    c(1.0f);
                } else if (aVar.b) {
                    n(35);
                } else if (aVar.x()) {
                    n(32);
                } else {
                    n(35);
                }
            } else if (!this.I) {
                n(-1);
            } else if (!this.H) {
                c(0.0f);
            }
        }
    }

    private void L(final com.xunmeng.pinduoduo.checkout_core.data.address.b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, f21259a, false, 12776).f1422a) {
            return;
        }
        Logger.logI("CheckoutAddressView", "showTipAddress,addressTipVo:" + bVar, "0");
        if (this.A == null) {
            return;
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.v() && bVar != null) {
            EventTrackSafetyUtils.with(i().getContext()).pageElSn(7802109).impr().track();
            s.b().putInt("ADDRESS_TIP_LIMIT_KEY", s.b().getInt("ADDRESS_TIP_LIMIT_KEY", 0) + 1);
            int b = r.b(bVar.f13172a, -1311511);
            TextView textView = (TextView) this.A.findViewById(R.id.pdd_res_0x7f0916c6);
            ImageView imageView = (ImageView) this.A.findViewById(R.id.pdd_res_0x7f091651);
            TextView textView2 = (TextView) this.A.findViewById(R.id.pdd_res_0x7f0916c7);
            IconSVGView iconSVGView = (IconSVGView) this.A.findViewById(R.id.pdd_res_0x7f0915e9);
            this.A.setBackgroundColor(b);
            this.A.setVisibility(0);
            if (bVar.d != null && p.g(bVar.d)) {
                l.U(imageView, 0);
            } else {
                l.U(imageView, 8);
            }
            if (textView != null) {
                l.O(textView, k(bVar.g()));
            }
            GlideUtils.with(imageView.getContext()).fitCenter().imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load("https://commimg.pddpic.com/upload/common/conso/5e4ab439-7185-43d3-8441-bbf1b308596c.png").into(imageView);
            this.A.findViewById(R.id.pdd_res_0x7f091652).setOnClickListener(new View.OnClickListener(this, bVar) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.c

                /* renamed from: a  reason: collision with root package name */
                private final b f21260a;
                private final com.xunmeng.pinduoduo.checkout_core.data.address.b b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f21260a.s(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21260a = this;
                    this.b = bVar;
                }
            });
            N(textView, textView2, iconSVGView, bVar.i());
            if (textView2 != null) {
                l.O(textView2, k(bVar.h()));
            }
            this.A.setOnClickListener(new View.OnClickListener(this, bVar) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.d

                /* renamed from: a  reason: collision with root package name */
                private final b f21261a;
                private final com.xunmeng.pinduoduo.checkout_core.data.address.b b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f21261a.r(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21261a = this;
                    this.b = bVar;
                }
            });
            return;
        }
        ViewGroup viewGroup = this.A;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    private void M(com.xunmeng.pinduoduo.checkout_core.data.address.b bVar) {
        if (!com.android.efix.d.c(new Object[]{bVar}, this, f21259a, false, 12781).f1422a && bVar != null && bVar.f != null) {
            Context context = i().getContext();
            if (context instanceof Activity) {
                try {
                    j.w().b("address_consolidated_shipment_statement_view.html?lego_minversion=5.75.0&lego_ssr_api=/api/pdd_order_v2/get_config/address_consolidated_shipment_statement_view&lego_type=v8&rp=0").c("address_consolidated_shipment_statement_view").f(bVar.f.getAsJsonObject().get("conso_desc_page_text").getAsJsonObject()).l().k(true).A((Activity) context);
                } catch (Exception e) {
                    Logger.e("CheckoutAddressView", e);
                }
            }
        }
    }

    private void N(TextView textView, TextView textView2, IconSVGView iconSVGView, boolean z) {
        if (!com.android.efix.d.c(new Object[]{textView, textView2, iconSVGView, new Byte(z ? (byte) 1 : (byte) 0)}, this, f21259a, false, 12783).f1422a && z) {
            if (textView2 != null) {
                textView2.setTextSize(1, 12.0f);
            }
            if (iconSVGView != null) {
                iconSVGView.setTextColor(-15028967);
            }
            b.a c = new com.xunmeng.pinduoduo.sku_checkout.i.b((ConstraintLayout) this.A).c();
            c.b(R.id.pdd_res_0x7f0916c5, 2).b(R.id.pdd_res_0x7f0916c5, 3).b(R.id.pdd_res_0x7f0916c5, 4).b(R.id.pdd_res_0x7f0916c7, 2).b(R.id.pdd_res_0x7f0916c7, 3).b(R.id.pdd_res_0x7f0916c7, 4);
            c.g(R.id.pdd_res_0x7f0916c5, 0).k(R.id.pdd_res_0x7f0916c5, R.id.pdd_res_0x7f0916c7);
            c.h(R.id.pdd_res_0x7f0916c7, R.id.pdd_res_0x7f0916c5).j(R.id.pdd_res_0x7f0916c7, 0).d(R.id.pdd_res_0x7f0916c7, ScreenUtil.dip2px(6.0f)).m();
        }
    }

    private void O() {
        if (com.android.efix.d.c(new Object[0], this, f21259a, false, 12788).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Wr", "0");
        ViewGroup viewGroup = this.u;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ViewGroup viewGroup2 = this.t;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        P();
        View view = this.z;
        if (view != null) {
            l.T(view, 0);
        }
    }

    private void P() {
        ViewStub viewStub;
        if (!com.android.efix.d.c(new Object[0], this, f21259a, false, 12789).f1422a && (viewStub = this.y) != null && viewStub.getParent() != null) {
            View findViewById = this.y.inflate().findViewById(R.id.pdd_res_0x7f090ca8);
            this.z = findViewById;
            if (this.H && this.I && findViewById != null) {
                this.G = ScreenUtil.dip2px(35.0f);
                TextView textView = (TextView) this.z.findViewById(R.id.pdd_res_0x7f0918ab);
                if (textView != null) {
                    textView.setTextSize(1, 13.0f);
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
                    layoutParams.leftMargin = ScreenUtil.dip2px(10.0f);
                    textView.setLayoutParams(layoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = this.z.getLayoutParams();
                layoutParams2.height = this.G;
                this.z.setLayoutParams(layoutParams2);
            }
            this.z.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.e

                /* renamed from: a  reason: collision with root package name */
                private final b f21262a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f21262a.q(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21262a = this;
                }
            });
        }
    }

    private void Q(boolean z) {
        TextView textView;
        int i = 0;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f21259a, false, 12791).f1422a && (textView = this.J) != null) {
            if (!z) {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    private void R(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a aVar) {
        View view;
        if (com.android.efix.d.c(new Object[]{aVar}, this, f21259a, false, 12793).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074WS", "0");
        U();
        ViewGroup viewGroup = this.u;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        ViewGroup viewGroup2 = this.t;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        ViewStub viewStub = this.y;
        if (viewStub != null && viewStub.getParent() == null && (view = this.z) != null) {
            l.T(view, 8);
        }
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(aVar.i)) {
            sb.append(aVar.y());
        }
        if (!this.F && !this.I) {
            if (!TextUtils.isEmpty(aVar.n)) {
                if (!TextUtils.isEmpty(sb)) {
                    sb.append("，");
                }
                sb.append(aVar.n);
            }
            if (!TextUtils.isEmpty(aVar.h)) {
                if (!TextUtils.isEmpty(sb)) {
                    sb.append("，");
                }
                sb.append(aVar.h);
            }
            if (!TextUtils.isEmpty(aVar.q)) {
                if (!TextUtils.isEmpty(sb)) {
                    sb.append("，");
                }
                sb.append(aVar.q);
            }
        } else {
            if (!TextUtils.isEmpty(aVar.n)) {
                if (!TextUtils.isEmpty(sb)) {
                    if (this.F) {
                        sb.append(" ");
                    } else {
                        sb.append("，");
                    }
                }
                sb.append(aVar.n);
            }
            if (!TextUtils.isEmpty(aVar.r)) {
                if (!TextUtils.isEmpty(sb)) {
                    sb.append("，");
                }
                sb.append(aVar.r);
            }
        }
        if (!TextUtils.isEmpty(sb)) {
            this.v.setVisibility(0);
            l.O(this.v, sb);
        } else {
            this.v.setVisibility(8);
        }
        if (!this.F && !this.I) {
            if (!TextUtils.isEmpty(aVar.r)) {
                this.w.setVisibility(0);
                l.O(this.w, aVar.r);
            } else {
                this.w.setVisibility(8);
            }
            this.x.removeAllViews();
            List<RichTextLabelVo.a> F = aVar.F();
            if (F != null && !F.isEmpty()) {
                S(F);
            } else {
                T(aVar);
            }
        }
        if (!this.F && !this.I && this.J != null) {
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.ci() && aVar.G() != null && !aVar.G().isEmpty()) {
                Q(true);
                SpannableStringBuilder e = v.e(aVar.G(), -1, this.J, false);
                l.O(this.J, e);
                if (this.J.getContext() != null && e != null) {
                    EventTrackSafetyUtils.with(this.J.getContext()).pageElSn(8784699).appendSafely("delivery_desc", e.toString()).appendSafely("style", aVar.w).impr().track();
                    return;
                }
                return;
            }
            Q(false);
        }
    }

    private void S(List<RichTextLabelVo.a> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f21259a, false, 12796).f1422a) {
            return;
        }
        this.x.setVisibility(0);
        for (int i = 0; i < l.u(list); i++) {
            RichTextLabelVo.a aVar = (RichTextLabelVo.a) l.y(list, i);
            if (aVar != null && aVar.b != null) {
                TextView textView = new TextView(i().getContext());
                textView.setMaxLines(2);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                l.O(textView, v.e(aVar.b, -16777216, textView, true));
                if (i != 0) {
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.topMargin = ScreenUtil.dip2px(2.0f);
                    textView.setLayoutParams(layoutParams);
                }
                this.x.addView(textView);
            }
        }
    }

    private void T(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, f21259a, false, 12798).f1422a) {
            return;
        }
        List<com.xunmeng.pinduoduo.checkout_core.data.c.a> z = aVar.z();
        if (z != null && !z.isEmpty()) {
            this.x.setVisibility(0);
            for (int i = 0; i < l.u(z); i++) {
                com.xunmeng.pinduoduo.checkout_core.data.c.a aVar2 = (com.xunmeng.pinduoduo.checkout_core.data.c.a) l.y(z, i);
                if (aVar2 != null && !TextUtils.isEmpty(aVar2.b)) {
                    TextView textView = new TextView(i().getContext());
                    l.O(textView, aVar2.b);
                    CssVO cssVO = aVar2.c;
                    if (cssVO != null && cssVO.getFontSize() > 0) {
                        textView.setTextSize(1, cssVO.getFontSize());
                    } else {
                        textView.setTextSize(1, 12.0f);
                    }
                    if (cssVO != null && !TextUtils.isEmpty(cssVO.getFontColor())) {
                        textView.setTextColor(com.xunmeng.pinduoduo.app_base_ui.helper.b.a(i().getContext(), cssVO.getFontColor(), R.color.pdd_res_0x7f060362));
                    } else {
                        textView.setTextColor(NewBaseApplication.getContext().getResources().getColor(R.color.pdd_res_0x7f060362));
                    }
                    textView.setMaxLines(2);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    if (i != 0) {
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams.topMargin = ScreenUtil.dip2px(2.0f);
                        textView.setLayoutParams(layoutParams);
                    }
                    this.x.addView(textView);
                }
            }
            return;
        }
        this.x.setVisibility(8);
    }

    private void U() {
        if (com.android.efix.d.c(new Object[0], this, f21259a, false, 12801).f1422a) {
            return;
        }
        this.v = (TextView) this.u.findViewById(R.id.pdd_res_0x7f0916c0);
        this.J = (TextView) this.u.findViewById(R.id.pdd_res_0x7f0916c2);
        if (this.H && this.I) {
            this.G = ScreenUtil.dip2px(32.0f);
            this.v.setTextSize(1, 13.0f);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.v.getLayoutParams();
            layoutParams.leftMargin = ScreenUtil.dip2px(4.0f);
            this.v.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = this.u.getLayoutParams();
            layoutParams2.height = this.G;
            this.u.setLayoutParams(layoutParams2);
            IconSVGView iconSVGView = (IconSVGView) this.u.findViewById(R.id.pdd_res_0x7f0908cd);
            if (iconSVGView != null) {
                iconSVGView.setFontSize(ScreenUtil.dip2px(15.0f));
            }
        }
        if (!this.F && !this.I) {
            this.w = (TextView) this.u.findViewById(R.id.pdd_res_0x7f0916bd);
            this.x = (LinearLayout) this.u.findViewById(R.id.pdd_res_0x7f090ead);
        }
        this.u.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.f

            /* renamed from: a  reason: collision with root package name */
            private final b f21263a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f21263a.p(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21263a = this;
            }
        });
    }

    private void V() {
        View view;
        if (com.android.efix.d.c(new Object[0], this, f21259a, false, 12802).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074X0", "0");
        W();
        this.t.setVisibility(0);
        this.u.setVisibility(8);
        ViewStub viewStub = this.y;
        if (viewStub != null && viewStub.getParent() == null && (view = this.z) != null) {
            l.T(view, 8);
        }
    }

    private void W() {
        if (com.android.efix.d.c(new Object[0], this, f21259a, false, 12804).f1422a) {
            return;
        }
        if (this.H && this.I) {
            this.G = ScreenUtil.dip2px(35.0f);
            TextView textView = (TextView) this.t.findViewById(R.id.pdd_res_0x7f0916b5);
            textView.setTextSize(1, 13.0f);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
            layoutParams.leftMargin = ScreenUtil.dip2px(10.0f);
            textView.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = this.t.getLayoutParams();
            layoutParams2.height = this.G;
            this.t.setLayoutParams(layoutParams2);
        }
        this.t.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.g

            /* renamed from: a  reason: collision with root package name */
            private final b f21264a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f21264a.o(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21264a = this;
            }
        });
    }

    public void c(float f) {
        if (com.android.efix.d.c(new Object[]{new Float(f)}, this, f21259a, false, 12771).f1422a) {
            return;
        }
        i().setAlpha(f);
        if (this.I) {
            if (f <= 0.05d) {
                l.T(i(), 8);
            } else {
                l.T(i(), 0);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.a
    public void d(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f21259a, false, 12770).f1422a) {
            return;
        }
        this.u = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f091df2);
        this.t = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f091df1);
        this.y = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e88);
        this.A = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f091e89);
        this.E = view.getResources().getInteger(17694721);
    }

    public int e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21259a, false, 12773);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.I) {
            return this.G;
        }
        if (i().getVisibility() != 8) {
            this.G = i().getHeight();
        }
        return this.G;
    }

    public String j(com.xunmeng.pinduoduo.checkout_core.data.address.b bVar) {
        JsonElement jsonElement;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, this, f21259a, false, 12779);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (bVar == null || (jsonElement = bVar.c) == null || !jsonElement.isJsonObject() || !jsonElement.getAsJsonObject().has("country_id")) {
            return null;
        }
        return jsonElement.getAsJsonObject().get("country_id").getAsString();
    }

    public SpannableStringBuilder k(List<AddressTipContent> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f21259a, false, 12785);
        if (c.f1422a) {
            return (SpannableStringBuilder) c.b;
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            AddressTipContent addressTipContent = (AddressTipContent) V.next();
            if (addressTipContent != null) {
                StyleTextEntity styleTextEntity = new StyleTextEntity();
                styleTextEntity.setTxt(addressTipContent.getContent());
                CssVO cssVO = addressTipContent.getCssVO();
                if (cssVO != null) {
                    styleTextEntity.setColor(cssVO.getFontColor());
                    styleTextEntity.setFont(cssVO.getFontSize());
                }
                arrayList.add(styleTextEntity);
            }
        }
        return RichTextUtil.getStyleTextFromNet(arrayList);
    }

    public boolean l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21259a, false, 12806);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (i().getAlpha() == 0.0f || i().getAlpha() == 1.0f) ? false : true;
    }

    public void m(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a aVar, boolean z) {
        if (com.android.efix.d.c(new Object[]{aVar, new Byte(z ? (byte) 1 : (byte) 0)}, this, f21259a, false, 12808).f1422a) {
            return;
        }
        K(aVar, z);
    }

    public void n(int i) {
        ViewGroup.LayoutParams layoutParams;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f21259a, false, 12810).f1422a || (layoutParams = i().getLayoutParams()) == null) {
            return;
        }
        if (i > 0) {
            layoutParams.height = ScreenUtil.dip2px(i);
        } else {
            layoutParams.height = -2;
        }
        i().setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(View view) {
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutAddressView", "用户点击地址栏（当前地址栏为新增地址样式）");
        if (h()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Xm", "0");
            return;
        }
        a aVar = this.b;
        if (aVar != null) {
            aVar.bN(com.pushsdk.a.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(View view) {
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutAddressView", "用户点击地址栏（当前地址栏为送礼样式）");
        if (h()) {
            com.xunmeng.pinduoduo.checkout_core.a.e.a("address-select");
        } else if (this.B && this.b != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074XO", "0");
            this.b.bQ(ImString.getString((int) R.string.app_sku_checkout_address_can_not_change));
        } else {
            a aVar = this.b;
            if (aVar != null) {
                aVar.bM();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(com.xunmeng.pinduoduo.checkout_core.data.address.b bVar, View view) {
        String str;
        if (this.b != null) {
            com.xunmeng.pinduoduo.checkout_core.data.address.a aVar = bVar.e;
            if (aVar != null) {
                str = aVar.b;
                if (!TextUtils.isEmpty(aVar.c) && !TextUtils.isEmpty(aVar.d) && l.R("USE_ALREADY_ADDRESS", aVar.f13171a)) {
                    this.b.bP(aVar.c, aVar.d);
                    if (!TextUtils.isEmpty(str)) {
                        this.b.bQ(str);
                        return;
                    }
                    return;
                }
            } else {
                str = com.pushsdk.a.d;
            }
            if (!TextUtils.isEmpty(j(bVar))) {
                this.b.bO(JSONFormatUtils.jsonElementToJSONObject(bVar.c), str);
            } else {
                this.b.bN(str);
            }
            EventTrackSafetyUtils.with(i().getContext()).pageElSn(7802109).click().track();
        }
    }

    public b(View view, a.InterfaceC0863a interfaceC0863a, boolean z, boolean z2) {
        super(view, interfaceC0863a);
        this.G = 0;
        this.H = com.xunmeng.pinduoduo.sku_checkout.i.a.bq();
        this.F = z;
        this.I = z2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(View view) {
        if (aa.a()) {
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutAddressView", "用户点击地址栏（当前地址栏为普通地址样式）");
        if (h()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Xv", "0");
        } else if (this.B && this.b != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Xw", "0");
            this.b.bQ(ImString.getString((int) R.string.app_sku_checkout_address_can_not_change));
        } else if (this.b != null) {
            EventTrackSafetyUtils.with(i().getContext()).pageElSn(4259115).click().track();
            this.b.bM();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(com.xunmeng.pinduoduo.checkout_core.data.address.b bVar, View view) {
        M(bVar);
    }
}
