package com.xunmeng.pinduoduo.sku_checkout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.design.widget.AppBarLayout;
import android.support.design.widget.CoordinatorLayout;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextSwitcher;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.ToastUtil;
import com.aimi.android.hybrid.module.AMNotification;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorState;
import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorStateView;
import com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.checkout_core.data.AdditionalDisplayVo;
import com.xunmeng.pinduoduo.checkout_core.data.ConcentratedTransportationVo;
import com.xunmeng.pinduoduo.checkout_core.data.pay.PayChannel;
import com.xunmeng.pinduoduo.checkout_core.widget.layout.CheckoutFrameLayout;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.drag.EasyTransitionOptions;
import com.xunmeng.pinduoduo.entity.GoodsDetailTransition;
import com.xunmeng.pinduoduo.goods.entity.CombineGroup;
import com.xunmeng.pinduoduo.goods.entity.SkuSection;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;
import com.xunmeng.pinduoduo.pay_core.common.PayMethod;
import com.xunmeng.pinduoduo.pay_core.common.PayResult;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;
import com.xunmeng.pinduoduo.sku.n.a;
import com.xunmeng.pinduoduo.sku.oldForNew.a;
import com.xunmeng.pinduoduo.sku.view.h;
import com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.a;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.a.r;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.b;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.c;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.c.a;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.f.a;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.b;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.i.b;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.j.b;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.l.o;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.l.r;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.m.e;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.n.g;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.b;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.a;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.repay.RepayWindow;
import com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.f;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.platform.PlatformPromotionVo;
import com.xunmeng.pinduoduo.sku_checkout.e.a;
import com.xunmeng.pinduoduo.sku_service.entity.PayButtonContent;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.sku_service.entity.SkuIcon;
import com.xunmeng.pinduoduo.sku_service.helper.INewSkuHelper;
import com.xunmeng.pinduoduo.sku_service.sku.SkuItem;
import com.xunmeng.pinduoduo.sku_service.util.ISkuManager;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui.widget.KeyboardAwareLinearLayout;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import com.xunmeng.router.Router;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends com.xunmeng.pinduoduo.aop_defensor.o implements OnRetryListener, com.xunmeng.pinduoduo.sku.j, h.a, a.InterfaceC0863a, r.a, b.a, com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.a, c.a, a.InterfaceC0864a, a.InterfaceC0865a, b.a, b.a, b.a, o.a, r.a, e.a, b.a, a.InterfaceC0869a, f.a, a.InterfaceC0876a, com.xunmeng.pinduoduo.sku_checkout.view.a.c, com.xunmeng.pinduoduo.sku_checkout.view.c {
    public static com.android.efix.a A;
    public INewSkuHelper B;
    public com.xunmeng.pinduoduo.sku_checkout.g.a C;
    int D;
    public boolean E;
    public boolean F;
    public boolean G;
    public RepayWindow H;
    private View cL;
    private View cM;
    private View cN;
    private View cO;
    private CheckoutFrameLayout cP;
    private Activity cQ;
    private com.xunmeng.pinduoduo.goods.model.z cR;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.m.e cS;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.m.a cT;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.f.a cU;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.b cV;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.f cW;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.l.r cX;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.l.p cY;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.a.r cZ;
    private boolean dA;
    private ErrorStateView dB;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.b dC;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.d dD;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.a dE;
    private com.xunmeng.pinduoduo.sku.view.h dF;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.c dG;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.d.a dH;
    private AppBarLayout dI;
    private final boolean dJ;
    private final boolean dK;
    private View dL;
    private final boolean dM;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.b dN;
    private int dO;
    private boolean dP;
    private boolean dQ;
    private boolean dR;
    private boolean dS;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.g dT;
    private float dU;
    private Drawable dV;
    private RepayWindow.a dW;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.c da;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.h db;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.b dc;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.i.b dd;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.j.b de;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.b df;
    private com.xunmeng.pinduoduo.sku.o dg;
    private RecyclerView dh;
    private com.xunmeng.pinduoduo.sku_checkout.a.i di;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.a dj;
    private boolean dk;
    private Map<String, String> dl;
    private Map<String, List<SkuItem>> dm;
    private List<SkuEntity> dn;

    /* renamed from: do  reason: not valid java name */
    private List<ISkuManager.d> f9do;
    private ISkuManager dp;
    private ICommentTrack dq;
    private String dr;
    private int ds;
    private String dt;
    private int du;
    private SkuSection.SkuSizeRec dv;
    private int dw;
    private int dx;
    private com.xunmeng.pinduoduo.sku.b.a dy;
    private com.xunmeng.pinduoduo.sku_checkout.checkout.components.n.u dz;

    private void dX() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12614).f1422a) {
            return;
        }
        this.dI.b(new AppBarLayout.c(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.b
            private final a b;

            @Override // android.support.design.widget.AppBarLayout.a
            public void a(AppBarLayout appBarLayout, int i) {
                this.b.cJ(appBarLayout, i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    private void dY() {
        if (!com.android.efix.d.c(new Object[0], this, A, false, 12323).f1422a && com.xunmeng.pinduoduo.sku_checkout.i.a.ab() && com.aimi.android.common.build.a.f883a) {
            dZ();
        }
    }

    private void dZ() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12324).f1422a) {
            return;
        }
        Switch r0 = new Switch(getContext());
        r0.setTextSize(1, 14.0f);
        r0.setTextColor(-65536);
        r0.setChecked(com.xunmeng.pinduoduo.sku.a.a.f());
        r0.setText(ImString.getStringForAop(getContext(), R.string.app_sku_checkout_ab_sku_direct_order));
        r0.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.xunmeng.pinduoduo.sku_checkout.a.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21028a;

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (com.android.efix.d.c(new Object[]{compoundButton, new Byte(z ? (byte) 1 : (byte) 0)}, this, f21028a, false, 12294).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.sku.a.a.e(z);
            }
        });
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.leftMargin = ScreenUtil.dip2px(20.0f);
        marginLayoutParams.topMargin = ScreenUtil.dip2px(10.0f);
        r0.setAlpha(0.7f);
        this.cP.addView(r0, marginLayoutParams);
    }

    private boolean ea(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, A, false, 12328);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return !com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.I(getContext()) && i == 1;
    }

    private void eb() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12326).f1422a) {
            return;
        }
        JsonElement jsonElement = (JsonElement) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.C.aZ()).h(c.f21078a).h(n.f21726a).j(null);
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.C.aZ()).h(y.f21740a).h(ah.f21073a).j(null));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("viewObject", com.xunmeng.pinduoduo.aop_defensor.k.a(JSONFormatUtils.toJson(jsonElement)));
            jSONObject.put("leftTime", b);
        } catch (JSONException e) {
            Logger.e("CheckoutSkuWindows", e);
        }
        com.xunmeng.pinduoduo.popup.j.w().b(com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.v()).c("not_mpu_back").e(jSONObject).s(new com.xunmeng.pinduoduo.popup.highlayer.e() { // from class: com.xunmeng.pinduoduo.sku_checkout.a.4

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21031a;

            @Override // com.xunmeng.pinduoduo.popup.highlayer.e
            public void e(com.xunmeng.pinduoduo.popup.highlayer.a aVar, PopupState popupState, PopupState popupState2) {
                int i = 0;
                if (com.android.efix.d.c(new Object[]{aVar, popupState, popupState2}, this, f21031a, false, 12297).f1422a) {
                    return;
                }
                super.e(aVar, popupState, popupState2);
                try {
                    if (popupState2 != PopupState.DISMISSED) {
                        return;
                    }
                    JSONObject jSONObject2 = (JSONObject) aVar.getCompleteResult();
                    if (jSONObject2 != null) {
                        i = jSONObject2.optInt("actionType");
                    }
                    if (i != 1) {
                        if (i != 2) {
                            a.this.dismiss();
                            return;
                        }
                        a.this.dismiss();
                        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Checkout, "CheckoutSkuWindows#showDetainDialog", new Runnable() { // from class: com.xunmeng.pinduoduo.sku_checkout.a.4.1

                            /* renamed from: a  reason: collision with root package name */
                            public static com.android.efix.a f21032a;

                            @Override // java.lang.Runnable
                            public void run() {
                                if (com.android.efix.d.c(new Object[0], this, f21032a, false, 12296).f1422a) {
                                    return;
                                }
                                a.this.S();
                            }
                        }, 20L);
                    } else if (!a.this.aO()) {
                        a.this.aP(true);
                    }
                } catch (Exception e2) {
                    Logger.e("CheckoutSkuWindows", "showDetainDialog get type failed ", e2);
                }
            }
        }).r(ai.b).l().k(true).A(getOwnerActivity());
    }

    private void ec() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12339).f1422a) {
            return;
        }
        ThreadPool.getInstance().postDelayTaskWithView(this.dh, ThreadBiz.Checkout, "CheckoutSkuWindows#resetAppbarLayoutParams", new Runnable(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.aj

            /* renamed from: a  reason: collision with root package name */
            private final a f21074a;

            @Override // java.lang.Runnable
            public void run() {
                this.f21074a.cH();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21074a = this;
            }
        }, 500L);
    }

    private void ed(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, SkuEntity skuEntity) {
        if (com.android.efix.d.c(new Object[]{bVar, skuEntity}, this, A, false, 12353).f1422a) {
            return;
        }
        boolean bG = this.C.bG();
        if (skuEntity != null) {
            this.C.bT(bVar.ax());
            this.dd.B(bVar);
            aE(this.C.u(), this.C.v());
            this.dd.j.b(this.C.t(), true);
            this.de.e(bVar, this.C.aV(), true);
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.g.a aVar = this.C;
        aVar.bU(com.xunmeng.pinduoduo.sku_checkout.i.d.a(aVar.aZ()));
        this.dd.E(bG);
        this.de.e(bVar, this.C.aV(), false);
    }

    private void ee() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12349).f1422a) {
            return;
        }
        long al = this.C.al();
        if (al <= 0) {
            al = 1;
        }
        this.dd.j.d(1L, 100000L, al, false, false, false);
    }

    private void ef() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12363).f1422a) {
            return;
        }
        float displayHeight = (ScreenUtil.getDisplayHeight(getContext()) - ScreenUtil.getStatusBarHeight(getContext())) - ScreenUtil.getNavBarHeight(getContext());
        View view = this.cL;
        if (view != null && view.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = this.cL.getLayoutParams();
            if (displayHeight > 0.0f && this.dU != displayHeight) {
                this.dU = displayHeight;
                if (com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.I(getContext())) {
                    layoutParams.height = (int) (displayHeight * 0.1f);
                } else {
                    layoutParams.height = (int) (0.12f * displayHeight);
                }
            }
            if (this.dQ) {
                layoutParams.height = (int) (displayHeight * 0.1f);
                this.cL.setLayoutParams(layoutParams);
            }
        }
    }

    private void eg() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12373).f1422a) {
            return;
        }
        this.dd.D(this.C);
        this.dd.j.setOnChangedListener(this.C);
        this.dd.j.e(2, true);
    }

    private boolean eh() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 23018);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.sku.n.o.a(this.cQ);
    }

    private void ei() {
        List<com.xunmeng.pinduoduo.goods.entity.a.a> d;
        if (!com.android.efix.d.c(new Object[0], this, A, false, 23020).f1422a && (d = com.xunmeng.pinduoduo.sku_checkout.i.e.d(this.C.aa())) != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(d);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.goods.entity.a.a aVar = (com.xunmeng.pinduoduo.goods.entity.a.a) V.next();
                EventTrackSafetyUtils.Builder impr = EventTrackSafetyUtils.with(getContext()).pageElSn(com.xunmeng.pinduoduo.basekit.commonutil.b.a(aVar.f15786a)).impr();
                if (aVar.b != null) {
                    for (Map.Entry<String, String> entry : aVar.b.entrySet()) {
                        impr.append(entry.getKey(), entry.getValue());
                    }
                }
                impr.track();
            }
        }
    }

    private void ej() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12412).f1422a || !this.C.cn() || this.C.bJ() == null) {
            return;
        }
        com.xunmeng.pinduoduo.sku.e.a.d(this.C.aZ().c, this.C.bJ().getGoods_id(), this.C.bJ().getSku_id());
    }

    private void ek() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12417).f1422a) {
            return;
        }
        Message0 message0 = new Message0("checkout_close_checkout_dialog");
        message0.put("order_sn", this.C.aZ().S);
        message0.put("goods_id", this.C.aZ().d);
        if (this.C.bJ() != null) {
            message0.put("sku_id", this.C.bJ().getSku_id());
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.aR()) {
            this.C.cm(message0);
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.bT()) {
            if (this.C.bJ() != null) {
                message0.put("current_sku_entity", this.C.bJ());
            }
            message0.put("merchant_promotion_price", Long.valueOf(com.xunmeng.pinduoduo.aop_defensor.p.c((Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.C).h(f.f21643a).h(g.f21645a).h(h.f21709a).j(0L))));
        }
        MessageCenter.getInstance().send(message0);
        AMNotification.get().broadcast("checkout_close_checkout_dialog", message0.payload);
    }

    private void el(Map<String, EasyTransitionOptions.ViewAttrs> map, SkuItem skuItem) {
        String str;
        boolean z;
        boolean z2;
        String str2;
        String str3;
        if (com.android.efix.d.c(new Object[]{map, skuItem}, this, A, false, 12426).f1422a) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("点击sku大图模式进行选中,选中规格:");
        if (skuItem != null) {
            str = skuItem.desc;
        } else {
            str = com.pushsdk.a.d;
        }
        sb.append(str);
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuWindows", sb.toString());
        String af = this.C.af(skuItem);
        LinkedList linkedList = new LinkedList();
        int q = com.xunmeng.pinduoduo.aop_defensor.l.q(this.C);
        this.C.ae(true, false, skuItem);
        this.C.k = false;
        int R = this.C.R(linkedList, af, true);
        EventTrackSafetyUtils.with(this.cQ).pageElSn(398684).click().track();
        JSONArray aR = aR(linkedList);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(linkedList) > 1) {
            z = true;
        } else {
            z = false;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(linkedList) > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        JSONObject aS = aS(aR, R, q, z, true, z2);
        try {
            str2 = JSONFormatUtils.toJson(map);
        } catch (Exception unused) {
            str2 = com.pushsdk.a.d;
        }
        Activity activity = this.cQ;
        if (activity != null) {
            activity.overridePendingTransition(0, 0);
        }
        Bundle bundle = new Bundle();
        bundle.putString("photo_browse", aS.toString());
        bundle.putString("view_attrs", str2);
        if (skuItem != null) {
            str3 = skuItem.desc;
        } else {
            str3 = null;
        }
        bundle.putString("start_label", str3);
        bundle.putString("goods_name", this.C.an());
        bundle.putString("goods_id", this.C.aq());
        bundle.putString("share_url", this.C.bp());
        Router.build("SkuPhotoBrowseActivity").with(bundle).anim(0, 0).go(this.cQ);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074WO", "0");
    }

    private boolean em() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 23032);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.sku_checkout.i.a.ay() && com.xunmeng.pinduoduo.sku_checkout.j.e.b(this.dw);
    }

    private void eo() {
        boolean z = false;
        if (com.android.efix.d.c(new Object[0], this, A, false, 12564).f1422a) {
            return;
        }
        if (this.dD == null) {
            Activity b = com.xunmeng.pinduoduo.sku.n.o.b(getContext());
            if (b != null) {
                com.xunmeng.pinduoduo.sku_checkout.g.a aVar = this.C;
                com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.d dVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.d(b, aVar, aVar.aZ());
                com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.d_6");
                this.dD = dVar;
            }
            z = true;
        }
        this.dD.m(z);
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.cj() && !this.dS && TextUtils.equals((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.C.aZ()).h(s.f21730a).h(t.f21731a).h(u.f21732a).h(v.f21733a).j(null), "1")) {
            this.dS = true;
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.cu()) {
                HandlerBuilder.getMainHandler(ThreadBiz.Checkout).postDelayed("CheckoutSkuWindows#showGroupPaymentChannelWindows", new Runnable(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.w

                    /* renamed from: a  reason: collision with root package name */
                    private final a f21738a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f21738a.cB();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f21738a = this;
                    }
                }, 200L);
            } else {
                this.C.ax();
            }
        }
    }

    private void ep() {
        boolean z = false;
        if (com.android.efix.d.c(new Object[0], this, A, false, 12575).f1422a) {
            return;
        }
        if (this.dC == null) {
            z = true;
            Activity b = com.xunmeng.pinduoduo.sku.n.o.b(getContext());
            if (b != null) {
                com.xunmeng.pinduoduo.sku_checkout.g.a aVar = this.C;
                com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.b bVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.b(b, aVar, aVar.aZ());
                com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.b_6");
                this.dC = bVar;
            }
        }
        this.dC.h(z);
    }

    private void eq(boolean z) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, A, false, 23050).f1422a && z && !com.xunmeng.pinduoduo.sku_checkout.checkout.b.d.c(this.C.aZ())) {
            aO();
        }
    }

    private boolean er(boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, A, false, 23051);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        RepayWindow repayWindow = this.H;
        return repayWindow != null && repayWindow.bind(this.C.aZ(), z);
    }

    private void es(boolean z, int i) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Integer(i)}, this, A, false, 12615).f1422a) {
            return;
        }
        if (z) {
            this.dO = ScreenUtil.dip2px(0.5f);
        } else {
            this.dO = i;
        }
        ViewGroup.LayoutParams layoutParams = this.dL.getLayoutParams();
        layoutParams.height = this.dO;
        this.dL.setLayoutParams(layoutParams);
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public void D_(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, this, A, false, 12467).f1422a) {
            return;
        }
        this.C.D_(str, str2);
    }

    public View I(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, this, A, false, 12315);
        if (c.f1422a) {
            return (View) c.b;
        }
        return LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c04fe, (ViewGroup) null);
    }

    public void J(View view) {
        boolean z;
        boolean z2;
        if (com.android.efix.d.c(new Object[]{view}, this, A, false, 12319).f1422a) {
            return;
        }
        this.cP = (CheckoutFrameLayout) view.findViewById(R.id.pdd_res_0x7f091552);
        dY();
        this.cN = view.findViewById(R.id.pdd_res_0x7f091418);
        this.cO = view.findViewById(R.id.pdd_res_0x7f091553);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090431);
        if (ea(this.dx) && !em()) {
            z = true;
        } else {
            z = false;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.i.b bVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.i.b(findViewById, this, z);
        this.dd = bVar;
        bVar.l = this;
        View findViewById2 = view.findViewById(R.id.pdd_res_0x7f090432);
        if (ea(this.dx) && !em()) {
            z2 = true;
        } else {
            z2 = false;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.j.b bVar2 = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.j.b(findViewById2, this, z2);
        this.de = bVar2;
        bVar2.f21335a = this;
        this.cV = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.b(view.findViewById(R.id.pdd_res_0x7f090429), this, false, false);
        this.dN = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.b(view.findViewById(R.id.pdd_res_0x7f09042a), this, false, true);
        ((AppBarLayout.b) this.cV.i().getLayoutParams()).c(0);
        this.cV.b = this;
        this.dN.b = this;
        this.dG = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.c(view.findViewById(R.id.pdd_res_0x7f09042d), this);
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.a aVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.a(view.findViewById(R.id.pdd_res_0x7f09112d), this);
        this.dj = aVar;
        aVar.f21432a = this;
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.b bVar3 = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.b(view.findViewById(R.id.pdd_res_0x7f091b87), (ImageView) view.findViewById(R.id.pdd_res_0x7f091241), view.findViewById(R.id.pdd_res_0x7f091653), this);
        this.df = bVar3;
        bVar3.c = this;
        this.dE = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.a(view, this);
        ErrorStateView errorStateView = (ErrorStateView) view.findViewById(R.id.pdd_res_0x7f09011d);
        this.dB = errorStateView;
        errorStateView.setOnRetryListener(this);
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.l.r rVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.l.r(view.findViewById(R.id.pdd_res_0x7f090433), this);
        this.cX = rVar;
        rVar.f21361a = this;
        this.cY = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.l.p(getContext(), (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090428), this);
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.a.r rVar2 = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.a.r(view.findViewById(R.id.pdd_res_0x7f090427), this);
        this.cZ = rVar2;
        rVar2.c = this;
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.c cVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.c(view.findViewById(R.id.pdd_res_0x7f09042c), this);
        this.da = cVar;
        cVar.b = this;
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.h hVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.h(view.findViewById(R.id.pdd_res_0x7f090430), this);
        this.db = hVar;
        hVar.f21273a = this;
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.f.a aVar2 = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.f.a(view.findViewById(R.id.pdd_res_0x7f090563), this);
        this.cU = aVar2;
        aVar2.f21291a = this;
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.f fVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.f(view.findViewById(R.id.pdd_res_0x7f090436), this, false);
        this.cW = fVar;
        fVar.l = this;
        this.dI = (AppBarLayout) view.findViewById(R.id.pdd_res_0x7f0902bb);
        this.cS = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.m.e(view.findViewById(R.id.pdd_res_0x7f090434), this, this.dI, this.cV, this.cW);
        this.cT = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.m.a(getContext(), view.findViewById(R.id.pdd_res_0x7f090435), this);
        this.cS.b = this;
        this.dF = new com.xunmeng.pinduoduo.sku.view.h((ViewGroup) view.findViewById(R.id.pdd_res_0x7f091eca), this);
        this.dH = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.d.a((ViewGroup) view.findViewById(R.id.pdd_res_0x7f091ea7), this);
        this.dT = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.g(getContext(), (TextSwitcher) view.findViewById(R.id.pdd_res_0x7f091653));
        aj();
        ad();
        ak();
        al();
        if (this.dM) {
            dX();
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.b bVar4 = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.b(this, view.findViewById(R.id.pdd_res_0x7f09042f), view.findViewById(R.id.pdd_res_0x7f09042e), this.dh, this.dd.i(), this);
        this.dc = bVar4;
        bVar4.c = this;
        this.dL = view.findViewById(R.id.pdd_res_0x7f090830);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.c.a.InterfaceC0864a
    public boolean K() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12329);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.sku.n.o.a(this.cQ);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void L() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12330).f1422a) {
            return;
        }
        this.dE.a();
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void M(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, A, false, 12332).f1422a) {
            return;
        }
        this.dE.b(str);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void N() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12333).f1422a) {
            return;
        }
        this.dE.c();
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c, com.xunmeng.pinduoduo.sku.l.a
    public Window O() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12466);
        if (c.f1422a) {
            return (Window) c.b;
        }
        return getWindow();
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void Q() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12335).f1422a) {
            return;
        }
        d(null);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void R() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12336).f1422a) {
            return;
        }
        aP(false);
        d(null);
        eb();
    }

    public void S() {
        Activity activity;
        if (!com.android.efix.d.c(new Object[0], this, A, false, 12337).f1422a && (activity = this.cQ) != null) {
            activity.finish();
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public PageStack T() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12340);
        if (c.f1422a) {
            return (PageStack) c.b;
        }
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity instanceof BaseActivity) {
            return ((BaseActivity) ownerActivity).getPageStack();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void U(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, SkuEntity skuEntity, boolean z) {
        boolean z2 = true;
        if (com.android.efix.d.c(new Object[]{bVar, skuEntity, new Byte(z ? (byte) 1 : (byte) 0)}, this, A, false, 12342).f1422a) {
            return;
        }
        this.cS.j(com.xunmeng.pinduoduo.sku_checkout.i.e.l(this.C.aa(), bVar), bVar, z);
        if (bVar.au("receive_method_none", 0) != 1) {
            if (bVar.z == null) {
                this.cV.m(bVar.p, false);
                this.dN.m(bVar.p, false);
                if (bVar.p != null) {
                    if (bVar.p.v != 1) {
                        z2 = false;
                    }
                    es(z2, ScreenUtil.dip2px(8.0f));
                }
            }
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.f fVar = this.cW;
            if (fVar != null) {
                fVar.n(bVar.z, false);
            }
        }
        this.dj.e(bVar.B, bVar.ax());
        this.cX.b(bVar.u);
        this.cY.b(bVar.v);
        this.cZ.e(this.C, bVar.w);
        this.da.c(bVar.x, bVar.ax());
        this.db.b(bVar);
        this.cU.b(bVar.m, this.C.bJ());
        this.df.b = this.C.aZ();
        this.df.n(com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aC(bVar));
        this.df.o(com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aD(bVar));
        this.dH.p(com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aP(bVar.m), bVar.ax());
        ed(bVar, skuEntity);
        Y();
        if (z && this.C.h != null && this.C.h.v() > 130) {
            this.dQ = com.xunmeng.pinduoduo.sku_checkout.i.a.bU();
            ef();
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void V(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        if (com.android.efix.d.c(new Object[]{bVar}, this, A, false, 12343).f1422a) {
            return;
        }
        this.cT.m = this.dk;
        List<com.xunmeng.pinduoduo.checkout_core.data.a.b> ch = this.C.ch(bVar);
        boolean cj = this.C.cj(bVar);
        AppBarLayout.b bVar2 = (AppBarLayout.b) this.cV.i().getLayoutParams();
        if (cj && (ch == null || com.xunmeng.pinduoduo.aop_defensor.l.u(ch) == 0)) {
            z = true;
        } else {
            z = false;
        }
        if (!cj && (this.cT.r() == null || com.xunmeng.pinduoduo.aop_defensor.l.u(this.cT.r()) == 0)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (bVar.at("disable_service_tag_from_goods_detail", 0L) == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3 && !z && !z2) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (z4) {
            this.cS.m(0);
            this.cT.q(8);
        } else {
            this.cT.q(0);
            this.cS.m(8);
            this.cT.s(cj, ch);
        }
        if (this.dM) {
            if (!this.dP) {
                this.dP = true;
                bVar2.c(0);
                this.cV.i().setLayoutParams(bVar2);
                ec();
                return;
            }
            if (bVar2.d() == 3) {
                this.cV.i().setMinimumHeight(this.dN.e());
                this.cV.i().setLayoutParams(bVar2);
            }
            if (this.cS.i().getVisibility() == 0) {
                com.xunmeng.pinduoduo.sku_checkout.checkout.components.m.e eVar = this.cS;
                if (this.cV.i().getHeight() == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                eVar.l(z5);
            }
            if (this.cT.i().getVisibility() == 0) {
                this.cT.w(this.cV.i().getHeight() == 0);
            }
        } else if (z4) {
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a aVar = bVar.p;
            if (aVar != null && aVar.v == 1) {
                bVar2.c(0);
            } else {
                bVar2.c(1);
            }
        } else {
            bVar2.c(0);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void W() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12351).f1422a) {
            return;
        }
        this.dH.p(com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aP(this.C.aZ().m), this.C.aZ().ax());
        if (this.dH.f) {
            this.dT.k(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void X() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.i.b bVar;
        if (!com.android.efix.d.c(new Object[0], this, A, false, 12355).f1422a && (bVar = this.dd) != null) {
            bVar.C();
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void Y() {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.d dVar;
        if (com.android.efix.d.c(new Object[0], this, A, false, 12356).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.b bVar = this.dC;
        if (bVar != null && bVar.isShowing()) {
            this.dC.h(false);
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.h() && (dVar = this.dD) != null && dVar.isShowing()) {
            this.dD.m(false);
        }
        RepayWindow repayWindow = this.H;
        if (repayWindow != null && repayWindow.isShowing()) {
            er(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void a(com.xunmeng.pinduoduo.goods.model.z zVar, com.xunmeng.pinduoduo.goods.model.aa aaVar, com.xunmeng.pinduoduo.interfaces.c cVar) {
        if (com.android.efix.d.c(new Object[]{zVar, aaVar, cVar}, this, A, false, 12361).f1422a) {
            return;
        }
        this.cR = zVar;
        this.C.r(aaVar, cVar);
        this.C.s(zVar);
        ee();
        this.dr = com.xunmeng.pinduoduo.sku_checkout.i.e.a(aaVar);
        this.ds = com.xunmeng.pinduoduo.sku.n.k.G(aaVar);
        this.dt = com.xunmeng.pinduoduo.sku.n.k.E(aaVar);
        this.du = com.xunmeng.pinduoduo.sku.n.k.I(aaVar);
        this.dv = com.xunmeng.pinduoduo.sku.n.k.C(aaVar);
        this.di.i = this.dr;
        this.di.j = this.ds;
        this.di.k = this.dt;
        this.di.l = this.du;
        this.di.m = this.dv;
        this.di.p = this.dy;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void aA(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, A, false, 12401).f1422a) {
            return;
        }
        this.dd.A(str);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void aC() {
        com.xunmeng.pinduoduo.sku_checkout.a.i iVar;
        if (!com.android.efix.d.c(new Object[0], this, A, false, 12402).f1422a && (iVar = this.di) != null) {
            iVar.notifyDataSetChanged();
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void aD(int i) {
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, A, false, 12403).f1422a && i > 0) {
            this.dd.j.b(i, true);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void aE(long j, long j2) {
        if (!com.android.efix.d.c(new Object[]{new Long(j), new Long(j2)}, this, A, false, 12404).f1422a && j2 > 0 && j > 0 && j >= j2) {
            this.dd.j.setMaxNumber(j);
            this.dd.j.setMinNumber(j2);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public long aF() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12405);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        return this.dd.j.getMaxNumber();
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public void aG(int i) {
        boolean z;
        boolean z2 = true;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, A, false, 12469).f1422a) {
            return;
        }
        this.dw = i;
        this.di.x(ea(this.dx), i);
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.i.b bVar = this.dd;
        if (ea(this.dx) && !em()) {
            z = true;
        } else {
            z = false;
        }
        bVar.q(z);
        this.de.m((!ea(this.dx) || em()) ? false : false);
        ee();
        eg();
        ed(this.C.aZ(), this.C.bJ());
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.cs()) {
            bl(this.C.aZ());
            cv(false);
        }
        this.C.y();
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public long aH() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12406);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        return this.dd.j.getMinNumber();
    }

    public void aI() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12409).f1422a) {
            return;
        }
        if (getWindow() != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(getWindow().getDecorView(), AnimationItem.TYPE_ALPHA, 0.0f, 1.0f);
            ofFloat.setDuration(300L);
            ofFloat.start();
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.cM, "translationY", ScreenUtil.getDisplayHeight(), 0.0f);
        ofFloat2.setDuration(300L);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.sku_checkout.a.6

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21034a;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (com.android.efix.d.c(new Object[]{animator}, this, f21034a, false, 12300).f1422a) {
                    return;
                }
                a.this.G = false;
                a.this.E = true;
                a.this.F = false;
                a aVar = a.this;
                aVar.D = aVar.bF();
            }
        });
        ofFloat2.start();
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public String aJ() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12413);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.dd.r();
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void aK() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12414).f1422a) {
            return;
        }
        this.dG.b(this.C.aZ().m);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void aL() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12415).f1422a) {
            return;
        }
        this.dT.h(this.C.bJ() != null, this.C.aZ());
    }

    public void aN(View view) {
        String str;
        String str2;
        if (com.android.efix.d.c(new Object[]{view}, this, A, false, 12420).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuWindows", "关闭极速付sku面板");
        dismiss();
        ao();
        List<ISkuManager.d> list = this.f9do;
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                ISkuManager.d dVar = (ISkuManager.d) V.next();
                if (dVar != null) {
                    dVar.d();
                }
            }
        }
        Map<String, String> pageMap = NewEventTrackerUtils.getPageMap("sku_btn", "close_btn");
        com.xunmeng.pinduoduo.goods.model.z zVar = this.cR;
        if (zVar != null) {
            str = String.valueOf(zVar.getHasLocalGroup());
        } else {
            str = "0";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "has_local_group", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_el_sn", "98835");
        if (this.C.bJ() != null) {
            str2 = this.C.bJ().getSku_id();
        } else {
            str2 = com.pushsdk.a.d;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "sku_id", str2);
        ICommentTrack iCommentTrack = this.dq;
        if (iCommentTrack != null && iCommentTrack.getExtraParams() != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "exps", this.dq.getExtraParams());
        }
        EventTrackSafetyUtils.trackEvent(this.cQ, EventStat.Event.GOODS_SKU_BTN_CLICK, pageMap);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.b.a, com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public boolean aO() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12421);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.C.bm()) {
            com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuWindows", "点击立即支付前端拦截：未选全sku规格");
            int V = this.C.V();
            if (this.di.u()) {
                if (this.di.n && V > 1) {
                    bc(V + 1);
                } else if (!this.di.n && V > 0) {
                    bc(V + 1);
                } else {
                    bc(V);
                }
            } else {
                bc(V);
            }
            return false;
        } else if (this.C.bN()) {
            com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuWindows", "点击立即支付:使用以旧换新");
            return false;
        } else if (!this.C.Y()) {
            com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuWindows", "点击立即支付前端拦截：未同意服务协议");
            bd();
            return false;
        } else {
            return this.C.av();
        }
    }

    public void aP(boolean z) {
        Window window;
        int i;
        Drawable colorDrawable;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, A, false, 12586).f1422a || (window = getWindow()) == null) {
            return;
        }
        if (this.dV == null) {
            this.dV = window.getDecorView().getBackground();
        }
        View view = this.cN;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        View decorView = window.getDecorView();
        if (z) {
            colorDrawable = this.dV;
        } else {
            colorDrawable = new ColorDrawable(0);
        }
        decorView.setBackgroundDrawable(colorDrawable);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.h.b.a
    public String aQ() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12425);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.C.bM();
    }

    public JSONArray aR(List<com.xunmeng.pinduoduo.sku_checkout.entity.r> list) {
        com.xunmeng.pinduoduo.sku_service.entity.a priceDisplay;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, A, false, 12430);
        if (c.f1422a) {
            return (JSONArray) c.b;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.sku_checkout.entity.r rVar = (com.xunmeng.pinduoduo.sku_checkout.entity.r) V.next();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, rVar.f21642a);
                jSONObject.put("label", rVar.b);
                jSONObject.put("price", rVar.c);
                SkuEntity skuEntity = rVar.d;
                if (!this.C.bG() && skuEntity != null && (priceDisplay = skuEntity.getPriceDisplay()) != null) {
                    try {
                        jSONObject.put("price_display", new JSONObject(JSONFormatUtils.toJson(priceDisplay)));
                    } catch (Exception e) {
                        Logger.e("CheckoutSkuWindows", e);
                    }
                }
                jSONObject.put("share_label", rVar.e);
                jSONObject.put("sku_id", rVar.f);
                jSONArray.put(jSONObject);
            } catch (JSONException unused) {
            }
        }
        return jSONArray;
    }

    public JSONObject aS(JSONArray jSONArray, int i, int i2, boolean z, boolean z2, boolean z3) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jSONArray, new Integer(i), new Integer(i2), new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, A, false, 12432);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("browse_items", jSONArray);
            jSONObject.put("current_index", i);
            if (i2 != 0) {
                jSONObject.put("identify", i2);
            }
            jSONObject.put("show_indicator", z);
            jSONObject.put("show_label", z2);
            jSONObject.put("is_loop", z3);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void aT(Set<String> set) {
        if (com.android.efix.d.c(new Object[]{set}, this, A, false, 12434).f1422a) {
            return;
        }
        this.dd.v(set);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void aU() {
        List<ISkuManager.d> list;
        if (!com.android.efix.d.c(new Object[0], this, A, false, 12438).f1422a && (list = this.f9do) != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                ISkuManager.d dVar = (ISkuManager.d) V.next();
                if (dVar != null) {
                    dVar.p();
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void aV() {
        List<ISkuManager.d> list;
        if (!com.android.efix.d.c(new Object[0], this, A, false, 12440).f1422a && (list = this.f9do) != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                ISkuManager.d dVar = (ISkuManager.d) V.next();
                if (dVar != null) {
                    dVar.r();
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void aW(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, A, false, 12441).f1422a) {
            return;
        }
        this.dd.E(z);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public Context aX() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12443);
        if (c.f1422a) {
            return (Context) c.b;
        }
        return getContext();
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void aY(long j, CombineGroup combineGroup) {
        if (com.android.efix.d.c(new Object[]{new Long(j), combineGroup}, this, A, false, 12444).f1422a) {
            return;
        }
        this.dF.g(j, combineGroup, this.C.bH());
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void aZ(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, A, false, 12446).f1422a) {
            return;
        }
        this.de.e(this.C.aZ(), this.C.aV(), z);
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public com.xunmeng.pinduoduo.goods.model.aa aa() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12472);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.model.aa) c.b;
        }
        return this.C.aa();
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void ab(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, A, false, 12358).f1422a) {
            return;
        }
        this.dc.d(bVar);
    }

    public void ac(Activity activity, Bundle bundle) {
        com.xunmeng.pinduoduo.sku.b.a aVar;
        if (com.android.efix.d.c(new Object[]{activity, bundle}, this, A, false, 12365).f1422a) {
            return;
        }
        this.cQ = activity;
        View I = I(activity);
        this.cM = I;
        setContentView(I);
        J(this.cM);
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(18);
            window.setWindowAnimations(0);
            ViewGroup.LayoutParams layoutParams = this.cM.getLayoutParams();
            layoutParams.width = ScreenUtil.getDisplayWidth(getContext());
            this.cM.setLayoutParams(layoutParams);
            window.setGravity(80);
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
        }
        this.dq = (ICommentTrack) Router.build("ICommentTrack").getModuleService(ICommentTrack.class);
        com.xunmeng.pinduoduo.sku_checkout.g.a aVar2 = new com.xunmeng.pinduoduo.sku_checkout.g.a(this.dy, this.cQ, this);
        this.C = aVar2;
        aVar2.aZ().O = bundle;
        an();
        if (!com.xunmeng.pinduoduo.sku_checkout.i.a.j() && (aVar = this.dy) != null) {
            aVar.o(this.dd.i(), com.xunmeng.pinduoduo.sku_checkout.i.a.j());
        }
    }

    public void ad() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12370).f1422a) {
            return;
        }
        this.cN.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.ak

            /* renamed from: a  reason: collision with root package name */
            private final a f21075a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f21075a.aN(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21075a = this;
            }
        });
        IconSVGView iconSVGView = (IconSVGView) this.cM.findViewById(R.id.pdd_res_0x7f090c0f);
        iconSVGView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.al

            /* renamed from: a  reason: collision with root package name */
            private final a f21076a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f21076a.aM(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21076a = this;
            }
        });
        iconSVGView.setContentDescription(ImString.get(R.string.app_sku_checkout_talk_back_close));
        IconSVGView iconSVGView2 = (IconSVGView) this.cM.findViewById(R.id.pdd_res_0x7f090c10);
        iconSVGView2.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.am

            /* renamed from: a  reason: collision with root package name */
            private final a f21077a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f21077a.aM(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21077a = this;
            }
        });
        iconSVGView2.setContentDescription(ImString.get(R.string.app_sku_checkout_talk_back_close));
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public void ae(Boolean bool, boolean z, SkuItem... skuItemArr) {
        if (com.android.efix.d.c(new Object[]{bool, new Byte(z ? (byte) 1 : (byte) 0), skuItemArr}, this, A, false, 12502).f1422a) {
            return;
        }
        this.C.ae(bool, z, skuItemArr);
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public String af(SkuItem skuItem) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuItem}, this, A, false, 12511);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.C.af(skuItem);
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public String ag(SkuItem skuItem) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{skuItem}, this, A, false, 12512);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.C.ag(skuItem);
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public void ah(Map<String, EasyTransitionOptions.ViewAttrs> map, SkuItem skuItem) {
        if (com.android.efix.d.c(new Object[]{map, skuItem}, this, A, false, 12514).f1422a) {
            return;
        }
        el(map, skuItem);
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public boolean ai() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12515);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.C.ai();
    }

    public void aj() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12372).f1422a) {
            return;
        }
        this.cL = this.cM.findViewById(R.id.pdd_res_0x7f091e1c);
        ef();
    }

    public void ak() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12375).f1422a) {
            return;
        }
        this.dh = (RecyclerView) this.cM.findViewById(R.id.pdd_res_0x7f091328);
    }

    public void al() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12378).f1422a) {
            return;
        }
        this.dg = com.xunmeng.pinduoduo.sku.o.g(this.cM).e(new KeyboardAwareLinearLayout.OnKeyboardChangedListener(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.d

            /* renamed from: a  reason: collision with root package name */
            private final a f21528a;

            @Override // com.xunmeng.pinduoduo.ui.widget.KeyboardAwareLinearLayout.OnKeyboardChangedListener
            public void onChanged(boolean z) {
                this.f21528a.cF(z);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21528a = this;
            }
        });
    }

    public void am() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12379).f1422a) {
            return;
        }
        this.dd.x();
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.f fVar = this.cW;
        if (fVar != null) {
            fVar.s();
            this.cS.e.s();
        }
    }

    public void an() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12381).f1422a) {
            return;
        }
        eg();
        this.C.w(1L);
        com.xunmeng.pinduoduo.sku_checkout.a.i iVar = new com.xunmeng.pinduoduo.sku_checkout.a.i(this.cQ, this, this);
        this.di = iVar;
        iVar.x(ea(this.dx), this.dw);
        this.dh.setAdapter(this.di);
        this.dh.setLayoutManager(new LinearLayoutManager(getContext()));
        this.dh.setFocusableInTouchMode(false);
        RecyclerView recyclerView = this.dh;
        com.xunmeng.pinduoduo.sku_checkout.a.i iVar2 = this.di;
        new ImpressionTracker(new RecyclerViewTrackableManager(recyclerView, iVar2, iVar2)).startTracking();
        setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.xunmeng.pinduoduo.sku_checkout.a.5

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21033a;

            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{dialogInterface, new Integer(i), keyEvent}, this, f21033a, false, 12299);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                if (i == 4 && keyEvent.getAction() == 1) {
                    a.this.ao();
                }
                return false;
            }
        });
        this.cP.setListener(new CheckoutFrameLayout.a(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.e
            private final a b;

            @Override // com.xunmeng.pinduoduo.checkout_core.widget.layout.CheckoutFrameLayout.a
            public boolean a(View view) {
                return this.b.cE(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    public void ao() {
        List<ISkuManager.d> list;
        if (!com.android.efix.d.c(new Object[0], this, A, false, 12384).f1422a && (list = this.f9do) != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                ISkuManager.d dVar = (ISkuManager.d) V.next();
                if (dVar != null) {
                    dVar.k();
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void ap(List<String> list, Map<String, List<SkuItem>> map, List<SkuEntity> list2, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar, com.xunmeng.pinduoduo.sku.oldForNew.a aVar2) {
        List list3;
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{list, map, list2, aVar, aVar2}, this, A, false, 12389).f1422a) {
            return;
        }
        this.dm = map;
        this.dn = list2;
        if (!list.isEmpty() && (list3 = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(map, (String) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0))) != null && !list3.isEmpty()) {
            SkuSection g = com.xunmeng.pinduoduo.sku.n.t.g(this.C.aa());
            com.xunmeng.pinduoduo.sku_checkout.a.i iVar = this.di;
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.ad() && g != null && g.getSkuPriceShow() == 1) {
                z = true;
            }
            iVar.d = z;
            com.xunmeng.pinduoduo.sku_checkout.a.i iVar2 = this.di;
            com.xunmeng.pinduoduo.sku_checkout.g.a aVar3 = this.C;
            iVar2.q(aVar3, list, map, list2, aVar3.aZ().D, this.C.aZ().B, this.C.aZ().C);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public String aq() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12474);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.C.aq();
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public String ar() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12475);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.C.ar();
    }

    @Override // com.xunmeng.pinduoduo.sku.l.a
    public String as() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12618);
        if (c.f1422a) {
            return (String) c.b;
        }
        return com.xunmeng.pinduoduo.sku.l.b.a(this);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void at() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12392).f1422a) {
            return;
        }
        this.di.r(this.dm, this.dn, this.C.aZ().D, this.C.aZ().B, this.C.aZ().C);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void av(int i) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar;
        Set<Map.Entry<String, JsonElement>> entrySet;
        boolean z;
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, A, false, 12394).f1422a && (aVar = this.C.aZ().m) != null) {
            JsonElement jsonElement = aVar.C;
            if ((jsonElement instanceof JsonObject) && (entrySet = ((JsonObject) jsonElement).entrySet()) != null && !entrySet.isEmpty()) {
                for (Map.Entry<String, JsonElement> entry : entrySet) {
                    if (entry != null && TextUtils.equals("after_discount_price", entry.getKey()) && entry.getValue() != null) {
                        if (i == 1005) {
                            z = true;
                        } else {
                            z = false;
                        }
                        long j = 0;
                        try {
                            j = entry.getValue().getAsLong();
                        } catch (Exception e) {
                            Logger.e("CheckoutSkuWindows", e);
                        }
                        this.di.e = z;
                        this.di.f = j;
                        this.di.g = true;
                    }
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void aw(CharSequence charSequence, CharSequence charSequence2) {
        com.xunmeng.pinduoduo.sku.b.a aVar;
        if (com.android.efix.d.c(new Object[]{charSequence, charSequence2}, this, A, false, 12396).f1422a) {
            return;
        }
        this.dd.s(charSequence, charSequence2);
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.j() && (aVar = this.dy) != null) {
            aVar.o(this.dd.i(), com.xunmeng.pinduoduo.sku_checkout.i.a.j());
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void ax(String str, SkuIcon skuIcon) {
        if (com.android.efix.d.c(new Object[]{str, skuIcon}, this, A, false, 12398).f1422a) {
            return;
        }
        this.dd.t(str, skuIcon);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void ay(int i, CharSequence charSequence) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), charSequence}, this, A, false, 12399).f1422a) {
            return;
        }
        this.dd.u(i, charSequence);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void az(SkuItem skuItem, String str, String str2) {
        if (com.android.efix.d.c(new Object[]{skuItem, str, str2}, this, A, false, 12400).f1422a) {
            return;
        }
        this.dd.z(skuItem, str, str2);
        this.dc.e(str);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void bA(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, A, false, 12516).f1422a) {
            return;
        }
        this.C.X(z);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void bB() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12518).f1422a) {
            return;
        }
        this.C.bP(false);
    }

    @Override // com.xunmeng.pinduoduo.sku.view.h.a
    public void bC() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12590).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b v = bc.v(this.C.aZ(), 17);
        if (v == null) {
            v = bc.v(this.C.aZ(), 12);
        }
        if (v != null && !v.b.isBanned) {
            bc.x(this.C.aZ(), v, false);
        } else {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074Yf", "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void bD(final b.InterfaceC0868b interfaceC0868b) {
        if (com.android.efix.d.c(new Object[]{interfaceC0868b}, this, A, false, 12520).f1422a) {
            return;
        }
        String aq = this.C.aq();
        Activity bK = bK();
        String str = com.pushsdk.a.d;
        if (bK != null && aq != null) {
            String str2 = null;
            SkuEntity bJ = this.C.bJ();
            if (bJ != null) {
                str2 = bJ.getSku_id();
            }
            com.xunmeng.pinduoduo.sku_service.helper.a T = new com.xunmeng.pinduoduo.sku_service.helper.a(bK, aq, "old_for_new_v2").P(new ISkuManager.b() { // from class: com.xunmeng.pinduoduo.sku_checkout.a.10

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f21029a;

                @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.b, com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
                public boolean b(ISkuManager.c cVar) {
                    int i = 0;
                    com.android.efix.e c = com.android.efix.d.c(new Object[]{cVar}, this, f21029a, false, 12311);
                    if (c.f1422a) {
                        return ((Boolean) c.b).booleanValue();
                    }
                    b.InterfaceC0868b interfaceC0868b2 = interfaceC0868b;
                    if (interfaceC0868b2 != null) {
                        interfaceC0868b2.b(a.this.B.getSkuManager().getSelectedSku(), a.this.B.getSkuManager().getSelectedNumber());
                    }
                    Map<String, SkuItem> selectedSkuList = a.this.B.getSkuManager().getSelectedSkuList();
                    SkuItem[] skuItemArr = null;
                    if (selectedSkuList != null) {
                        skuItemArr = new SkuItem[selectedSkuList.values().size()];
                        for (SkuItem skuItem : selectedSkuList.values()) {
                            skuItemArr[i] = skuItem;
                            i++;
                        }
                    }
                    a.this.C.bY(a.this.B.getSkuManager().getSelectedNumber(), skuItemArr);
                    return true;
                }
            }).T(this.C.t());
            if (str2 != null) {
                str = str2;
            }
            INewSkuHelper ac = T.S(str).ac();
            this.B = ac;
            ac.exec(true);
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074X2", "0");
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public CharSequence bE(boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, A, false, 12525);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        return this.C.W(false, z);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public int bF() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12527);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.D == 0) {
            this.D = this.cO.getHeight();
        }
        return this.D;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void bG(com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, A, false, 12531).f1422a) {
            return;
        }
        this.dj.c(aVar);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void bH() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12532).f1422a) {
            return;
        }
        this.cS.j(com.xunmeng.pinduoduo.sku_checkout.i.e.l(this.C.aa(), this.C.aZ()), this.C.aZ(), true);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public long bI() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12533);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        RepayWindow repayWindow = this.H;
        if (repayWindow != null) {
            return repayWindow.getCurrentLeftTime();
        }
        return 0L;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void bJ() {
        RepayWindow repayWindow;
        if (!com.android.efix.d.c(new Object[0], this, A, false, 12534).f1422a && (repayWindow = this.H) != null && repayWindow.isShowing()) {
            this.H.dismiss();
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public Activity bK() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12536);
        if (c.f1422a) {
            return (Activity) c.b;
        }
        return getOwnerActivity();
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public boolean bL() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12538);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        RepayWindow repayWindow = this.H;
        return repayWindow != null && repayWindow.isShowing();
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.b.a, com.xunmeng.pinduoduo.sku_checkout.checkout.components.m.e.a
    public void bM() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12552).f1422a) {
            return;
        }
        this.C.at();
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.b.a, com.xunmeng.pinduoduo.sku_checkout.checkout.components.m.e.a
    public void bN(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, A, false, 12553).f1422a) {
            return;
        }
        if (this.C.aZ().at("disable_address_popup", 0L) == 1) {
            this.C.at();
        } else {
            this.C.aK(str);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.b.a
    public void bO(JSONObject jSONObject, String str) {
        if (com.android.efix.d.c(new Object[]{jSONObject, str}, this, A, false, 12554).f1422a) {
            return;
        }
        this.C.aL(jSONObject, str);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.b.a, com.xunmeng.pinduoduo.sku_checkout.checkout.components.m.e.a
    public void bP(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, this, A, false, 12555).f1422a) {
            return;
        }
        this.C.aw(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.b.a, com.xunmeng.pinduoduo.sku_checkout.checkout.components.m.e.a
    public void bQ(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, A, false, 12556).f1422a) {
            return;
        }
        ActivityToastUtil.showActivityToastWithWindow(getContext(), O(), str);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.i.b.a
    public void bR(String str, String str2, String str3) {
        boolean z;
        boolean z2;
        if (com.android.efix.d.c(new Object[]{str, str2, str3}, this, A, false, 12557).f1422a || TextUtils.isEmpty(str)) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        int R = this.C.R(linkedList, str, false);
        if (R == -1) {
            com.xunmeng.pinduoduo.aop_defensor.l.C(linkedList, 0, new com.xunmeng.pinduoduo.sku_checkout.entity.r(str, ImString.getString((int) R.string.app_sku_checkout_default_goods_tip), null));
        }
        int q = com.xunmeng.pinduoduo.aop_defensor.l.q(this.C);
        EventTrackSafetyUtils.with(this.cQ).pageElSn(398684).click().track();
        JSONArray aR = aR(linkedList);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(linkedList) > 1) {
            z = true;
        } else {
            z = false;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(linkedList) > 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        JSONObject aS = aS(aR, R, q, z, true, z2);
        Activity activity = this.cQ;
        if (activity != null) {
            activity.overridePendingTransition(0, 0);
        }
        Bundle bundle = new Bundle();
        bundle.putString("photo_browse", aS.toString());
        bundle.putString("view_attrs", str3);
        bundle.putString("start_label", com.pushsdk.a.d);
        bundle.putString("goods_name", this.C.an());
        bundle.putString("goods_id", this.C.aq());
        bundle.putString("min_price", this.C.ao());
        bundle.putString("share_url", this.C.bp());
        Router.build("SkuPhotoBrowseActivity").with(bundle).anim(0, 0).go(this.cQ);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074WO", "0");
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.i.b.a
    public void bS() {
        com.xunmeng.pinduoduo.sku.b.a aVar;
        if (!com.android.efix.d.c(new Object[0], this, A, false, 12559).f1422a && (aVar = this.dy) != null) {
            aVar.l().n();
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void bU(com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b bVar, String str, boolean z) {
        if (com.android.efix.d.c(new Object[]{bVar, str, new Byte(z ? (byte) 1 : (byte) 0)}, this, A, false, 12562).f1422a) {
            return;
        }
        if (this.C.bm()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Y3", "0");
        } else if (z) {
            en();
        } else {
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.c.a aVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.c.a();
            aVar.c(this.C.aZ(), this);
            com.xunmeng.pinduoduo.sku_checkout.g.a aVar2 = this.C;
            aVar.d(aVar2, aVar2.aZ(), bVar, str);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.a.InterfaceC0869a
    public void bV() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12573).f1422a) {
            return;
        }
        EventTrackSafetyUtils.with(getContext()).pageElSn(4259116).appendSafely("payment_method", bc.k(bc.h(this.C.aZ()))).click().track();
        bc.E(this.C.aZ(), "SKU_PANEL", "SHOW_CHANNEL_LIST", com.pushsdk.a.d);
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.aw()) {
            this.C.aZ().T = false;
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.h()) {
            if (this.C.aZ().t != null) {
                eo();
                return;
            } else {
                ep();
                return;
            }
        }
        ep();
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.c.a
    public void bW(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, A, false, 12581).f1422a) {
            return;
        }
        this.C.cp(z, new com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.a(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.x

            /* renamed from: a  reason: collision with root package name */
            private final a f21739a;

            @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.a
            public void bY(String str, String str2, String str3, boolean z2, boolean z3, boolean z4) {
                this.f21739a.bX(str, str2, str3, z2, z3, z4);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21739a = this;
            }
        });
    }

    public void bX(String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, A, false, 12583).f1422a) {
            return;
        }
        bY(str, str2, str3, z, z2, z3);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.a
    public void bY(String str, String str2, String str3, boolean z, boolean z2, boolean z3) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, A, false, 12585).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuWindows", "实名信息保存成功，自动关闭实名认证弹窗，刷新极速付sku面板界面");
        this.C.bo(str, str2, str3, z, z2, z3);
        eq(z2);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void bZ(String str) {
        PayChannel payChannel;
        if (!com.android.efix.d.c(new Object[]{str}, this, A, false, 12587).f1422a && (payChannel = (PayChannel) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.C.aZ().ax()).h(z.f21741a).j(null)) != null && !TextUtils.equals(payChannel.getChannel(), str)) {
            this.C.cd(payChannel.getChannel(), str, false, true);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void ba() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12447).f1422a) {
            return;
        }
        this.cU.b(this.C.aZ().m, this.C.bJ());
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public boolean bb(List<com.xunmeng.pinduoduo.sku_service.entity.h> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, A, false, 12449);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.dd.I(list);
    }

    public void bc(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, A, false, 12451).f1422a || i < 0) {
            return;
        }
        android.support.v7.widget.aa aaVar = new android.support.v7.widget.aa(getContext()) { // from class: com.xunmeng.pinduoduo.sku_checkout.a.9
            @Override // android.support.v7.widget.aa
            public int n() {
                return -1;
            }
        };
        aaVar.u(i);
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.dh.getLayoutManager();
        if (linearLayoutManager != null) {
            linearLayoutManager.startSmoothScroll(aaVar);
        }
    }

    public void bd() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12453).f1422a) {
            return;
        }
        bc(this.di.getItemCount() - 1);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void be() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12454).f1422a) {
            return;
        }
        bc(this.di.n ? 1 : 0);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bf() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12455).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.b bVar = this.dC;
        if (bVar != null && bVar.isShowing()) {
            this.dC.j(bc.g(this.C.aZ()));
        }
        RepayWindow repayWindow = this.H;
        if (repayWindow != null && repayWindow.isShowing()) {
            this.H.updateSelectedPayMethod(bc.g(this.C.aZ()));
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.paymentchannel.group.d dVar = this.dD;
        if (dVar != null && dVar.isShowing()) {
            this.dD.o(bc.g(this.C.aZ()));
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bh(SkuItem skuItem) {
        com.xunmeng.pinduoduo.sku_checkout.a.i iVar;
        if (com.android.efix.d.c(new Object[]{skuItem}, this, A, false, 12462).f1422a || (iVar = this.di) == null) {
            return;
        }
        iVar.w(skuItem);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bi(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, A, false, 12463).f1422a) {
            return;
        }
        this.df.k(str, this.C.aZ().aZ());
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bj(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar, List<PayButtonContent> list, List<PayButtonContent> list2) {
        if (com.android.efix.d.c(new Object[]{bVar, list, list2}, this, A, false, 12464).f1422a) {
            return;
        }
        this.df.l(bVar, list, list2, this.C.aZ().aZ());
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public Window bk() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12476);
        if (c.f1422a) {
            return (Window) c.b;
        }
        RepayWindow repayWindow = this.H;
        if (repayWindow != null) {
            return repayWindow.getWindow();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bl(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        boolean z;
        String str;
        boolean z2 = false;
        if (com.android.efix.d.c(new Object[]{bVar}, this, A, false, 12478).f1422a) {
            return;
        }
        String str2 = null;
        if (this.dJ) {
            if (bVar != null && !bVar.an("need_refresh", true)) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                if (bVar != null) {
                    bVar.W = bVar.aq("type", -1);
                }
                if (bVar != null) {
                    str = bVar.L;
                } else {
                    str = null;
                }
                this.dd.G(false, str);
            }
        } else {
            this.dd.H(false);
        }
        if (this.dK) {
            if ((bVar == null || bVar.ao("need_refresh", true)) ? true : true) {
                if (bVar != null) {
                    bVar.X = bVar.ap("type", -1);
                }
                if (bVar != null) {
                    str2 = bVar.L;
                }
                this.dd.G(true, str2);
                return;
            }
            return;
        }
        this.dd.H(true);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bn(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, A, false, 12480).f1422a) {
            return;
        }
        this.dd.F(str);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bo(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a aVar, com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, boolean z) {
        boolean z2 = false;
        if (com.android.efix.d.c(new Object[]{aVar, bVar, new Byte(z ? (byte) 1 : (byte) 0)}, this, A, false, 12481).f1422a) {
            return;
        }
        this.cS.j(com.xunmeng.pinduoduo.sku_checkout.i.e.l(this.C.aa(), bVar), bVar, z);
        if (bVar.au("receive_method_none", 0) != 1 && bVar.z == null) {
            this.cV.m(aVar, false);
            this.dN.m(aVar, false);
            if (aVar != null) {
                if (aVar.v == 1) {
                    z2 = true;
                }
                es(z2, ScreenUtil.dip2px(8.0f));
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bp(com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.a aVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.f fVar;
        if (!com.android.efix.d.c(new Object[]{aVar}, this, A, false, 12483).f1422a && aVar != null && (fVar = this.cW) != null) {
            fVar.o(aVar.d);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bq(com.xunmeng.pinduoduo.sku_checkout.checkout.components.l.q qVar) {
        if (com.android.efix.d.c(new Object[]{qVar}, this, A, false, 12484).f1422a) {
            return;
        }
        this.cX.b(qVar);
    }

    @Override // com.xunmeng.pinduoduo.sku.view.h.a
    public void br(final CombineGroup combineGroup) {
        if (com.android.efix.d.c(new Object[]{combineGroup}, this, A, false, 12591).f1422a) {
            return;
        }
        final boolean bH = this.C.bH();
        if (bH) {
            this.C.bI(false);
        }
        com.xunmeng.pinduoduo.sku.n.a.b(this.dd.c, 1, 0, CommandConfig.VIDEO_DUMP, null);
        com.xunmeng.pinduoduo.sku.n.a.b(this.df.e(), 1, 0, CommandConfig.VIDEO_DUMP, new a.InterfaceC0859a(this, combineGroup, bH) { // from class: com.xunmeng.pinduoduo.sku_checkout.ab
            private final a b;
            private final CombineGroup c;
            private final boolean d;

            @Override // com.xunmeng.pinduoduo.sku.n.a.InterfaceC0859a
            public void a() {
                this.b.cA(this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = combineGroup;
                this.d = bH;
            }
        });
        if (!bH) {
            this.dF.k();
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Checkout).postDelayed("SkuSelectWindowImpl#checkoutPinGroup", new Runnable(this, bH) { // from class: com.xunmeng.pinduoduo.sku_checkout.ac

            /* renamed from: a  reason: collision with root package name */
            private final a f21071a;
            private final boolean b;

            @Override // java.lang.Runnable
            public void run() {
                this.f21071a.cz(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21071a = this;
                this.b = bH;
            }
        }, 500L);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bs(AdditionalDisplayVo additionalDisplayVo) {
        if (com.android.efix.d.c(new Object[]{additionalDisplayVo}, this, A, false, 12485).f1422a) {
            return;
        }
        this.cY.b(additionalDisplayVo);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bt(com.xunmeng.pinduoduo.sku_checkout.checkout.components.a.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, A, false, 12487).f1422a) {
            return;
        }
        this.cZ.e(this.C, aVar);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bu(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, A, false, 12489).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.C).h(j.f21713a).h(k.f21723a).h(l.f21724a).j(null) != null) {
            this.db.c(z);
        } else {
            this.da.e(z);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a.c.a.InterfaceC0864a, com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bv(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, A, false, 12490).f1422a) {
            return;
        }
        com.aimi.android.common.util.a.b(getOwnerActivity(), str);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bw(String str, int i) {
        if (com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, A, false, 12491).f1422a) {
            return;
        }
        ActivityToastUtil.showCustomActivityToastWithWindow(getContext(), getWindow(), str, i);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bx(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar, com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar2) {
        if (com.android.efix.d.c(new Object[]{bVar, bVar2}, this, A, false, 12493).f1422a) {
            return;
        }
        this.dj.e(bVar.B, bVar2);
        this.C.bS(bVar2);
        this.da.c(bVar.x, bVar2);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.a.b
    public void by(boolean z, a.C0860a c0860a) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), c0860a}, this, A, false, 12505).f1422a) {
            return;
        }
        this.C.by(z, c0860a);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.a.a
    public void bz(boolean z, com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.a aVar) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), aVar}, this, A, false, 12509).f1422a) {
            return;
        }
        this.C.bz(z, aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cF(boolean z) {
        int i;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Xb\u0005\u0007%s", "0", String.valueOf(z));
        this.dF.m(z);
        if (this.dF.f) {
            com.xunmeng.pinduoduo.sku.view.h hVar = this.dF;
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            hVar.l(i);
        }
        if (z) {
            bn(com.pushsdk.a.d);
            this.df.j(8);
            this.dT.k(false);
            return;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Checkout).post("SkuSelectWindowImpl#SkuInputHelper", new Runnable(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.ag

            /* renamed from: a  reason: collision with root package name */
            private final a f21072a;

            @Override // java.lang.Runnable
            public void run() {
                this.f21072a.cG();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21072a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void ca(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, A, false, 12588).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuWindows", "领取支付优惠后刷新");
        this.C.aZ().aO(1005);
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b bVar2 = (com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar.q).h(aa.f21070a).j(null);
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.k T = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.T(bVar.m);
        if (bVar2 != null) {
            if (T != null && T.c == 1) {
                bVar2.w(false);
                bVar2.f21288a = T.b;
            }
            PlatformPromotionVo ac = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ac(bVar.m);
            if (ac != null && ac.getPromotionStatus() == 1) {
                bVar2.c = false;
                bVar2.b = ac.getNotUse();
            }
        }
        this.C.H();
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void cb() {
        RepayWindow repayWindow;
        if (!com.android.efix.d.c(new Object[0], this, A, false, 12589).f1422a && (repayWindow = this.H) != null && repayWindow.isShowing()) {
            this.H.dismissWithoutRefreshOrder();
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void cc(PayResult payResult) {
        boolean z;
        boolean z2 = true;
        if (com.android.efix.d.c(new Object[]{payResult}, this, A, false, 12592).f1422a || !eh()) {
            return;
        }
        if (this.H == null) {
            Context context = getContext();
            if (context == null) {
                return;
            }
            RepayWindow repayWindow = new RepayWindow(context, this.C.aZ(), this.C, R.style.pdd_res_0x7f11025c);
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.sku_checkout.checkout.components.repay.RepayWindow");
            this.H = repayWindow;
            repayWindow.setListener(this.dW);
            z = true;
        } else {
            z = false;
        }
        if (!this.H.isShowing() && er(true)) {
            try {
                this.H.show();
                if (payResult == null || payResult.errorAction != -32) {
                    z2 = false;
                }
                if (z && !z2) {
                    this.C.bZ(this.H);
                }
            } catch (Exception e) {
                Logger.e("CheckoutSkuWindows", e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void cd() {
        RepayWindow repayWindow;
        if (!com.android.efix.d.c(new Object[0], this, A, false, 12593).f1422a && (repayWindow = this.H) != null && repayWindow.isShowing()) {
            this.H.dismiss();
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void ce(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar) {
        RepayWindow repayWindow;
        if (!com.android.efix.d.c(new Object[]{cVar}, this, A, false, 12595).f1422a && (repayWindow = this.H) != null) {
            repayWindow.updateHuabei(cVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void cf(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar) {
        RepayWindow repayWindow;
        if (!com.android.efix.d.c(new Object[]{cVar}, this, A, false, 12596).f1422a && (repayWindow = this.H) != null) {
            repayWindow.updateCredit(cVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void cg(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar) {
        RepayWindow repayWindow;
        if (!com.android.efix.d.c(new Object[]{cVar}, this, A, false, 12597).f1422a && (repayWindow = this.H) != null) {
            repayWindow.updateHuanTai(cVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.f.a
    public void ch() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12598).f1422a) {
            return;
        }
        this.C.au();
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.j.b.a
    public void ci(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, A, false, 12599).f1422a) {
            return;
        }
        bv(str);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.j.b.a
    public void cj() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12600).f1422a) {
            return;
        }
        this.C.cc();
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.b.a
    public String ck() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12601);
        if (c.f1422a) {
            return (String) c.b;
        }
        return this.C.U();
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.b.a
    public long cl() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12602);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        return this.C.aZ().i;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.b.a
    public void cm() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12603).f1422a) {
            return;
        }
        this.C.cb();
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew.b.a
    public void cn(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, A, false, 12604).f1422a) {
            return;
        }
        this.di.y(z);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.l.r.a
    public void co(com.xunmeng.pinduoduo.checkout_core.data.i iVar) {
        if (com.android.efix.d.c(new Object[]{iVar}, this, A, false, 12605).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.popup.j.w().b("order_service_chooser.html?lego_minversion=5.75.0&lego_ssr_api=/api/pdd_order/get_config/order_service_chooser&lego_type=v8").c("order_service_chooser").f(iVar).r(new com.xunmeng.pinduoduo.popup.highlayer.a.a(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.ad
            private final a b;

            @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
            public void a(JSONObject jSONObject) {
                this.b.cy(jSONObject);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).l().k(true).A(getOwnerActivity());
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.l.o.a
    public void cp(AdditionalDisplayVo additionalDisplayVo) {
        if (com.android.efix.d.c(new Object[]{additionalDisplayVo}, this, A, false, 12606).f1422a) {
            return;
        }
        try {
            com.xunmeng.pinduoduo.popup.j.w().b("additional_service_chooser.html?lego_minversion=5.75.0&lego_ssr_api=/api/pdd_order/get_config/additional_service_chooser&lego_type=v8&rp=0").c("additional_service_chooser").f(additionalDisplayVo).r(new com.xunmeng.pinduoduo.popup.highlayer.a.a(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.ae
                private final a b;

                @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
                public void a(JSONObject jSONObject) {
                    this.b.cx(jSONObject);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            }).l().k(true).A(getOwnerActivity());
        } catch (Exception e) {
            Logger.e("CheckoutSkuWindows", e);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.a.r.a
    public void cq(ConcentratedTransportationVo concentratedTransportationVo) {
        if (com.android.efix.d.c(new Object[]{concentratedTransportationVo}, this, A, false, 12607).f1422a) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("height", ScreenUtil.px2dip(bF()));
            jSONObject.put("checkout_model", new JSONObject(JSONFormatUtils.toJson(this.C.aZ().m)));
            jSONObject.put("morgan_response", new JSONObject(this.C.aZ().L));
            jSONObject.put("gray_for_choose_conso_delivery_type_info", com.xunmeng.pinduoduo.sku_checkout.i.a.Q());
            com.xunmeng.pinduoduo.popup.j.w().b("conso_chooser.html?lego_minversion=5.75.0&lego_ssr_api=/api/pdd_order/get_config/conso_chooser&lego_type=v8&rp=0").c("conso_chooser").e(jSONObject).r(new com.xunmeng.pinduoduo.popup.highlayer.a.a(this) { // from class: com.xunmeng.pinduoduo.sku_checkout.af
                private final a b;

                @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
                public void a(JSONObject jSONObject2) {
                    this.b.cw(jSONObject2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            }).l().k(true).A(getOwnerActivity());
        } catch (Exception e) {
            Logger.e("CheckoutSkuWindows", e);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void cr(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, A, false, 12608).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuWindows", "展示重试页面 isFromPinGroup:" + z);
        this.dA = z;
        this.dB.updateState(ErrorState.FAILED);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.e.a.InterfaceC0876a
    public void cs() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12609).f1422a) {
            return;
        }
        this.dB.updateState(ErrorState.NONE);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.f.a.InterfaceC0865a
    public void ct() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12612).f1422a) {
            return;
        }
        this.C.ck();
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void cu(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, A, false, 12613).f1422a) {
            return;
        }
        if (i <= 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.dL, 8);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.dL, 0);
        this.dO = ScreenUtil.dip2px(i);
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a aVar = this.C.aZ().p;
        if (aVar != null) {
            es(aVar.v == 1, this.dO);
        }
        ViewGroup.LayoutParams layoutParams = this.dL.getLayoutParams();
        layoutParams.height = this.dO;
        this.dL.setLayoutParams(layoutParams);
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void cv(boolean z) {
        int i = 0;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, A, false, 12423).f1422a || !com.xunmeng.pinduoduo.sku_checkout.i.a.bW()) {
            return;
        }
        String str = this.C.aZ().Y;
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.j.b bVar = this.de;
        if (!TextUtils.isEmpty(str)) {
            i = 8;
        }
        bVar.l(i);
        this.dd.o(z);
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void d(GoodsDetailTransition goodsDetailTransition) {
        if (com.android.efix.d.c(new Object[]{goodsDetailTransition}, this, A, false, 12407).f1422a || !com.xunmeng.pinduoduo.sku.n.o.a(this.cQ)) {
            return;
        }
        this.C.y();
        if (!this.E && !this.F) {
            this.F = true;
            show();
            aI();
            EventTrackSafetyUtils.with(this.cQ).pageElSn(398684).impr().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12416).f1422a || this.G) {
            return;
        }
        if (this.C.aZ().O != null) {
            com.xunmeng.pinduoduo.router.preload.d.c(this.C.aZ().O);
            this.C.aZ().O = null;
        }
        this.dS = false;
        this.G = true;
        this.C.D();
        this.dd.L();
        this.cT.v();
        this.dT.l();
        this.df.q();
        this.di.b = true;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Wt", "0");
        Message0 message0 = new Message0(BotMessageConstants.GOODS_DETAIL_DIALOG_SHOW);
        message0.put("show", true);
        Activity activity = this.cQ;
        if (activity != null) {
            message0.put("hashcode", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(activity)));
        }
        MessageCenter.getInstance().send(message0);
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.aI()) {
            this.cM.startAnimation(AnimationUtils.loadAnimation(NewBaseApplication.getContext(), R.anim.pdd_res_0x7f01005f));
        }
        if (getWindow() != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(getWindow().getDecorView(), AnimationItem.TYPE_ALPHA, 1.0f, 0.0f);
            ofFloat.setDuration(300L);
            ofFloat.start();
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.cM, "translationY", 0.0f, ScreenUtil.getDisplayHeight());
        ofFloat2.setDuration(300L);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.sku_checkout.a.7

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21035a;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (com.android.efix.d.c(new Object[]{animator}, this, f21035a, false, 12301).f1422a) {
                    return;
                }
                a.this.E = false;
                if (com.xunmeng.pinduoduo.sku.n.o.a(a.this.getContext())) {
                    a.super.dismiss();
                    a.this.aP(true);
                }
            }
        });
        ofFloat2.start();
        com.xunmeng.pinduoduo.basekit.util.v.a(this.cQ, this.cM);
        List<ISkuManager.d> list = this.f9do;
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                ISkuManager.d dVar = (ISkuManager.d) V.next();
                if (dVar != null) {
                    dVar.c();
                }
            }
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a aVar = this.C.aZ().q;
        if (aVar != null && aVar.b) {
            com.xunmeng.pinduoduo.sku.e.a.c(this.C.aZ().d, "sku_refresh_coupon");
            aVar.b = false;
        } else if (this.C.o) {
            com.xunmeng.pinduoduo.sku.e.a.c(this.C.aZ().d, "sku_sold_out");
            this.C.o = false;
        }
        ek();
        ej();
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{motionEvent}, this, A, false, 12368);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.sku.o oVar = this.dg;
        if (oVar != null && oVar.c && this.dd.y(motionEvent) && this.cW.t(motionEvent) && this.cS.e.t(motionEvent)) {
            com.xunmeng.pinduoduo.basekit.util.v.a(getContext(), this.cM);
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception e) {
            Logger.e("CheckoutSkuWindows", e);
            return false;
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void e() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12408).f1422a) {
            return;
        }
        dismiss();
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void f(ISkuManager.d dVar, ISkuManager iSkuManager) {
        if (com.android.efix.d.c(new Object[]{dVar, iSkuManager}, this, A, false, 12457).f1422a) {
            return;
        }
        this.dp = iSkuManager;
        if (dVar == null) {
            return;
        }
        if (this.f9do == null) {
            this.f9do = new LinkedList();
        }
        if (!this.f9do.contains(dVar)) {
            this.f9do.add(dVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public SkuEntity g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12459);
        if (c.f1422a) {
            return (SkuEntity) c.b;
        }
        return this.C.ak();
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public long i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12460);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        return this.C.al();
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.a.InterfaceC0863a
    public boolean isOrdering() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12611);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.C.bD();
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void j() {
        View view;
        if (!com.android.efix.d.c(new Object[0], this, A, false, 12495).f1422a && (view = this.cM) != null && view.getLayoutParams() != null) {
            this.cM.getLayoutParams().width = ScreenUtil.getDisplayWidth(getContext());
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void k(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, A, false, 12498).f1422a) {
            return;
        }
        this.C.am(z);
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void n(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, A, false, 12616).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.b.a(this, str);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12610).f1422a) {
            return;
        }
        if (this.C.aV()) {
            this.C.J(this.dA);
        } else {
            this.C.H();
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void q(LinkedList<Pair<String, String>> linkedList) {
        if (com.android.efix.d.c(new Object[]{linkedList}, this, A, false, 12529).f1422a) {
            return;
        }
        this.C.ap(linkedList);
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public int r() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12540);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.cL).h(m.f21725a).j(null);
        if (layoutParams != null) {
            return layoutParams.height;
        }
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public boolean s() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12542);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.E || (this.F && com.xunmeng.pinduoduo.sku_checkout.i.a.ak());
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog
    public void show() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12411).f1422a || !com.xunmeng.pinduoduo.sku.n.o.a(this.cQ)) {
            return;
        }
        super.show();
        ef();
        com.xunmeng.pinduoduo.sku.b.a aVar = this.dy;
        if (aVar != null) {
            aVar.g();
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Wb", "0");
        Message0 message0 = new Message0(BotMessageConstants.GOODS_DETAIL_DIALOG_SHOW);
        message0.put("show", false);
        Activity activity = this.cQ;
        if (activity != null) {
            message0.put("hashcode", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(activity)));
        }
        MessageCenter.getInstance().send(message0);
        com.xunmeng.pinduoduo.sku.o oVar = this.dg;
        if (oVar != null) {
            oVar.f();
        }
        EventTrackSafetyUtils.with(getContext()).pageElSn(4259114).impr().track();
        ei();
        am();
        List<ISkuManager.d> list = this.f9do;
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                ISkuManager.d dVar = (ISkuManager.d) V.next();
                if (dVar != null) {
                    dVar.e();
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public Map<String, SkuItem> t() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12544);
        if (c.f1422a) {
            return (Map) c.b;
        }
        return this.C.bE();
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public Bitmap u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12545);
        if (c.f1422a) {
            return (Bitmap) c.b;
        }
        return com.xunmeng.pinduoduo.sku.n.k.w(this.cM);
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public CharSequence v() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12617);
        if (c.f1422a) {
            return (CharSequence) c.b;
        }
        return com.xunmeng.pinduoduo.sku.b.b(this);
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public Map<String, List<SkuItem>> w() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, A, false, 12547);
        if (c.f1422a) {
            return (Map) c.b;
        }
        return this.C.cl();
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void x() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12548).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Xi", "0");
        this.dk = false;
        if (this.E && com.xunmeng.pinduoduo.sku_checkout.i.a.aS()) {
            V(this.C.aZ());
        }
        this.dT.f = this.dk;
        aL();
        this.df.p(false);
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void y() {
        if (com.android.efix.d.c(new Object[0], this, A, false, 12550).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Xz", "0");
        this.dk = true;
        this.df.p(true);
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.aS()) {
            V(this.C.aZ());
        }
        this.dT.f = this.dk;
        aL();
    }

    @Override // com.xunmeng.pinduoduo.sku.j
    public void z(GoodsDetailTransition goodsDetailTransition, com.xunmeng.pinduoduo.sku_service.sku.a aVar, Map<String, String> map, Map<String, String> map2, boolean z) {
        if (!com.android.efix.d.c(new Object[]{goodsDetailTransition, aVar, map, map2, new Byte(z ? (byte) 1 : (byte) 0)}, this, A, false, 12579).f1422a && !this.C.bD()) {
            this.C.aO(goodsDetailTransition, aVar, map, map2, false, z);
        }
    }

    private void en() {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (com.android.efix.d.c(new Object[0], this, A, false, 23049).f1422a) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar = this.C.aZ().m;
            jSONObject.put("source_channel", com.xunmeng.pinduoduo.basekit.commonutil.b.e(this.C.aZ().K, 0));
            jSONObject.put("height", ScreenUtil.px2dip(bF()));
            jSONObject.put("page_from", this.C.aZ().aI());
            jSONObject.put("mall_name", this.C.h.ae());
            jSONObject.put("oc_param", JSONFormatUtils.jsonElementToJSONObject(this.C.aZ().aL()));
            jSONObject.put("gray_for_force_use_shop_promotion", true);
            jSONObject.put("sku_id", this.C.aZ().e);
            jSONObject.put("group_price", this.C.aZ().g);
            jSONObject.put("group_id", this.C.h.ak());
            com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.a aVar2 = this.C.aZ().C;
            if (aVar2 != null) {
                if (aVar2.f13210a != 0) {
                    jSONObject.put("lite_contract_code", aVar2.b);
                }
                if (aVar2.f13210a == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                jSONObject.put("force_exclude_lite_contract", z2);
            }
            if (aVar != null) {
                jSONObject.put("address_id", com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.E(aVar));
                jSONObject.put("extend_map", JSONFormatUtils.jsonElementToJSONObject(com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ak(aVar.B, aVar.C)));
                jSONObject.put("order_price", aVar.e);
                jSONObject.put("front_supports", new JSONObject(JSONFormatUtils.toJson(com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b.w())));
                jSONObject.put("goods_vo", new JSONObject(JSONFormatUtils.toJson(aVar.l)));
                jSONObject.put("group", new JSONObject(JSONFormatUtils.toJson(aVar.m)));
                jSONObject.put("sku", new JSONObject(JSONFormatUtils.toJson(aVar.n)));
                jSONObject.put("promotion_vo", new JSONObject(JSONFormatUtils.toJson(aVar.s)));
            }
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.h() && !com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aI(this.C.aZ().m)) {
                z = true;
            } else {
                z = false;
            }
            jSONObject.put("gray_for_pay_promotion_feature", z);
            jSONObject.put("morgan_request", new JSONObject(JSONFormatUtils.toJson(com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.j(this.C.aZ(), this.C.h))));
            jSONObject.put("pay_vo", new JSONObject(JSONFormatUtils.toJson(this.C.aZ().n)));
            if (this.C.aZ().au("compare_promotion_request", 0) == 1) {
                z3 = true;
            }
            jSONObject.put("compare_promotion_request", z3);
            jSONObject.put("sku_coupon_gray_for_more_coupon_taken", com.xunmeng.pinduoduo.sku_checkout.i.a.O());
            jSONObject.put("sku_coupon_gray_for_actual_more_coupon_taken", this.C.aZ().aT());
            jSONObject.put("select_channel", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.C.aZ()).h(o.f21727a).h(p.f21728a).h(q.f21729a).j(null));
            Context context = getContext();
            if (context instanceof com.aimi.android.common.interfaces.c) {
                HashMap hashMap = new HashMap(((com.aimi.android.common.interfaces.c) context).getPageContext());
                hashMap.putAll(((com.aimi.android.common.interfaces.c) context).getReferPageContext());
                Map<String, String> passThroughContext = ((com.aimi.android.common.interfaces.c) context).getPassThroughContext();
                if (passThroughContext != null) {
                    hashMap.putAll(passThroughContext);
                }
                jSONObject.put("page_context", new JSONObject(hashMap));
            }
            com.xunmeng.pinduoduo.popup.j.w().b(com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.w()).c("sku_coupon").e(jSONObject).s(new com.xunmeng.pinduoduo.popup.highlayer.e() { // from class: com.xunmeng.pinduoduo.sku_checkout.a.2

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f21030a;

                @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                public void b(com.xunmeng.pinduoduo.popup.highlayer.a aVar3, int i, String str) {
                    if (com.android.efix.d.c(new Object[]{aVar3, new Integer(i), str}, this, f21030a, false, 12317).f1422a) {
                        return;
                    }
                    super.b(aVar3, i, str);
                    com.xunmeng.pinduoduo.sku.n.u.F("sku_coupon", i, str);
                }

                @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                public void c(com.xunmeng.pinduoduo.popup.highlayer.a aVar3, int i, String str) {
                    if (com.android.efix.d.c(new Object[]{aVar3, new Integer(i), str}, this, f21030a, false, 12310).f1422a) {
                        return;
                    }
                    super.c(aVar3, i, str);
                    com.xunmeng.pinduoduo.sku.n.u.F("sku_coupon", i, str);
                }

                @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                public void e(com.xunmeng.pinduoduo.popup.highlayer.a aVar3, PopupState popupState, PopupState popupState2) {
                    if (com.android.efix.d.c(new Object[]{aVar3, popupState, popupState2}, this, f21030a, false, 12295).f1422a) {
                        return;
                    }
                    super.e(aVar3, popupState, popupState2);
                    try {
                        if (popupState2 != PopupState.DISMISSED) {
                            return;
                        }
                        com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuWindows", "lego选券返回，更新优惠刷新。");
                        a.this.C.bl((com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.i) JSONFormatUtils.fromJson((JSONObject) aVar3.getCompleteResult(), com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.i.class));
                    } catch (Exception e) {
                        Logger.e("CheckoutSkuWindows", e);
                    }
                }
            }).r(r.b).l().k(true).A(getOwnerActivity());
        } catch (Exception e) {
            Logger.e("CheckoutSkuWindows", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void aM(android.view.View r8) {
        /*
            r7 = this;
            java.lang.String r0 = "CheckoutSkuWindows"
            r1 = 1
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r3 = 0
            r2[r3] = r8
            com.android.efix.a r4 = com.xunmeng.pinduoduo.sku_checkout.a.A
            r5 = 12419(0x3083, float:1.7403E-41)
            com.android.efix.e r2 = com.android.efix.d.c(r2, r7, r4, r3, r5)
            boolean r2 = r2.f1422a
            if (r2 == 0) goto L15
            return
        L15:
            com.xunmeng.pinduoduo.sku_checkout.g.a r2 = r7.C
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.b r2 = r2.aZ()
            com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a r2 = r2.m
            com.google.gson.JsonElement r2 = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aQ(r2)
            if (r2 == 0) goto L94
            boolean r2 = com.xunmeng.pinduoduo.sku_checkout.i.a.bZ()
            r7.dR = r2
            if (r2 == 0) goto L94
            boolean r2 = com.xunmeng.pinduoduo.sku.n.s.j()
            if (r2 == 0) goto L94
            r2 = 0
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L53
            com.xunmeng.pinduoduo.sku_checkout.g.a r4 = r7.C     // Catch: java.lang.Exception -> L53
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.b r4 = r4.aZ()     // Catch: java.lang.Exception -> L53
            java.lang.String r4 = r4.L     // Catch: java.lang.Exception -> L53
            r3.<init>(r4)     // Catch: java.lang.Exception -> L53
            com.xunmeng.pinduoduo.sku_checkout.g.a r2 = r7.C     // Catch: java.lang.Exception -> L51
            com.xunmeng.pinduoduo.sku_service.entity.SkuEntity r2 = r2.bJ()     // Catch: java.lang.Exception -> L51
            if (r2 == 0) goto L5a
            java.lang.String r4 = "page_selected_sku_id"
            java.lang.String r2 = r2.getSku_id()     // Catch: java.lang.Exception -> L51
            r3.put(r4, r2)     // Catch: java.lang.Exception -> L51
            goto L5a
        L51:
            r2 = move-exception
            goto L57
        L53:
            r3 = move-exception
            r6 = r3
            r3 = r2
            r2 = r6
        L57:
            com.xunmeng.core.log.Logger.e(r0, r2)
        L5a:
            if (r3 == 0) goto L94
            java.lang.String r8 = "弹出挽留利益点弹窗"
            com.xunmeng.pinduoduo.sku.n.r.b(r0, r8)
            com.xunmeng.pinduoduo.popup.highlayer.a.b r8 = com.xunmeng.pinduoduo.popup.j.w()
            java.lang.String r0 = "sku_retain_window_popup.html?lego_minversion=5.75.0&lego_type=v8&lego_ssr_api=%2Fapi%2Fpdd_order_v2%2Fget_config%2Fsku_retain_window_popup&rp=0"
            com.xunmeng.pinduoduo.popup.highlayer.a.b r8 = r8.b(r0)
            java.lang.String r0 = "sku_retain_window_popup"
            com.xunmeng.pinduoduo.popup.highlayer.a.b r8 = r8.c(r0)
            com.xunmeng.pinduoduo.popup.highlayer.a.b r8 = r8.e(r3)
            com.xunmeng.pinduoduo.popup.highlayer.a.b r8 = r8.l()
            com.xunmeng.pinduoduo.popup.highlayer.a.b r8 = r8.k(r1)
            com.xunmeng.pinduoduo.sku_checkout.a$8 r0 = new com.xunmeng.pinduoduo.sku_checkout.a$8
            r0.<init>()
            com.xunmeng.pinduoduo.popup.highlayer.a.b r8 = r8.s(r0)
            com.xunmeng.pinduoduo.popup.highlayer.a.a r0 = com.xunmeng.pinduoduo.sku_checkout.i.b
            com.xunmeng.pinduoduo.popup.highlayer.a.b r8 = r8.r(r0)
            android.app.Activity r0 = r7.getOwnerActivity()
            r8.A(r0)
            return
        L94:
            r7.aN(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.sku_checkout.a.aM(android.view.View):void");
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void au(int i) {
        this.di.h = i;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.i.b.a
    public void bT(List<g.a> list, int i) {
        List<g.a> list2;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        int i4 = 0;
        boolean z3 = true;
        if (com.android.efix.d.c(new Object[]{list, new Integer(i)}, this, A, false, 12560).f1422a) {
            return;
        }
        if (list == null) {
            list2 = new LinkedList<>();
        } else {
            list2 = list;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.n.u uVar = this.dz;
        if (uVar != null) {
            z = uVar.g;
            i2 = this.dz.s();
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(list2) == 0) {
                list2 = this.dz.t();
            }
        } else {
            z = false;
            i2 = 0;
        }
        if (this.C.aZ().at("multi_choose_new", 0L) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.cm() && z2 && ((z && com.xunmeng.pinduoduo.aop_defensor.l.u(list2) == 1) || com.xunmeng.pinduoduo.aop_defensor.l.u(list2) == 0)) {
            list2.clear();
            if (this.C.bJ() != null) {
                list2.add(new g.a(this.C.bJ(), this.C.al()));
                i2 = 1;
            } else {
                z3 = false;
            }
        } else {
            z3 = z;
        }
        Activity activity = this.cQ;
        com.xunmeng.pinduoduo.sku_checkout.d.d dVar = this.C.h;
        int i5 = this.dx;
        if (z2) {
            i3 = r();
        } else {
            i3 = -1;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.n.u uVar2 = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.n.u(activity, dVar, i5, i3, z2, z3);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.sku_checkout.checkout.components.multiSku.i_6");
        this.dz = uVar2;
        uVar2.g = z3;
        this.dz.D(false);
        this.dz.B(i2);
        this.dz.v(list2);
        if (z2 && this.cT.i().getVisibility() == 0) {
            i4 = ScreenUtil.dip2px(41.0f);
        }
        this.dz.F(bF() + i4);
        if (this.dz.u()) {
            com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuWindows", "新交互，点击一次选多款入口：直接跳购物车");
            this.dz.E(i);
        } else if (this.dz.s() >= 2) {
            com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuWindows", "点击一次选多款入口：直接跳购物车");
            this.dz.E(i);
        } else {
            com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuWindows", "点击一次选多款入口：唤起一次选多款面板");
            this.dz.m();
            this.dz.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cB() {
        this.C.ax();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean cE(View view) {
        if (this.C.bD()) {
            com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuWindows", "下单过程中，拦截用户操作页面");
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cG() {
        this.df.j(0);
        this.df.i().postInvalidate();
        this.dd.x();
        bn(this.C.Q());
        this.dT.k(true);
        aL();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cH() {
        boolean z;
        boolean z2;
        AppBarLayout.b bVar = (AppBarLayout.b) this.cV.i().getLayoutParams();
        if (this.cV.l()) {
            ViewGroup.LayoutParams layoutParams = this.dI.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.d) {
                CoordinatorLayout.d dVar = (CoordinatorLayout.d) layoutParams;
                if (dVar.p() instanceof AppBarLayout.Behavior) {
                    ((AppBarLayout.Behavior) dVar.p()).J(0);
                }
            }
            RecyclerView.LayoutManager layoutManager = this.dh.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(0, 0);
            }
        }
        if (this.cS.i().getVisibility() == 0) {
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.m.e eVar = this.cS;
            if (this.cV.i().getHeight() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            eVar.l(z2);
        }
        if (this.cT.i().getVisibility() == 0) {
            com.xunmeng.pinduoduo.sku_checkout.checkout.components.m.a aVar = this.cT;
            if (this.cV.i().getHeight() == 0) {
                z = true;
            } else {
                z = false;
            }
            aVar.w(z);
        }
        if (!this.dh.canScrollVertically(-1) && !this.dh.canScrollVertically(1)) {
            bVar.c(0);
            this.cV.i().setMinimumHeight(0);
            this.cV.i().setLayoutParams(bVar);
            return;
        }
        int e = this.dN.e();
        bVar.c(3);
        this.cV.i().setMinimumHeight(e);
        this.cV.i().setLayoutParams(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cJ(AppBarLayout appBarLayout, int i) {
        int e = this.cV.e();
        int e2 = this.dN.e();
        if (e > e2) {
            if (this.dL.getVisibility() == 0 && this.dO > ScreenUtil.dip2px(0.5f)) {
                ViewGroup.LayoutParams layoutParams = this.dL.getLayoutParams();
                int i2 = this.dO;
                int max = Math.max(i2 - ((Math.abs(i) * i2) / (e - e2)), ScreenUtil.dip2px(0.5f));
                if (layoutParams.height != max) {
                    layoutParams.height = max;
                    this.dL.setLayoutParams(layoutParams);
                }
            }
            int i3 = e - e2;
            this.de.k((ScreenUtil.dip2px(8.0f) * Math.abs(i)) / i3);
            float abs = (Math.abs(i) * 1.0f) / i3;
            this.cV.c(1.0f - Math.min(abs, 1.0f));
            this.dN.c(Math.min(abs, 1.0f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cw(JSONObject jSONObject) {
        if (jSONObject != null) {
            com.xunmeng.pinduoduo.sku_checkout.g.a aVar = this.C;
            aVar.aB(aVar.aZ(), (ConcentratedTransportationVo.ConsoServiceProviderInfo) JSONFormatUtils.fromJson(jSONObject.optString("select_conso_service_provider_info"), ConcentratedTransportationVo.ConsoServiceProviderInfo.class));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cx(JSONObject jSONObject) {
        if (jSONObject != null) {
            com.xunmeng.pinduoduo.sku_checkout.g.a aVar = this.C;
            aVar.aA(aVar.aZ(), JSONFormatUtils.fromJson2List(jSONObject.optString("select_service_item_id_list"), String.class), jSONObject.optString("type"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cy(JSONObject jSONObject) {
        if (jSONObject != null) {
            com.xunmeng.pinduoduo.sku_checkout.g.a aVar = this.C;
            aVar.az(aVar.aZ(), (com.xunmeng.pinduoduo.checkout_core.data.f.a) JSONFormatUtils.fromJson(jSONObject.optJSONObject("item"), com.xunmeng.pinduoduo.checkout_core.data.f.a.class));
        }
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void l(boolean z) {
        this.C.l = z;
    }

    public a(Activity activity, int i, int i2, com.xunmeng.pinduoduo.sku.b.a aVar, Bundle bundle) {
        super(activity, R.style.pdd_res_0x7f11025f);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.D = 0;
        this.E = false;
        this.F = false;
        this.G = false;
        this.dk = false;
        this.dx = 0;
        this.dJ = com.xunmeng.pinduoduo.sku_checkout.i.a.bo();
        this.dK = com.xunmeng.pinduoduo.sku_checkout.i.a.cq();
        this.dM = com.xunmeng.pinduoduo.sku_checkout.i.a.bq();
        this.dO = ScreenUtil.dip2px(8.0f);
        this.dP = false;
        this.dQ = false;
        this.dR = false;
        this.dS = false;
        this.dU = 0.0f;
        this.dV = null;
        this.dW = new RepayWindow.a() { // from class: com.xunmeng.pinduoduo.sku_checkout.a.3
            public static com.android.efix.a f;

            @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.InterfaceC0569a
            public void a(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar) {
                String str;
                if (com.android.efix.d.c(new Object[]{bVar}, this, f, false, 12309).f1422a) {
                    return;
                }
                PayMethod payMethod = bVar.b;
                if (payMethod != null) {
                    str = (String) payMethod.getExtra("select_bank_code");
                } else {
                    str = null;
                }
                bc.y(a.this.C.aZ(), bVar, false, str, false);
            }

            @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.InterfaceC0569a
            public void b(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar) {
                if (com.android.efix.d.c(new Object[]{bVar}, this, f, false, 12312).f1422a) {
                    return;
                }
                a(bVar);
            }

            @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.InterfaceC0569a
            public void c(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar, String str) {
                if (com.android.efix.d.c(new Object[]{bVar, str}, this, f, false, 12313).f1422a) {
                    return;
                }
                bc.l(a.this.C.aZ(), str);
                bc.f(a.this.C.aZ(), bVar);
                bc.y(a.this.C.aZ(), bVar, false, str, false);
            }

            @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.InterfaceC0569a
            public void d(boolean z, String str) {
                if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str}, this, f, false, 12316).f1422a) {
                    return;
                }
                a.this.C.bu(z, str);
            }

            @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.repay.RepayWindow.a
            public void h() {
                if (com.android.efix.d.c(new Object[0], this, f, false, 12298).f1422a) {
                    return;
                }
                if (a.this.H != null && a.this.H.isShowing()) {
                    bc.g(a.this.C.aZ());
                    if (a.this.C.bB()) {
                        ToastUtil.showToast(a.this.getContext(), ImString.getString((int) R.string.app_sku_checkout_guide_add_credit));
                        a.this.H.addCreditCard();
                        return;
                    }
                    a.this.H.dismissWithoutRefreshOrder();
                }
                a.this.C.av();
            }

            @Override // com.xunmeng.pinduoduo.sku_checkout.checkout.components.repay.RepayWindow.a
            public void i(boolean z) {
                if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 12306).f1422a && !z) {
                    com.xunmeng.pinduoduo.sku.n.r.b("CheckoutSkuWindows", "关闭挽留弹窗刷新");
                    a.this.C.aZ().aO(1008);
                    a.this.C.I(false);
                }
            }

            @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.InterfaceC0569a
            public void e(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.n nVar) {
            }
        };
        setOwnerActivity(activity);
        this.dx = i;
        this.dw = i2;
        this.dy = aVar;
        if (aVar != null) {
            aVar.e();
        }
        ac(activity, bundle);
        if (aVar != null) {
            aVar.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cA(CombineGroup combineGroup, boolean z) {
        if (!com.xunmeng.pinduoduo.util.x.a(getContext())) {
            return;
        }
        this.C.br(combineGroup, z);
        com.xunmeng.pinduoduo.sku.n.a.b(this.df.e(), 0, 1, CommandConfig.VIDEO_DUMP, null);
        com.xunmeng.pinduoduo.sku.n.a.b(this.dd.c, 0, 1, CommandConfig.VIDEO_DUMP, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void cz(boolean z) {
        int i;
        if (!com.xunmeng.pinduoduo.util.x.a(getContext())) {
            return;
        }
        Context context = getContext();
        Window O = O();
        if (z) {
            i = R.string.app_sku_common_checkout_switch_single_buy_toast;
        } else {
            i = R.string.app_sku_common_checkout_toast;
        }
        ActivityToastUtil.showActivityToastWithWindow(context, O, ImString.getString(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void cC(JSONObject jSONObject) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void cD(JSONObject jSONObject) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void cI(JSONObject jSONObject) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void aB(boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void b(boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void c(Map<String, String> map) {
        this.dl = map;
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void m(String str) {
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void p(Map<String, String> map) {
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public void o(List<String> list, String str) {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c, com.xunmeng.pinduoduo.sku.l.a
    public View P() {
        return this.cO;
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public void bg() {
    }

    @Override // com.xunmeng.pinduoduo.sku_checkout.view.c
    public View bm() {
        return this.cM;
    }

    @Override // com.xunmeng.pinduoduo.sku.a
    public String h() {
        return null;
    }
}
