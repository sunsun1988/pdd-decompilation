package com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.o;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.checkout_core.data.pay.PayChannel;
import com.xunmeng.pinduoduo.checkout_core.data.pay.PayGroupStatus;
import com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a;
import com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.CreditCardPaymentView;
import com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.n;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;
import com.xunmeng.pinduoduo.pay_core.common.PayMethod;
import com.xunmeng.pinduoduo.sku.n.r;
import com.xunmeng.pinduoduo.sku.n.v;
import com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.x;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends o implements com.xunmeng.pinduoduo.checkout_core.view.b.a, a.InterfaceC0569a {
    public static com.android.efix.a f;
    boolean g;
    private View m;
    private View n;
    private TextView o;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.b p;
    private com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a q;
    private com.xunmeng.pinduoduo.sku_checkout.g.a r;

    private View s(Activity activity) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{activity}, this, f, false, 13095);
        if (c.f1422a) {
            return (View) c.b;
        }
        return LayoutInflater.from(activity).inflate(R.layout.pdd_res_0x7f0c053b, (ViewGroup) null);
    }

    private void t() {
        String str;
        if (com.android.efix.d.c(new Object[0], this, f, false, 13097).f1422a) {
            return;
        }
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(18);
            window.setWindowAnimations(0);
            ViewGroup.LayoutParams layoutParams = this.m.getLayoutParams();
            layoutParams.width = ScreenUtil.getDisplayWidth(getContext());
            this.m.setLayoutParams(layoutParams);
            window.setGravity(80);
        }
        this.m.findViewById(R.id.pdd_res_0x7f090071).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.c

            /* renamed from: a  reason: collision with root package name */
            private final b f21437a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f21437a.l(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21437a = this;
            }
        });
        this.m.findViewById(R.id.pdd_res_0x7f090c0f).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.d

            /* renamed from: a  reason: collision with root package name */
            private final b f21438a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f21438a.l(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21438a = this;
            }
        });
        this.m.findViewById(R.id.pdd_res_0x7f090c0f).setContentDescription(ImString.get(R.string.app_sku_checkout_talk_back_close));
        View findViewById = this.m.findViewById(R.id.pdd_res_0x7f090549);
        this.n = findViewById;
        findViewById.setMinimumHeight((int) (ScreenUtil.getDisplayHeight(getOwnerActivity()) * 0.54f));
        TextView textView = (TextView) this.m.findViewById(R.id.pdd_res_0x7f090554);
        this.o = textView;
        if (textView != null) {
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar = this.p;
            if (bVar != null) {
                str = com.xunmeng.pinduoduo.sku_checkout.i.d.b(bVar);
            } else {
                str = com.pushsdk.a.d;
            }
            l.O(this.o, str);
        }
        List<PayGroupStatus.GroupContent> aK = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aK(this.p);
        TextView textView2 = (TextView) this.m.findViewById(R.id.pdd_res_0x7f09084e);
        textView2.setVisibility(8);
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.L() && aK != null && !aK.isEmpty()) {
            l.O(textView2, v.e(aK, -15395562, textView2, false));
            textView2.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u */
    public void l(View view) {
        boolean z = true;
        if (com.android.efix.d.c(new Object[]{view}, this, f, false, 13098).f1422a) {
            return;
        }
        r.b("PaymentChannelWindows", "用户未更新支付方式，手动关闭支付方式弹窗");
        dismiss();
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b ax = this.r.aZ().ax();
        if ((ax == null || ax.j == null) ? false : false) {
            r.b("PaymentChannelWindows", "关闭更换支付方式弹框刷新-仅UI");
            this.r.ba(false);
        }
    }

    private void v(List<n> list) {
        Map<String, String> pageMap;
        if (com.android.efix.d.c(new Object[]{list}, this, f, false, 13106).f1422a || list == null || list.isEmpty() || this.g) {
            return;
        }
        this.g = true;
        Iterator V = l.V(list);
        while (V.hasNext()) {
            n nVar = (n) V.next();
            if (nVar instanceof CreditCardPaymentView) {
                if (x()) {
                    pageMap = NewEventTrackerUtils.getPageMap(5264078);
                } else {
                    pageMap = NewEventTrackerUtils.getPageMap(5264211);
                }
                EventTrackSafetyUtils.trackEvent(getContext(), EventWrapper.wrap(EventStat.Op.IMPR), pageMap);
                return;
            } else if (nVar instanceof com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.l) {
                EventTrackSafetyUtils.trackEvent(getContext(), EventWrapper.wrap(EventStat.Op.IMPR), NewEventTrackerUtils.getPageMap(5264184));
            }
        }
    }

    private void w(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar) {
        Map<String, String> pageMap;
        if (com.android.efix.d.c(new Object[]{bVar}, this, f, false, 13108).f1422a) {
            return;
        }
        if (PayMethod.isAlternativeType(14, bVar.b.type)) {
            if (x()) {
                pageMap = NewEventTrackerUtils.getPageMap(5264078);
            } else {
                pageMap = NewEventTrackerUtils.getPageMap(5264211);
            }
            EventTrackSafetyUtils.trackEvent(getContext(), EventWrapper.wrap(EventStat.Op.CLICK), pageMap);
        } else if (PayMethod.isAlternativeType(7, bVar.b.type)) {
            EventTrackSafetyUtils.trackEvent(getContext(), EventWrapper.wrap(EventStat.Op.CLICK), NewEventTrackerUtils.getPageMap(5264184));
        }
    }

    private boolean x() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 13110);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.a aVar = this.p.A;
        if (aVar != null) {
            return (TextUtils.isEmpty(aVar.b) && TextUtils.isEmpty(aVar.f13213a)) ? false : true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.InterfaceC0569a
    public void a(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar) {
        String str;
        View view;
        if (com.android.efix.d.c(new Object[]{bVar}, this, f, false, 13102).f1422a) {
            return;
        }
        if (bVar == null) {
            dismiss();
            return;
        }
        r.b("PaymentChannelWindows", "用户更新支付方式为" + bVar.b.toString() + "，支付方式弹窗自动关闭");
        bc.x(this.p, bVar, true);
        if (!PayMethod.isAlternativeType(bVar.b.type, 14) && !PayMethod.isAlternativeType(bVar.b.type, 7)) {
            List<n> r = this.q.r();
            if (r != null) {
                Iterator V = l.V(r);
                while (V.hasNext()) {
                    n nVar = (n) V.next();
                    if (nVar != null) {
                        view = nVar.E;
                    } else {
                        view = null;
                    }
                    if (view != null) {
                        view.setClickable(false);
                        View findViewById = view.findViewById(R.id.pdd_res_0x7f09040b);
                        if (findViewById != null) {
                            findViewById.setClickable(false);
                        }
                    }
                }
            }
            dismiss();
        }
        PayChannel payChannel = bVar.f13214a;
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar2 = this.p;
        if (payChannel != null) {
            str = payChannel.getChannel();
        } else {
            str = com.pushsdk.a.d;
        }
        bc.E(bVar2, "SKU_PANEL", "SWITCH_PAY_CHANNEL", str);
        w(bVar);
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.InterfaceC0569a
    public void b(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, f, false, 13111).f1422a) {
            return;
        }
        if (bVar == null) {
            dismiss();
            return;
        }
        a(bVar);
        if (PayMethod.isAlternativeType(bVar.b.type, 14) || PayMethod.isAlternativeType(bVar.b.type, 7)) {
            dismiss();
        }
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.InterfaceC0569a
    public void c(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar, String str) {
        if (com.android.efix.d.c(new Object[]{bVar, str}, this, f, false, 13113).f1422a) {
            return;
        }
        if (bVar == null) {
            dismiss();
            return;
        }
        a(bVar);
        if (PayMethod.isAlternativeType(bVar.b.type, 10)) {
            dismiss();
        }
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.InterfaceC0569a
    public void d(boolean z, String str) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str}, this, f, false, 13115).f1422a) {
            return;
        }
        this.r.bu(z, str);
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 13100).f1422a || !x.a(getOwnerActivity())) {
            return;
        }
        if (getWindow() != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(getWindow().getDecorView(), AnimationItem.TYPE_ALPHA, 1.0f, 0.0f);
            ofFloat.setDuration(300);
            ofFloat.start();
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.m, "translationY", 0.0f, ScreenUtil.getDisplayHeight());
        ofFloat2.setDuration(300);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.b.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (com.xunmeng.pinduoduo.sku.n.o.a(b.this.getContext())) {
                    b.super.dismiss();
                }
            }
        });
        ofFloat2.start();
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.cb()) {
            this.r.aZ().aO(1029);
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.ck()) {
                String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.r).h(e.f21439a).h(f.f21440a).h(g.f21441a).h(h.f21454a).j(null);
                if (!TextUtils.isEmpty(str)) {
                    this.r.aZ().Z = str;
                }
            }
            this.r.I(true);
        }
    }

    public void h(boolean z) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 13117).f1422a || (bVar = this.p) == null) {
            return;
        }
        if (z) {
            this.q.o(bVar.s, true);
            v(this.q.r());
        } else {
            this.q.s(bVar.s, true);
        }
        if (!isShowing()) {
            super.show();
            i();
        }
    }

    public void i() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 13119).f1422a) {
            return;
        }
        if (getWindow() != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(getWindow().getDecorView(), AnimationItem.TYPE_ALPHA, 0.0f, 1.0f);
            ofFloat.setDuration(300);
            ofFloat.start();
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.m, "translationY", ScreenUtil.getDisplayHeight(), 0.0f);
        ofFloat2.setDuration(300);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.b.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }
        });
        ofFloat2.start();
    }

    public void j(PayMethod payMethod) {
        if (com.android.efix.d.c(new Object[]{payMethod}, this, f, false, 13120).f1422a) {
            return;
        }
        this.q.y(payMethod);
    }

    public b(Activity activity, com.xunmeng.pinduoduo.sku_checkout.g.a aVar, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        super(activity, R.style.pdd_res_0x7f11025f);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.g = false;
        setOwnerActivity(activity);
        View s = s(activity);
        this.m = s;
        setContentView(s);
        this.p = bVar;
        this.r = aVar;
        t();
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a aVar2 = new com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a((LinearLayout) findViewById(R.id.pdd_res_0x7f09054a), this);
        this.q = aVar2;
        aVar2.i = this;
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.InterfaceC0569a
    public void e(n nVar) {
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.view.b.a
    public Activity getPageActivity() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.view.b.a
    public boolean isLoading() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.view.b.a
    public boolean isPaying() {
        return false;
    }
}
