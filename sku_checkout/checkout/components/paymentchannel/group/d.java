package com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group;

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
import com.xunmeng.pinduoduo.checkout_core.data.pay.j;
import com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a;
import com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.CreditCardPaymentView;
import com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.n;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;
import com.xunmeng.pinduoduo.pay_core.common.PayMethod;
import com.xunmeng.pinduoduo.sku.n.r;
import com.xunmeng.pinduoduo.sku.n.v;
import com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.c;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends o implements com.xunmeng.pinduoduo.checkout_core.view.b.a, a.InterfaceC0569a, c.a {
    public static com.android.efix.a j;
    boolean k;
    public List<c> l;
    private View r;
    private View s;
    private TextView t;
    private TextView u;
    private View v;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.b w;
    private com.xunmeng.pinduoduo.sku_checkout.g.a x;
    private TextView y;
    private Activity z;

    private View A(Activity activity) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{activity}, this, j, false, 13150);
        if (c.f1422a) {
            return (View) c.b;
        }
        return LayoutInflater.from(activity).inflate(R.layout.pdd_res_0x7f0c053b, (ViewGroup) null);
    }

    private void B() {
        String str;
        if (com.android.efix.d.c(new Object[0], this, j, false, 13151).f1422a) {
            return;
        }
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(18);
            window.setWindowAnimations(0);
            ViewGroup.LayoutParams layoutParams = this.r.getLayoutParams();
            layoutParams.width = ScreenUtil.getDisplayWidth(getContext());
            this.r.setLayoutParams(layoutParams);
            window.setGravity(80);
        }
        C(R.id.pdd_res_0x7f090071, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.e

            /* renamed from: a  reason: collision with root package name */
            private final d f21447a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f21447a.q(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21447a = this;
            }
        });
        C(R.id.pdd_res_0x7f090c0f, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.f

            /* renamed from: a  reason: collision with root package name */
            private final d f21448a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f21448a.q(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21448a = this;
            }
        });
        View findViewById = this.r.findViewById(R.id.pdd_res_0x7f090c0f);
        if (findViewById != null) {
            findViewById.setContentDescription(ImString.get(R.string.app_sku_checkout_talk_back_close));
        }
        this.y = (TextView) this.r.findViewById(R.id.pdd_res_0x7f0918db);
        this.s = this.r.findViewById(R.id.pdd_res_0x7f090553);
        this.t = (TextView) this.r.findViewById(R.id.pdd_res_0x7f090554);
        this.u = (TextView) this.r.findViewById(R.id.pdd_res_0x7f09084e);
        View view = this.s;
        if (view != null) {
            view.getLayoutParams().height = ScreenUtil.dip2px(48.0f);
        }
        if (this.t != null) {
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar = this.w;
            if (bVar != null) {
                str = com.xunmeng.pinduoduo.sku_checkout.i.d.b(bVar);
            } else {
                str = com.pushsdk.a.d;
            }
            l.O(this.t, str);
        }
        View findViewById2 = this.r.findViewById(R.id.pdd_res_0x7f090549);
        this.v = findViewById2;
        if (findViewById2 != null) {
            findViewById2.getLayoutParams().height = (int) (ScreenUtil.getDisplayHeight(getOwnerActivity()) * 0.7f);
        }
        List<PayGroupStatus.GroupContent> aK = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aK(this.w);
        TextView textView = this.u;
        if (textView != null) {
            textView.setVisibility(8);
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.L() && aK != null && !aK.isEmpty()) {
                TextView textView2 = this.u;
                l.O(textView2, v.e(aK, -15395562, textView2, false));
                this.u.setVisibility(0);
            }
        }
    }

    private void C(int i, View.OnClickListener onClickListener) {
        View findViewById;
        if (com.android.efix.d.c(new Object[]{new Integer(i), onClickListener}, this, j, false, 13152).f1422a || (findViewById = this.r.findViewById(i)) == null) {
            return;
        }
        findViewById.setOnClickListener(onClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D */
    public void q(View view) {
        boolean z = true;
        if (com.android.efix.d.c(new Object[]{view}, this, j, false, 13153).f1422a) {
            return;
        }
        r.b("PaymentChannelWindows", "用户未更新支付方式，手动关闭支付方式弹窗");
        dismiss();
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b ax = this.x.aZ().ax();
        if ((ax == null || ax.j == null) ? false : false) {
            r.b("PaymentChannelWindows", "关闭更换支付方式弹框刷新-仅UI");
            this.x.ba(false);
        }
    }

    private void E(b bVar) {
        PayChannel payChannel;
        if (com.android.efix.d.c(new Object[]{bVar}, this, j, false, 13161).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b c = bVar.c();
        if (c != null && (payChannel = c.f13214a) != null) {
            List<com.xunmeng.pinduoduo.checkout_core.data.pay.i> channels = bVar.f21443a.getChannels();
            if (channels == null) {
                this.y.setVisibility(4);
                return;
            }
            Iterator V = l.V(channels);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.checkout_core.data.pay.i iVar = (com.xunmeng.pinduoduo.checkout_core.data.pay.i) V.next();
                if (iVar != null && TextUtils.equals(iVar.f13201a, payChannel.getChannel())) {
                    this.y.setVisibility(0);
                    l.O(this.y, v.d(iVar.d(), -6513508, this.y));
                    return;
                }
            }
            this.y.setVisibility(4);
            return;
        }
        this.y.setVisibility(4);
    }

    private void G(b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, j, false, 13163).f1422a) {
            return;
        }
        Iterator V = l.V(this.l);
        while (V.hasNext()) {
            c cVar = (c) V.next();
            b bVar2 = cVar.g;
            if (bVar2 != null && bVar2.f21443a != bVar.f21443a) {
                cVar.t();
            }
        }
    }

    private void H(List<n> list) {
        Map<String, String> pageMap;
        if (com.android.efix.d.c(new Object[]{list}, this, j, false, 13165).f1422a || list == null || list.isEmpty() || this.k) {
            return;
        }
        this.k = true;
        Iterator V = l.V(list);
        while (V.hasNext()) {
            n nVar = (n) V.next();
            if (nVar instanceof CreditCardPaymentView) {
                if (J()) {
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

    private void I(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar) {
        Map<String, String> pageMap;
        if (com.android.efix.d.c(new Object[]{bVar}, this, j, false, 13167).f1422a) {
            return;
        }
        if (PayMethod.isAlternativeType(14, bVar.b.type)) {
            if (J()) {
                pageMap = NewEventTrackerUtils.getPageMap(5264078);
            } else {
                pageMap = NewEventTrackerUtils.getPageMap(5264211);
            }
            EventTrackSafetyUtils.trackEvent(getContext(), EventWrapper.wrap(EventStat.Op.CLICK), pageMap);
        } else if (PayMethod.isAlternativeType(7, bVar.b.type)) {
            EventTrackSafetyUtils.trackEvent(getContext(), EventWrapper.wrap(EventStat.Op.CLICK), NewEventTrackerUtils.getPageMap(5264184));
        }
    }

    private boolean J() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, j, false, 13168);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.a aVar = this.w.A;
        if (aVar != null) {
            return (TextUtils.isEmpty(aVar.b) && TextUtils.isEmpty(aVar.f13213a)) ? false : true;
        }
        return false;
    }

    private void K(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar;
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar2;
        String str;
        if (!com.android.efix.d.c(new Object[]{bVar}, this, j, false, 13176).f1422a && com.xunmeng.pinduoduo.sku_checkout.i.a.cj() && bVar != null && (cVar = bVar.s) != null && cVar.g() != null) {
            com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar3 = null;
            Iterator V = l.V(cVar.g());
            while (true) {
                if (!V.hasNext()) {
                    break;
                }
                com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar4 = (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) V.next();
                PayChannel payChannel = bVar4.f13214a;
                if (payChannel != null && payChannel.isDefSelected()) {
                    bVar3 = bVar4;
                    break;
                }
            }
            if (bVar3 != null && (bVar2 = this.w) != null) {
                bc.f(bVar2, bVar3);
                r.b("PaymentChannelWindows", "先用后付提额，更新支付方式为" + bVar3.b.toString());
                bc.x(this.w, bVar3, true);
                PayChannel payChannel2 = bVar3.f13214a;
                com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar5 = this.w;
                if (payChannel2 != null) {
                    str = payChannel2.getChannel();
                } else {
                    str = com.pushsdk.a.d;
                }
                bc.E(bVar5, "SKU_PANEL", "SWITCH_PAY_CHANNEL", str);
            }
        }
    }

    private void L() {
        a F;
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar;
        j.a aVar;
        if (com.android.efix.d.c(new Object[0], this, j, false, 13179).f1422a || (F = F()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.cl()) {
            Iterator V = l.V(this.l);
            while (V.hasNext()) {
                c cVar = (c) V.next();
                if (cVar.l && cVar.g != null && cVar.g.e() > 0) {
                    arrayList.add(Integer.valueOf(cVar.g.e()));
                }
            }
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.cj() && (bVar = this.w) != null && bVar.m != null && this.w.m.t != null && (aVar = (j.a) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.w.m.t).h(k.f21453a).j(null)) != null) {
            if (aVar.b != null && !TextUtils.isEmpty(aVar.b) && x.a(getOwnerActivity())) {
                com.aimi.android.common.util.a.b(getOwnerActivity(), aVar.b);
                aVar.b = com.pushsdk.a.d;
            }
            if (aVar.d != null && !TextUtils.isEmpty(aVar.d) && TextUtils.equals(aVar.d, "1")) {
                aVar.d = com.pushsdk.a.d;
                K(this.w);
            }
        }
        this.l.clear();
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.pdd_res_0x7f09054a);
        linearLayout.removeAllViews();
        Iterator V2 = l.V(F.c());
        while (V2.hasNext()) {
            b bVar2 = (b) V2.next();
            if (bVar2 != null) {
                c cVar2 = new c(this.z, getLayoutInflater().inflate(R.layout.pdd_res_0x7f0c0529, (ViewGroup) linearLayout, false), this);
                linearLayout.addView(cVar2.c);
                cVar2.o(this.w, bVar2, this);
                if (F.f21442a == bVar2.f21443a.getChannelGroupType()) {
                    cVar2.r();
                } else {
                    cVar2.t();
                }
                if (com.xunmeng.pinduoduo.sku_checkout.i.a.cl() && !arrayList.isEmpty() && arrayList.contains(Integer.valueOf(bVar2.e()))) {
                    cVar2.p();
                }
                this.l.add(cVar2);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.InterfaceC0569a
    public void a(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar) {
        String str;
        if (com.android.efix.d.c(new Object[]{bVar}, this, j, false, 13155).f1422a) {
            return;
        }
        if (bVar == null) {
            dismiss();
            return;
        }
        r.b("PaymentChannelWindows", "用户更新支付方式为" + bVar.b.toString() + "，支付方式弹窗自动关闭");
        bc.x(this.w, bVar, true);
        if (!PayMethod.isAlternativeType(bVar.b.type, 14) && !PayMethod.isAlternativeType(bVar.b.type, 7) && !PayMethod.isAlternativeType(bVar.b.type, 15)) {
            dismiss();
        }
        PayChannel payChannel = bVar.f13214a;
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar2 = this.w;
        if (payChannel != null) {
            str = payChannel.getChannel();
        } else {
            str = com.pushsdk.a.d;
        }
        bc.E(bVar2, "SKU_PANEL", "SWITCH_PAY_CHANNEL", str);
        I(bVar);
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.InterfaceC0569a
    public void b(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, j, false, 13169).f1422a) {
            return;
        }
        if (bVar == null) {
            dismiss();
            return;
        }
        a(bVar);
        if (PayMethod.isAlternativeType(bVar.b.type, 14) || PayMethod.isAlternativeType(bVar.b.type, 7) || PayMethod.isAlternativeType(bVar.b.type, 15)) {
            dismiss();
        }
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.InterfaceC0569a
    public void c(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar, String str) {
        if (com.android.efix.d.c(new Object[]{bVar, str}, this, j, false, 13171).f1422a) {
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
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str}, this, j, false, 13172).f1422a) {
            return;
        }
        this.x.bu(z, str);
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (com.android.efix.d.c(new Object[0], this, j, false, 13154).f1422a || !x.a(getOwnerActivity())) {
            return;
        }
        if (getWindow() != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(getWindow().getDecorView(), AnimationItem.TYPE_ALPHA, 1.0f, 0.0f);
            ofFloat.setDuration(300);
            ofFloat.start();
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.r, "translationY", 0.0f, ScreenUtil.getDisplayHeight());
        ofFloat2.setDuration(300);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.d.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21445a;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (com.android.efix.d.c(new Object[]{animator}, this, f21445a, false, 13104).f1422a) {
                    return;
                }
                Iterator V = l.V(d.this.l);
                while (V.hasNext()) {
                    c cVar = (c) V.next();
                    if (cVar != null) {
                        cVar.y();
                    }
                }
                if (com.xunmeng.pinduoduo.sku.n.o.a(d.this.getContext())) {
                    d.super.dismiss();
                }
            }
        });
        ofFloat2.start();
        bc.H(this.w, true);
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.cb()) {
            this.x.aZ().aO(1029);
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.ck()) {
                String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.x).h(g.f21449a).h(h.f21450a).h(i.f21451a).h(j.f21452a).j(null);
                if (!TextUtils.isEmpty(str)) {
                    this.x.aZ().Z = str;
                }
            }
            this.x.I(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.c.a
    public void f(b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, j, false, 13156).f1422a) {
            return;
        }
        a F = F();
        if (bVar != null && F != null) {
            F.f21442a = bVar.f21443a.getChannelGroupType();
            G(bVar);
            E(bVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.c.a
    public void g(View view, c cVar, JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{view, cVar, jSONObject}, this, j, false, 13157).f1422a) {
            return;
        }
        a F = F();
        Iterator V = l.V(this.l);
        while (V.hasNext()) {
            c cVar2 = (c) V.next();
            if (cVar2.l && cVar2.g.e() == 2) {
                return;
            }
            if (F != null && F.f21442a == 3) {
                return;
            }
        }
        ViewGroup viewGroup = (ViewGroup) this.r.findViewById(R.id.pdd_res_0x7f09053d);
        if (viewGroup != null) {
            viewGroup.setTranslationY((cVar.c.getY() + cVar.c.getHeight()) - ScreenUtil.dip2px(8.0f));
            viewGroup.addView(view, new ViewGroup.MarginLayoutParams(-1, -2));
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.c.a
    public void h(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, j, false, 13160).f1422a) {
            return;
        }
        a(bc.t(this.w, str));
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.c.a
    public void i() {
        ViewGroup viewGroup;
        if (!com.android.efix.d.c(new Object[0], this, j, false, 13158).f1422a && (viewGroup = (ViewGroup) this.r.findViewById(R.id.pdd_res_0x7f09053d)) != null) {
            viewGroup.removeAllViews();
        }
    }

    public void m(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, j, false, 13174).f1422a || this.w == null) {
            return;
        }
        L();
        if (z) {
            Iterator V = l.V(this.l);
            while (V.hasNext()) {
                c cVar = (c) V.next();
                cVar.u(true);
                H(cVar.w());
            }
        } else {
            Iterator V2 = l.V(this.l);
            while (V2.hasNext()) {
                ((c) V2.next()).v(false);
            }
        }
        if (!isShowing()) {
            super.show();
            n();
        }
    }

    public void n() {
        if (com.android.efix.d.c(new Object[0], this, j, false, 13186).f1422a) {
            return;
        }
        if (getWindow() != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(getWindow().getDecorView(), AnimationItem.TYPE_ALPHA, 0.0f, 1.0f);
            ofFloat.setDuration(300);
            ofFloat.start();
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.r, "translationY", ScreenUtil.getDisplayHeight(), 0.0f);
        ofFloat2.setDuration(300);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.d.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }
        });
        ofFloat2.start();
    }

    public void o(PayMethod payMethod) {
        if (com.android.efix.d.c(new Object[]{payMethod}, this, j, false, 13188).f1422a) {
            return;
        }
        Iterator V = l.V(this.l);
        while (V.hasNext()) {
            ((c) V.next()).x(payMethod);
        }
    }

    private a F() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar = this.w;
        if (bVar == null) {
            return null;
        }
        return bVar.t;
    }

    public d(Activity activity, com.xunmeng.pinduoduo.sku_checkout.g.a aVar, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        super(activity, R.style.pdd_res_0x7f11025f);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.k = false;
        this.l = new ArrayList();
        setOwnerActivity(activity);
        View A = A(activity);
        this.r = A;
        setContentView(A);
        this.w = bVar;
        this.x = aVar;
        this.z = activity;
        B();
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
