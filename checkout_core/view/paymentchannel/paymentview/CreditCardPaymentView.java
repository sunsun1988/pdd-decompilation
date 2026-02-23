package com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.graphics.Rect;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.adapter_sdk.BotLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.checkout_core.data.pay.d;
import com.xunmeng.pinduoduo.checkout_core.startforresult.OnResultFragment;
import com.xunmeng.pinduoduo.checkout_core.startforresult.a;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.pay_core.common.PayMethod;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CreditCardPaymentView extends n implements a.InterfaceC0568a {
    private RecyclerView U;
    private a V;
    private View W;
    private View X;
    private View Y;
    private ImageView Z;

    /* renamed from: a  reason: collision with root package name */
    public final int f13216a;
    private TextView aa;
    private TextView ab;
    private com.xunmeng.pinduoduo.checkout_core.data.pay.d ac;
    private List<d.a> ad;
    private d.a ae;
    private boolean af;
    public final int c;
    public int d;
    public long e;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface OnInstallmentSelectedListener {
        void onSelected(int i);
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class a extends RecyclerView.Adapter {

        /* renamed from: a  reason: collision with root package name */
        public List<d.a> f13221a;
        public OnInstallmentSelectedListener d;
        private d.a k;
        public int b = 0;
        private boolean j = false;
        public int c = -1;
        private boolean l = false;

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.CreditCardPaymentView$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class C0570a extends RecyclerView.ViewHolder {

            /* renamed from: a  reason: collision with root package name */
            TextView f13222a;
            TextView b;
            TextView c;
            View d;

            public C0570a(View view) {
                super(view);
                this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f09181c);
                this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f0917f4);
                this.f13222a = (TextView) view.findViewById(R.id.pdd_res_0x7f091a94);
                this.d = view.findViewById(R.id.pdd_res_0x7f0905d6);
                if (CreditCardPaymentView.this.L) {
                    this.b.setTextSize(1, 16.0f);
                    this.c.setTextSize(1, 16.0f);
                    ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
                    if (layoutParams instanceof LinearLayout.LayoutParams) {
                        ((LinearLayout.LayoutParams) layoutParams).topMargin = ScreenUtil.dip2px(3.0f);
                        this.c.setLayoutParams(layoutParams);
                    }
                }
            }

            public void f(d.a aVar, final int i, boolean z) {
                boolean z2;
                boolean z3;
                int dip2px;
                ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
                if (layoutParams != null) {
                    if (CreditCardPaymentView.this.l()) {
                        dip2px = ScreenUtil.dip2px(58.0f);
                        com.xunmeng.pinduoduo.aop_defensor.l.T(this.d, 0);
                    } else {
                        if (CreditCardPaymentView.this.K) {
                            dip2px = ScreenUtil.dip2px(56.0f);
                        } else {
                            dip2px = ScreenUtil.dip2px(40.0f);
                        }
                        com.xunmeng.pinduoduo.aop_defensor.l.T(this.d, 8);
                    }
                    if (layoutParams.height != dip2px) {
                        layoutParams.height = dip2px;
                        this.itemView.setLayoutParams(layoutParams);
                    }
                }
                final boolean i2 = a.this.i();
                boolean f = CreditCardPaymentView.this.f();
                a aVar2 = a.this;
                if (!i2 ? aVar2.b == i : aVar2.c == i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                View view = this.itemView;
                if (z && z2 && !f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                view.setSelected(z3);
                if (CreditCardPaymentView.this.K) {
                    TextView textView = this.b;
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView, aVar.f13194a + "期\n" + aVar.b);
                } else {
                    TextView textView2 = this.b;
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, aVar.f13194a + "期 " + aVar.b);
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, com.xunmeng.pinduoduo.aop_defensor.h.h(ImString.getStringForAop(CreditCardPaymentView.this.s().getContext(), R.string.app_checkout_core_huabei_installment_cost), aVar.c));
                String str = aVar.e;
                if (!TextUtils.isEmpty(str) && !CreditCardPaymentView.this.L) {
                    this.f13222a.setVisibility(0);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.f13222a, str);
                } else {
                    this.f13222a.setVisibility(8);
                }
                this.f13222a.setEnabled(true);
                if (z && z2 && !f) {
                    this.b.setTextColor(CreditCardPaymentView.this.s().getContext().getResources().getColor(R.color.pdd_res_0x7f0600cb));
                    this.c.setTextColor(CreditCardPaymentView.this.s().getContext().getResources().getColor(R.color.pdd_res_0x7f0600cb));
                    this.f13222a.setSelected(true);
                } else if (i2) {
                    if (z2) {
                        this.b.setTextColor(CreditCardPaymentView.this.s().getContext().getResources().getColor(R.color.pdd_res_0x7f0600ce));
                        this.c.setTextColor(CreditCardPaymentView.this.s().getContext().getResources().getColor(R.color.pdd_res_0x7f0600ce));
                        this.f13222a.setSelected(false);
                    } else {
                        this.b.setTextColor(CreditCardPaymentView.this.s().getContext().getResources().getColor(R.color.pdd_res_0x7f0600cf));
                        this.c.setTextColor(CreditCardPaymentView.this.s().getContext().getResources().getColor(R.color.pdd_res_0x7f0600cf));
                        this.f13222a.setEnabled(false);
                    }
                } else {
                    this.b.setTextColor(CreditCardPaymentView.this.s().getContext().getResources().getColor(R.color.pdd_res_0x7f0600ce));
                    this.c.setTextColor(CreditCardPaymentView.this.s().getContext().getResources().getColor(R.color.pdd_res_0x7f0600ce));
                    this.f13222a.setSelected(false);
                }
                this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.CreditCardPaymentView.a.a.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (CreditCardPaymentView.this.f()) {
                            CreditCardPaymentView.this.g(true);
                        } else if (!CreditCardPaymentView.this.r() && !CreditCardPaymentView.this.q()) {
                            if (i2 && i != a.this.c) {
                                com.xunmeng.pinduoduo.checkout_core.a.c.a(CreditCardPaymentView.this.p().getPageActivity(), ImString.getStringForAop(CreditCardPaymentView.this.E.getContext(), R.string.app_checkout_core_pay_term_is_locked));
                                if (a.this.d != null) {
                                    a.this.d.onSelected(a.this.c);
                                    return;
                                }
                                return;
                            }
                            a.this.b = i;
                            a.this.notifyDataSetChanged();
                            if (a.this.d != null) {
                                a.this.d.onSelected(i);
                            }
                        }
                    }
                });
            }
        }

        public a(List<d.a> list, d.a aVar) {
            this.f13221a = list;
            g(aVar);
        }

        public void f(d.a aVar) {
            this.k = aVar;
            int o = CreditCardPaymentView.this.o(aVar);
            if (o < 0) {
                o = -1;
            }
            this.c = o;
        }

        public int g(d.a aVar) {
            int max = Math.max(CreditCardPaymentView.this.o(aVar), 0);
            this.b = max;
            return max;
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public int getItemCount() {
            List<d.a> list = this.f13221a;
            if (list != null) {
                return com.xunmeng.pinduoduo.aop_defensor.l.u(list);
            }
            return 0;
        }

        public void h(boolean z) {
            if (this.j != z) {
                this.j = z;
                notifyDataSetChanged();
            }
        }

        public boolean i() {
            if (this.k != null) {
                return true;
            }
            return false;
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            if (viewHolder instanceof C0570a) {
                ((C0570a) viewHolder).f((d.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f13221a, i), i, this.j);
            }
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            List<d.a> list = this.f13221a;
            if (list != null && !list.isEmpty()) {
                return new C0570a(CreditCardPaymentView.this.x.n().inflate(R.layout.pdd_res_0x7f0c0169, viewGroup, false));
            }
            return com.xunmeng.pinduoduo.checkout_core.view.a.a.a();
        }
    }

    private void al(TextView textView, int i, int i2) {
        textView.setTextSize(1, i);
        textView.setTextColor(i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(View view) {
        g(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u(View view) {
        g(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v(View view) {
        g(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void w(View view) {
        g(true);
    }

    private void ag() {
        this.W = this.E.findViewById(R.id.pdd_res_0x7f090cb9);
        this.X = this.E.findViewById(R.id.pdd_res_0x7f090545);
        this.Y = this.E.findViewById(R.id.pdd_res_0x7f090546);
        this.U = (RecyclerView) this.E.findViewById(R.id.pdd_res_0x7f09132d);
        this.Z = (ImageView) this.E.findViewById(R.id.pdd_res_0x7f0909e0);
        this.aa = (TextView) this.E.findViewById(R.id.pdd_res_0x7f09173f);
        this.ab = (TextView) this.E.findViewById(R.id.pdd_res_0x7f091b2f);
        if (this.L) {
            ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                layoutParams.height = ScreenUtil.dip2px(42.0f);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.topMargin = ScreenUtil.dip2px(2.0f);
                layoutParams2.bottomMargin = ScreenUtil.dip2px(-8.0f);
                this.X.setLayoutParams(layoutParams);
                this.aa.setTextSize(1, 16.0f);
                this.ab.setTextSize(1, 16.0f);
            }
        }
        com.xunmeng.pinduoduo.checkout_core.a.d.a(this.ab, -6513508, -10987173);
        this.V = new a(this.ad, this.ae);
        ah();
        this.U.setAdapter(this.V);
        this.U.setLayoutManager(new GridLayoutManager(this.x.c.getContext(), this.d));
        this.U.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.CreditCardPaymentView.1
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                int i;
                int i2;
                if (recyclerView.getAdapter() == null) {
                    return;
                }
                int viewLayoutPosition = ((RecyclerView.LayoutParams) view.getLayoutParams()).getViewLayoutPosition();
                if (viewLayoutPosition % CreditCardPaymentView.this.d == 0) {
                    i = 0;
                } else {
                    i = CreditCardPaymentView.this.c;
                }
                if ((viewLayoutPosition + 1) % CreditCardPaymentView.this.d == 0) {
                    i2 = CreditCardPaymentView.this.f13216a;
                } else {
                    i2 = CreditCardPaymentView.this.c;
                }
                rect.set(i, 0, i2, 0);
            }
        });
        this.V.d = new OnInstallmentSelectedListener() { // from class: com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.CreditCardPaymentView.2
            @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.CreditCardPaymentView.OnInstallmentSelectedListener
            public void onSelected(int i) {
                CreditCardPaymentView.this.n(i);
                CreditCardPaymentView.this.x.A(CreditCardPaymentView.this.y);
            }
        };
    }

    private void ah() {
        List<d.a> list = this.ad;
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.ad);
            while (V.hasNext()) {
                if (!TextUtils.isEmpty(((d.a) V.next()).e)) {
                    this.M = true;
                    return;
                }
            }
            return;
        }
        this.M = false;
    }

    private void ai() {
        List<d.a> list = this.ad;
        if (list != null && !list.isEmpty()) {
            d.a aVar = (d.a) this.z.getExtra("key_selected_installment");
            this.ae = aVar;
            boolean z = false;
            if (aVar == null || o(aVar) < 0) {
                z = true;
            }
            if (z) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.ad);
                while (V.hasNext()) {
                    d.a aVar2 = (d.a) V.next();
                    if (aVar2.d) {
                        this.ae = aVar2;
                        this.z.putExtra("key_selected_installment", this.ae);
                        return;
                    }
                }
            }
        }
    }

    private void aj() {
        d.b bVar;
        int i;
        com.xunmeng.pinduoduo.checkout_core.data.pay.d dVar = this.ac;
        if (dVar == null || (bVar = dVar.c) == null) {
            return;
        }
        if (bVar.f13195a) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.aa, bVar.b);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ab, ImString.getStringForAop(s().getContext(), R.string.app_checkout_core_add_credit_card));
            if (!this.L) {
                al(this.aa, 15, -10987173);
                al(this.ab, 14, -10987173);
                ak(39);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.Z, 8);
            this.X.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.d

                /* renamed from: a  reason: collision with root package name */
                private final CreditCardPaymentView f13227a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f13227a.w(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13227a = this;
                }
            });
            this.Y.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.e

                /* renamed from: a  reason: collision with root package name */
                private final CreditCardPaymentView f13228a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f13228a.v(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13228a = this;
                }
            });
        } else {
            if (!TextUtils.isEmpty(bVar.e)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.aa, bVar.c + "信用卡(" + bVar.e + ")");
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.aa, bVar.c);
            }
            if (!this.L) {
                al(this.aa, 13, -15395562);
                al(this.ab, 13, -6513508);
                ak(33);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ab, ImString.getStringForAop(s().getContext(), R.string.app_checkout_core_change_credit_card));
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.Z, 0);
            GlideUtils.with(s().getContext()).load(bVar.f).build().into(this.Z);
            this.X.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.f

                /* renamed from: a  reason: collision with root package name */
                private final CreditCardPaymentView f13229a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f13229a.u(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13229a = this;
                }
            });
            this.Y.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.g

                /* renamed from: a  reason: collision with root package name */
                private final CreditCardPaymentView f13230a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f13230a.t(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f13230a = this;
                }
            });
        }
        if (bVar.f13195a) {
            i = 5882150;
        } else {
            i = 5882151;
        }
        EventTrackSafetyUtils.trackEvent(this.E.getContext(), EventWrapper.wrap(EventStat.Op.IMPR), NewEventTrackerUtils.getPageMap(i));
    }

    private void ak(int i) {
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            layoutParams.height = ScreenUtil.dip2px(i);
            this.X.setLayoutParams(layoutParams);
        }
    }

    private boolean am() {
        return this.y.l;
    }

    private int an() {
        int i;
        int i2;
        if (this.L) {
            i = 48;
        } else if (f()) {
            i = 45;
        } else {
            i = 39;
        }
        int itemCount = this.V.getItemCount();
        int i3 = this.d;
        int i4 = ((itemCount + i3) - 1) / i3;
        if (l()) {
            return ScreenUtil.dip2px(i + (i4 * 68));
        }
        if (this.K) {
            i2 = 66;
        } else {
            i2 = 50;
        }
        return ScreenUtil.dip2px(i + (i2 * i4));
    }

    private void ao(boolean z) {
        int height;
        int an;
        a aVar = this.V;
        if (aVar == null || aVar.getItemCount() == 0 || this.B || this.af || (height = this.W.getHeight()) == (an = an())) {
            return;
        }
        if (z) {
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setDuration(200L);
            valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimator.setValues(PropertyValuesHolder.ofInt("height", height, an));
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.CreditCardPaymentView.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    CreditCardPaymentView.this.m(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) valueAnimator2.getAnimatedValue("height")));
                }
            });
            valueAnimator.start();
            return;
        }
        m(an);
    }

    private void ap() {
        int height = this.W.getHeight();
        if (height == 0) {
            return;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(200L);
        valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator.setValues(PropertyValuesHolder.ofInt("height", height, 0));
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.CreditCardPaymentView.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                CreditCardPaymentView.this.m(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) valueAnimator2.getAnimatedValue("height")));
            }
        });
        valueAnimator.start();
    }

    private void aq(boolean z) {
        this.x.j = z;
    }

    private boolean ar() {
        return this.x.j;
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.startforresult.a.InterfaceC0568a
    public void b(int i, int i2, Intent intent) {
        BotLog.i("CreditCardPaymentView", "[onActivityResult] requestCode:" + i + " resultCode:" + i2 + " intent:" + intent);
        if (i == 10000 && i2 == -1 && intent != null) {
            this.x.C(com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "extra_is_added_card", false), com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "extra_selected_card_id"));
        }
    }

    public boolean f() {
        d.b bVar = (d.b) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ac).h(c.f13226a).j(null);
        if (bVar != null) {
            return bVar.f13195a;
        }
        return false;
    }

    public void g(boolean z) {
        int i;
        JSONObject jSONObject;
        JsonElement jsonElement;
        if (this.V.i()) {
            com.xunmeng.pinduoduo.checkout_core.a.c.a(p().getPageActivity(), ImString.getStringForAop(this.E.getContext(), R.string.app_checkout_core_pay_term_is_locked));
            return;
        }
        if (z) {
            i = 5882150;
        } else {
            i = 5882151;
        }
        EventTrackSafetyUtils.trackEvent(this.E.getContext(), EventWrapper.wrap(EventStat.Op.CLICK), NewEventTrackerUtils.getPageMap(i));
        if (this.x.h != null && !PayMethod.isAlternativeType(this.x.h.type, 14)) {
            this.x.x(this.y);
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            com.xunmeng.pinduoduo.checkout_core.data.pay.d dVar = this.ac;
            if (dVar != null && (jsonElement = dVar.b) != null && !jsonElement.isJsonNull()) {
                jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(jsonElement.toString());
            } else {
                jSONObject = null;
            }
            jSONObject2.put("amount", this.e);
            d.b bVar = (d.b) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ac).h(h.f13231a).j(null);
            if (!z && bVar != null) {
                jSONObject2.put("selected_bind_id", bVar.d);
            } else {
                jSONObject2.put("selected_bind_id", com.pushsdk.a.d);
            }
            jSONObject2.put("extra", jSONObject);
            jSONObject2.put("activity_style_", "1");
        } catch (JSONException e) {
            BotLog.e("CreditCardPaymentView", e);
        }
        OnResultFragment a2 = com.xunmeng.pinduoduo.checkout_core.startforresult.a.a(com.xunmeng.pinduoduo.checkout_core.a.d.b(this.E.getContext()));
        if (a2 == null) {
            BotLog.e("CreditCardPaymentView", "onResultFragment is null");
            return;
        }
        a2.a(10000, this);
        RouterService.getInstance().builder(this.E.getContext(), "wallet_select_installment_card.html").s(jSONObject2).x(10000, a2).r();
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.n
    protected View i() {
        return this.x.n().inflate(R.layout.pdd_res_0x7f0c016c, (ViewGroup) this.x.m(), false);
    }

    public void k(PayMethod payMethod, d.a aVar) {
        com.xunmeng.pinduoduo.checkout_core.data.pay.d dVar = (com.xunmeng.pinduoduo.checkout_core.data.pay.d) payMethod.getExtra("pay_method_credit_card");
        this.ac = dVar;
        List<d.a> list = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(dVar).h(i.f13232a).h(j.f13233a).j(null);
        this.ad = list;
        CollectionUtils.removeNull(list);
        ah();
        this.V.f13221a = this.ad;
        n(this.V.g(this.ae));
        this.V.f(aVar);
        this.V.notifyDataSetChanged();
        aj();
    }

    public boolean l() {
        if (!this.L && !this.M) {
            return false;
        }
        return true;
    }

    public void m(int i) {
        ViewGroup.LayoutParams layoutParams = this.W.getLayoutParams();
        layoutParams.height = i;
        this.W.setLayoutParams(layoutParams);
    }

    public void n(int i) {
        List<d.a> list = this.ad;
        if (list != null && i >= 0 && i <= com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1) {
            this.ae = (d.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.ad, i);
            this.z.putExtra("key_selected_installment", this.ae);
        }
    }

    public int o(d.a aVar) {
        List<d.a> list;
        if (aVar != null && (list = this.ad) != null && !list.isEmpty()) {
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.ad); i++) {
                if (aVar.equals(com.xunmeng.pinduoduo.aop_defensor.l.y(this.ad, i)) || aVar.f13194a == ((d.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.ad, i)).f13194a) {
                    return i;
                }
            }
            return -1;
        }
        return -1;
    }

    public com.xunmeng.pinduoduo.checkout_core.view.b.a p() {
        return this.x.b;
    }

    public boolean q() {
        return this.x.isPaying();
    }

    public boolean r() {
        return this.x.isLoading();
    }

    public View s() {
        return this.x.c;
    }

    public CreditCardPaymentView(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar, com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a aVar, boolean z) {
        super(bVar, aVar, z);
        this.d = 3;
        this.af = false;
        if (this.L) {
            this.d = 2;
        }
        this.f13216a = ScreenUtil.dip2px(12.0f);
        this.c = ScreenUtil.dip2px(5.0f);
        if (bVar.b == null) {
            return;
        }
        com.xunmeng.pinduoduo.checkout_core.data.pay.d dVar = (com.xunmeng.pinduoduo.checkout_core.data.pay.d) bVar.b.getExtra("pay_method_credit_card");
        this.ac = dVar;
        List<d.a> list = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(dVar).h(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.a.f13224a).h(b.f13225a).j(null);
        this.ad = list;
        CollectionUtils.removeNull(list);
        ag();
        List<d.a> list2 = this.ad;
        if (list2 != null && !list2.isEmpty()) {
            ai();
            aj();
        } else {
            this.af = true;
            ap();
        }
        if (this.B) {
            h();
        }
        if (am()) {
            ao(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.n
    protected void h() {
        super.h();
        View view = this.W;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        }
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.n
    public void j(boolean z) {
        super.j(z);
        if (am()) {
            ao(false);
        } else if (z) {
            if (ar()) {
                aq(false);
                ao(false);
            } else {
                ao(true);
            }
        } else {
            ap();
        }
        this.V.h(z);
    }
}
