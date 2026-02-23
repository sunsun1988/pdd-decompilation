package com.xunmeng.pinduoduo.sku_checkout.checkout.components.repay;

import android.app.Activity;
import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.OnLifecycleEvent;
import android.arch.lifecycle.f;
import android.content.Context;
import android.os.CountDownTimer;
import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.o;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.checkout_core.a.a;
import com.xunmeng.pinduoduo.checkout_core.data.pay.PayChannel;
import com.xunmeng.pinduoduo.checkout_core.data.pay.PayGroupStatus;
import com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a;
import com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c;
import com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.n;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.pay_core.common.PayMethod;
import com.xunmeng.pinduoduo.sku.n.r;
import com.xunmeng.pinduoduo.sku.n.v;
import com.xunmeng.pinduoduo.sku.view.RichCheckView;
import com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc;
import com.xunmeng.pinduoduo.sku_checkout.checkout.b.g;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.a;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class RepayWindow extends o implements f, View.OnTouchListener, a.InterfaceC0565a, com.xunmeng.pinduoduo.checkout_core.view.b.a, a.InterfaceC0863a {
    public static com.android.efix.a efixTag;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.b checkoutEntity;
    private CountDownTimer countDownTimer;
    private long currentLeftTime;
    private boolean dismissWithoutRefreshOrder;
    private float lastParentHeight;
    private View mCloseView;
    private View mContainerView;
    private View mContentView;
    private Context mCtx;
    private TextView mGoodsTag;
    private boolean mIsDismiss;
    private boolean mIsShow;
    private a mListener;
    private View mMainView;
    private RichCheckView mPayBD;
    private com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a mPaymentChannelView;
    private long mRepayLimitTime;
    private TextView mTvTimeLeft;
    private TextView mTvVisaMasterCardTip;
    private View mViewTopSpace;
    private com.xunmeng.pinduoduo.sku_checkout.g.a presenter;
    private com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b selectedPayChannel;
    private String systemLanguage;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a extends a.InterfaceC0569a {
        void h();

        void i(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelCountTime() {
        CountDownTimer countDownTimer;
        if (!d.c(new Object[0], this, efixTag, false, 13185).f1422a && (countDownTimer = this.countDownTimer) != null) {
            countDownTimer.cancel();
        }
    }

    private void init(Context context) {
        if (d.c(new Object[]{context}, this, efixTag, false, 13159).f1422a) {
            return;
        }
        this.mCtx = context;
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0511, (ViewGroup) null);
        this.mMainView = inflate;
        this.mContainerView = inflate.findViewById(R.id.pdd_res_0x7f090cbc);
        this.mContentView = this.mMainView.findViewById(R.id.layout_container);
        this.mCloseView = this.mMainView.findViewById(R.id.pdd_res_0x7f090032);
        this.mTvTimeLeft = (TextView) this.mMainView.findViewById(R.id.pdd_res_0x7f091a39);
        this.mTvVisaMasterCardTip = (TextView) this.mMainView.findViewById(R.id.pdd_res_0x7f091c59);
        this.mGoodsTag = (TextView) this.mMainView.findViewById(R.id.pdd_res_0x7f09084e);
        this.mPaymentChannelView = new com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a((LinearLayout) this.mMainView.findViewById(R.id.pdd_res_0x7f091cb7), this);
        RichCheckView richCheckView = (RichCheckView) this.mMainView.findViewById(R.id.pdd_res_0x7f0903a5);
        this.mPayBD = richCheckView;
        richCheckView.setFromReplay(true);
        this.mContentView.setMinimumHeight((int) (ScreenUtil.getDisplayHeight(getOwnerActivity()) * 0.75f));
        this.mViewTopSpace = this.mMainView.findViewById(R.id.pdd_res_0x7f091e1c);
        this.systemLanguage = bc.K(this.checkoutEntity);
        TextView textView = (TextView) this.mMainView.findViewById(R.id.pdd_res_0x7f091a3b);
        TextView textView2 = (TextView) this.mMainView.findViewById(R.id.pdd_res_0x7f091a3c);
        textView.setVisibility(0);
        textView.setText(R.string.app_sku_checkout_payment_time_tip1);
        textView2.setText(R.string.app_sku_checkout_payment_time_tip2);
        com.xunmeng.pinduoduo.sku_checkout.i.d.c(textView, textView2, this.systemLanguage);
        setContentView(this.mMainView);
        Window window = getWindow();
        if (window != null) {
            ViewGroup.LayoutParams layoutParams = this.mMainView.getLayoutParams();
            layoutParams.width = ScreenUtil.getDisplayWidth();
            this.mMainView.setLayoutParams(layoutParams);
            window.setGravity(80);
        }
        initListener();
        updateTopSpace();
    }

    private void initListener() {
        if (d.c(new Object[0], this, efixTag, false, 13162).f1422a) {
            return;
        }
        Context context = this.mCtx;
        if (context instanceof FragmentActivity) {
            ((FragmentActivity) context).getLifecycle().a(this);
        }
        this.mContainerView.setOnTouchListener(this);
        this.mContentView.setOnTouchListener(this);
        this.mViewTopSpace.setOnTouchListener(this);
        this.mCloseView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.repay.RepayWindow.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21455a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (d.c(new Object[]{view}, this, f21455a, false, 13114).f1422a) {
                    return;
                }
                EventTrackSafetyUtils.trackEvent(RepayWindow.this.mCtx, EventWrapper.wrap(EventStat.Op.CLICK), NewEventTrackerUtils.getPageMap(4912867));
                RepayWindow.this.dismiss();
            }
        });
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a aVar = this.mPaymentChannelView;
        if (aVar != null) {
            aVar.i = new a.InterfaceC0569a() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.repay.RepayWindow.2
                public static com.android.efix.a f;

                @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.InterfaceC0569a
                public void a(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar) {
                    String str;
                    if (d.c(new Object[]{bVar}, this, f, false, 23205).f1422a) {
                        return;
                    }
                    if (RepayWindow.this.mListener != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("（支付挽留弹窗）用户更新支付方式为：");
                        if (bVar != null) {
                            str = bVar.b.toString();
                        } else {
                            str = com.pushsdk.a.d;
                        }
                        sb.append(str);
                        r.b("RepayWindow", sb.toString());
                        bc.E(RepayWindow.this.checkoutEntity, "SKU_PAYMENT_STAY_POPUP", "SWITCH_PAY_CHANNEL", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(com.xunmeng.pinduoduo.sku_checkout.checkout.components.repay.a.f21459a).h(b.f21460a).j(com.pushsdk.a.d));
                        RepayWindow.this.mListener.a(bVar);
                    }
                    bc.G(RepayWindow.this.mPayBD, bVar, null, null, true);
                    Map<String, String> pageMap = NewEventTrackerUtils.getPageMap(4912874);
                    if (RepayWindow.this.mPaymentChannelView != null && RepayWindow.this.mPaymentChannelView.h != null) {
                        l.I(pageMap, "pay_app_id", String.valueOf(com.xunmeng.pinduoduo.pay_core.a.a(RepayWindow.this.mPaymentChannelView.h.type)));
                        l.I(pageMap, "payment_method ", bc.k(bVar));
                    }
                    EventTrackSafetyUtils.trackEvent(RepayWindow.this.mCtx, EventWrapper.wrap(EventStat.Op.CLICK), pageMap);
                }

                @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.InterfaceC0569a
                public void b(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar) {
                    if (d.c(new Object[]{bVar}, this, f, false, 23208).f1422a) {
                        return;
                    }
                    if (RepayWindow.this.mListener != null) {
                        RepayWindow.this.mListener.b(bVar);
                    }
                    bc.G(RepayWindow.this.mPayBD, bVar, null, null, true);
                }

                @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.InterfaceC0569a
                public void c(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar, String str) {
                    if (!d.c(new Object[]{bVar, str}, this, f, false, 23209).f1422a && RepayWindow.this.mListener != null) {
                        RepayWindow.this.mListener.c(bVar, str);
                    }
                }

                @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.InterfaceC0569a
                public void d(boolean z, String str) {
                    if (!d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str}, this, f, false, 23210).f1422a && RepayWindow.this.mListener != null) {
                        RepayWindow.this.mListener.d(z, str);
                    }
                }

                @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.InterfaceC0569a
                public void e(n nVar) {
                }
            };
        }
        RichCheckView richCheckView = this.mPayBD;
        if (richCheckView != null) {
            richCheckView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.repay.RepayWindow.3

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f21456a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (d.c(new Object[]{view}, this, f21456a, false, 23206).f1422a) {
                        return;
                    }
                    Map<String, String> pageMap = NewEventTrackerUtils.getPageMap(4912853);
                    if (RepayWindow.this.mPaymentChannelView != null && RepayWindow.this.mPaymentChannelView.h != null) {
                        l.I(pageMap, "pay_app_id", String.valueOf(com.xunmeng.pinduoduo.pay_core.a.a(RepayWindow.this.mPaymentChannelView.h.type)));
                        l.I(pageMap, "payment_method", bc.k(bc.h(RepayWindow.this.checkoutEntity)));
                    }
                    EventTrackSafetyUtils.trackEvent(RepayWindow.this.mCtx, EventWrapper.wrap(EventStat.Op.CLICK), pageMap);
                    if (RepayWindow.this.canClick("payment_window_pay") && RepayWindow.this.mListener != null) {
                        RepayWindow.this.mListener.h();
                    }
                }
            });
        }
    }

    private void resetHoldStatus(c cVar) {
        List<com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b> g;
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar;
        PayChannel payChannel;
        if (d.c(new Object[]{cVar}, this, efixTag, false, 13175).f1422a || cVar == null || (g = cVar.g()) == null) {
            return;
        }
        Iterator V = l.V(g);
        while (V.hasNext() && (payChannel = (bVar = (com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) V.next()).f13214a) != null) {
            bVar.b.isFolded = !payChannel.isDisplay();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startCountTime() {
        if (d.c(new Object[0], this, efixTag, false, 13182).f1422a) {
            return;
        }
        this.countDownTimer = new com.xunmeng.pinduoduo.checkout_core.a.a(new WeakReference(this), this.mRepayLimitTime, 100L).start();
    }

    private void updateTopSpace() {
        if (d.c(new Object[0], this, efixTag, false, 13164).f1422a) {
            return;
        }
        float displayHeight = (ScreenUtil.getDisplayHeight(getContext()) - ScreenUtil.getStatusBarHeight(getContext())) - ScreenUtil.getNavBarHeight(getContext());
        if (this.mViewTopSpace.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = this.mViewTopSpace.getLayoutParams();
            if (displayHeight > 0.0f && this.lastParentHeight != displayHeight) {
                this.lastParentHeight = displayHeight;
                if (g.I(getContext())) {
                    layoutParams.height = (int) (displayHeight * 0.1f);
                } else {
                    layoutParams.height = (int) (displayHeight * 0.25f);
                }
            }
        }
    }

    public void addCreditCard() {
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a aVar;
        if (!d.c(new Object[0], this, efixTag, false, 13194).f1422a && (aVar = this.mPaymentChannelView) != null) {
            aVar.z();
        }
    }

    public boolean bind(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, boolean z) {
        long j;
        long j2;
        e c = d.c(new Object[]{bVar, new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 13166);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        c cVar = bVar.s;
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar = bVar.m;
        if (aVar != null) {
            j = aVar.A;
        } else {
            j = 0;
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.R()) {
            long c2 = bVar.J - p.c(TimeStamp.getRealLocalTime());
            this.mRepayLimitTime = c2;
            if (c2 < 0) {
                this.mRepayLimitTime = 0L;
            }
            this.currentLeftTime = this.mRepayLimitTime;
        } else {
            if (j > 0) {
                j2 = j * 1000;
            } else {
                j2 = 1800000;
            }
            this.mRepayLimitTime = j2;
            this.currentLeftTime = j2;
        }
        this.mGoodsTag.setVisibility(8);
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.L()) {
            List<PayGroupStatus.GroupContent> aK = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aK(bVar);
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.L() && aK != null && !aK.isEmpty()) {
                TextView textView = this.mGoodsTag;
                l.O(textView, v.e(aK, -15395562, textView, false));
                this.mGoodsTag.setVisibility(0);
            }
        }
        this.mTvVisaMasterCardTip.setVisibility(8);
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.p() && this.mGoodsTag.getVisibility() == 8 && bVar.m != null && bVar.m.t != null && bVar.m.t.l() != null) {
            List<PayGroupStatus.GroupContent> l = bVar.m.t.l();
            if (!l.isEmpty()) {
                TextView textView2 = this.mTvVisaMasterCardTip;
                l.O(textView2, v.e(l, -15395562, textView2, false));
                this.mTvVisaMasterCardTip.setVisibility(0);
            }
        }
        if (this.mPaymentChannelView != null) {
            if (z) {
                resetHoldStatus(cVar);
            }
            this.mPaymentChannelView.q(cVar, false, false, true);
        }
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b ax = bVar.ax();
        this.selectedPayChannel = ax;
        bc.G(this.mPayBD, ax, null, null, true);
        return true;
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (d.c(new Object[0], this, efixTag, false, 13189).f1422a || this.mIsDismiss) {
            return;
        }
        this.mIsDismiss = true;
        com.xunmeng.pinduoduo.app_base_ui.c.a.b(getMenuView(), new com.aimi.android.common.g.a.a() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.repay.RepayWindow.4

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21457a;

            @Override // com.aimi.android.common.g.a.a, android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (d.c(new Object[]{animation}, this, f21457a, false, 23204).f1422a) {
                    return;
                }
                RepayWindow.super.dismiss();
                RepayWindow.this.mIsShow = false;
                RepayWindow.this.cancelCountTime();
            }
        });
        a aVar = this.mListener;
        if (aVar != null) {
            aVar.i(this.dismissWithoutRefreshOrder);
        }
        Context context = this.mCtx;
        if (context instanceof FragmentActivity) {
            ((FragmentActivity) context).getLifecycle().b(this);
        }
    }

    public void dismissWithoutRefreshOrder() {
        if (d.c(new Object[0], this, efixTag, false, 13192).f1422a) {
            return;
        }
        this.dismissWithoutRefreshOrder = true;
        dismiss();
        this.dismissWithoutRefreshOrder = false;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.a.InterfaceC0863a
    public boolean isOrdering() {
        e c = d.c(new Object[0], this, efixTag, false, 13195);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.presenter.bD();
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.a.a.InterfaceC0565a
    public void onFinish() {
        if (!d.c(new Object[0], this, efixTag, false, 13184).f1422a && isShowing()) {
            dismiss();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        RichCheckView richCheckView;
        if (!d.c(new Object[0], this, efixTag, false, 13190).f1422a && (richCheckView = this.mPayBD) != null) {
            richCheckView.setPause(true);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        RichCheckView richCheckView;
        if (!d.c(new Object[0], this, efixTag, false, 13191).f1422a && (richCheckView = this.mPayBD) != null) {
            richCheckView.setPause(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.a.a.InterfaceC0565a
    public void onTick(long j) {
        if (d.c(new Object[]{new Long(j)}, this, efixTag, false, 13183).f1422a) {
            return;
        }
        this.currentLeftTime = j;
        l.O(this.mTvTimeLeft, com.xunmeng.pinduoduo.checkout_core.a.a.b(j));
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        e c = d.c(new Object[]{view, motionEvent}, this, efixTag, false, 13187);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.mContentView == view) {
            return true;
        }
        if ((this.mContainerView == view || this.mViewTopSpace == view) && !com.xunmeng.pinduoduo.sku_checkout.i.a.m() && motionEvent.getAction() == 0) {
            dismiss();
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog
    public void show() {
        if (d.c(new Object[0], this, efixTag, false, 13193).f1422a || this.mIsShow) {
            return;
        }
        this.mIsShow = true;
        super.show();
        com.xunmeng.pinduoduo.app_base_ui.c.a.a(getMenuView(), new com.aimi.android.common.g.a.a() { // from class: com.xunmeng.pinduoduo.sku_checkout.checkout.components.repay.RepayWindow.5

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21458a;

            @Override // com.aimi.android.common.g.a.a, android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (d.c(new Object[]{animation}, this, f21458a, false, 23207).f1422a) {
                    return;
                }
                RepayWindow.this.mIsDismiss = false;
                RepayWindow.this.startCountTime();
            }
        });
        EventTrackSafetyUtils.trackEvent(this.mCtx, EventWrapper.wrap(EventStat.Op.IMPR), NewEventTrackerUtils.getPageMap(4912845));
        bc.E(this.checkoutEntity, "SKU_PAYMENT_STAY_POPUP", "SHOW_CHANNEL_LIST", com.pushsdk.a.d);
    }

    public void updateCredit(c cVar) {
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a aVar;
        if (!d.c(new Object[]{cVar}, this, efixTag, false, 13180).f1422a && (aVar = this.mPaymentChannelView) != null) {
            aVar.u(cVar);
        }
    }

    public void updateHuabei(c cVar) {
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a aVar;
        if (!d.c(new Object[]{cVar}, this, efixTag, false, 13178).f1422a && (aVar = this.mPaymentChannelView) != null) {
            aVar.t(cVar);
        }
    }

    public void updateHuanTai(c cVar) {
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a aVar;
        if (!d.c(new Object[]{cVar}, this, efixTag, false, 13181).f1422a && (aVar = this.mPaymentChannelView) != null) {
            aVar.v(cVar);
        }
    }

    public void updateSelectedPayMethod(PayMethod payMethod) {
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a aVar;
        if (!d.c(new Object[]{payMethod}, this, efixTag, false, 13177).f1422a && (aVar = this.mPaymentChannelView) != null) {
            aVar.y(payMethod);
        }
    }

    public RepayWindow(Context context, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.sku_checkout.g.a aVar, int i) {
        super(context, i);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.mRepayLimitTime = 1800000L;
        this.currentLeftTime = 1800000L;
        this.mIsShow = false;
        this.mIsDismiss = false;
        this.lastParentHeight = 0.0f;
        this.checkoutEntity = bVar;
        this.presenter = aVar;
        init(context);
    }

    public void toLoading(boolean z, String str) {
    }

    private View getMenuView() {
        return this.mMainView;
    }

    public long getCurrentLeftTime() {
        return this.currentLeftTime;
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.view.b.a
    public Activity getPageActivity() {
        return null;
    }

    public boolean isActivityNotFinish() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.view.b.a
    public boolean isLoading() {
        return false;
    }

    public boolean isOrderCreated() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.view.b.a
    public boolean isPaying() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean canClick(String str) {
        return true;
    }

    public void setListener(a aVar) {
        this.mListener = aVar;
    }

    public void toLoading(boolean z) {
    }
}
