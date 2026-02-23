package com.xunmeng.pinduoduo.sku_checkout.d;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.Window;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.checkout_core.data.GoodVO;
import com.xunmeng.pinduoduo.checkout_core.data.pay.PayChannel;
import com.xunmeng.pinduoduo.checkout_core.data.pay.d;
import com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.LiteContractHelper;
import com.xunmeng.pinduoduo.checkout_core.startforresult.OnResultFragment;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.AddressEntity;
import com.xunmeng.pinduoduo.entity.order.OrderResponse;
import com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.b;
import com.xunmeng.pinduoduo.pay_core.IPayService;
import com.xunmeng.pinduoduo.pay_core.biz.PayBiz;
import com.xunmeng.pinduoduo.pay_core.biz.PayBizMarmot;
import com.xunmeng.pinduoduo.pay_core.common.PayMethod;
import com.xunmeng.pinduoduo.pay_core.common.PayParam;
import com.xunmeng.pinduoduo.pay_core.common.PayResult;
import com.xunmeng.pinduoduo.pay_core.entity.HuabeiInstallment;
import com.xunmeng.pinduoduo.pay_core.error.ActionVO;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import com.xunmeng.pinduoduo.pay_core.error.a;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;
import com.xunmeng.pinduoduo.pay_core.paycheck.PayCheckReq;
import com.xunmeng.pinduoduo.pay_core.paycheck.PayCheckResp;
import com.xunmeng.pinduoduo.pay_core.unipayment.item.InstallmentItemInfo;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sku_checkout.checkout.b.de;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.b.a;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.b.b;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.order.CreateOrderRequest;
import com.xunmeng.pinduoduo.sku_checkout.checkout.data.order.a.c;
import com.xunmeng.pinduoduo.sku_checkout.d.u;
import com.xunmeng.pinduoduo.sku_checkout.entity.FavMallResponse;
import com.xunmeng.pinduoduo.sku_checkout.view.SkuCheckoutWebDialogFragment;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class u extends com.xunmeng.pinduoduo.sku_checkout.d.b implements a.InterfaceC0769a, com.xunmeng.pinduoduo.pay_core.error.g {
    private static final com.xunmeng.pinduoduo.arch.foundation.a.c<PayChannel, com.xunmeng.pinduoduo.checkout_core.data.pay.e> aM = bl.f21566a;
    public static com.android.efix.a f;
    private IPaymentService aB;
    private final List<String> aC;
    private final int aD;
    private final int aE;
    private final int aF;
    private boolean aG;
    private int aH;
    private boolean aI;
    private long aJ;
    private String aK;
    private long aL;
    private final IPaymentService.a aN;
    public final com.xunmeng.pinduoduo.pay_core.error.a g;
    public final c h;
    public com.xunmeng.pinduoduo.pay_core.error.h<com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a> i;
    public boolean j;
    public final PddHandler k;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void e(String str, String str2, JsonElement jsonElement, String str3, int i, String str4);

        void f();
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface b {
        void e(JsonElement jsonElement, JsonElement jsonElement2, String str, int i, String str2);

        void f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class c {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f21615a;
        private boolean A;
        private boolean B;
        private boolean C;
        private boolean D;
        private boolean E;
        public boolean b;
        public boolean c;
        private boolean z;

        public void k() {
            if (com.android.efix.d.c(new Object[0], this, f21615a, false, 13289).f1422a) {
                return;
            }
            this.b = true;
            u.this.c.B(false);
            u.this.A(null);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074XK", "0");
        }

        public void l() {
            if (com.android.efix.d.c(new Object[0], this, f21615a, false, 13293).f1422a) {
                return;
            }
            this.b = false;
            this.z = false;
            this.A = false;
            this.B = false;
            this.C = false;
            this.D = false;
            this.E = false;
            u.this.k.removeMessages(2);
            u.this.k.removeMessages(3);
            u.this.k.removeMessages(4);
            u.this.c.B(true);
            u.this.C();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074XL", "0");
        }

        public void m() {
            this.c = true;
        }

        public void n() {
            this.c = false;
        }

        public void o() {
            this.z = true;
        }

        public void p() {
            this.z = false;
        }

        public void q() {
            if (com.android.efix.d.c(new Object[0], this, f21615a, false, 13310).f1422a) {
                return;
            }
            this.A = true;
            u.this.C();
            u.this.A("正在生成旧\n机回收订单");
            u.this.k.sendEmptyMessageDelayed("CheckoutStatus#startCreatingOldForNewOrder", 3, com.xunmeng.pinduoduo.sku_checkout.i.c.g());
        }

        public void r() {
            this.A = false;
        }

        public void s() {
            this.B = true;
        }

        public void t() {
            if (com.android.efix.d.c(new Object[0], this, f21615a, false, 13313).f1422a) {
                return;
            }
            this.B = false;
            u.this.k.removeMessages(3);
        }

        public String toString() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f21615a, false, 13318);
            if (c.f1422a) {
                return (String) c.b;
            }
            return "CheckoutStatus{isOrdering=" + this.b + ", isWaitingMorganResponse=" + this.c + ", isAutoTakingCoupon=" + this.z + ", isCreateOldForNewOrder=" + this.A + ", isCheckingOldForNewOrder=" + this.B + ", isCreatingOrder=" + this.C + ", isPaying=" + this.D + ", isCheckingOrder=" + this.E + '}';
        }

        public void u() {
            this.C = true;
        }

        public void v() {
            this.C = false;
        }

        public void w(boolean z) {
            if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f21615a, false, 13315).f1422a) {
                return;
            }
            this.D = true;
            if (z) {
                u.this.k.sendEmptyMessageDelayed("SkuCheckOrderModel#startPaying", 2, com.xunmeng.pinduoduo.sku_checkout.i.c.b());
            }
        }

        public void x() {
            this.E = true;
        }

        public void y() {
            this.E = false;
        }

        private c() {
        }

        public boolean e() {
            return this.b;
        }

        public boolean f() {
            return this.z;
        }

        public boolean g() {
            return this.A;
        }

        public boolean h() {
            return this.C;
        }

        public boolean i() {
            return this.D;
        }

        public boolean j() {
            return this.E;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface d {
        void c(PayResult payResult);

        void d();

        void e(PayResult payResult);

        void f(PayResult payResult);

        void g(PayResult payResult);

        void h(PayResult payResult);

        void i(PayResult payResult);

        void j(PayResult payResult);
    }

    private boolean aO(HttpError httpError, Context context, ErrorPayload errorPayload) {
        int error_code;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{httpError, context, errorPayload}, this, f, false, 13288);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (!com.xunmeng.pinduoduo.sku_checkout.i.a.aB()) {
            return false;
        }
        if (httpError != null && httpError.getError_code() == com.xunmeng.pinduoduo.sku_checkout.checkout.c.at.f21206a) {
            if (errorPayload == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00074Xs", "0");
                return false;
            }
            ErrorPayload.ErrorView errorView = errorPayload.getErrorView();
            if (errorView == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00074Xt", "0");
                return false;
            }
            int confirmStyle = errorView.getConfirmStyle();
            String bH = bH((ActionVO) com.xunmeng.pinduoduo.arch.foundation.b.f.c(errorView).h(v.f21616a).j(null));
            if (confirmStyle != 1 || TextUtils.isEmpty(bH)) {
                return false;
            }
            if (bH == null) {
                bH = com.pushsdk.a.d;
            }
            SkuCheckoutWebDialogFragment.b(context, bH, com.pushsdk.a.d);
            this.c.aj();
            return true;
        }
        Object[] objArr = new Object[1];
        if (httpError == null) {
            error_code = -1;
        } else {
            error_code = httpError.getError_code();
        }
        objArr[0] = Integer.valueOf(error_code);
        Logger.logW(com.pushsdk.a.d, "\u0005\u00074Xo\u0005\u0007%s", "0", objArr);
        return false;
    }

    private boolean aP() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f, false, 13320);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        String str = this.c.aZ().f;
        String R = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.R(this.c.aZ().m);
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "group_id为" + str + "morgan group_id为:" + R);
        return TextUtils.equals(str, R);
    }

    private boolean aQ() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f, false, 13321);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        int i = this.c.aZ().Q;
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "morganFailedFrontAction:" + i);
        return !com.xunmeng.pinduoduo.sku_checkout.i.c.j().contains(Integer.valueOf(i));
    }

    private boolean aR() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f, false, 13322);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        final com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a aVar = this.d.e.q;
        final com.xunmeng.pinduoduo.sku_checkout.entity.b bVar = null;
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b bVar2 = (com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(bp.f21570a).j(null);
        if (bVar2 != null) {
            bVar = bVar2.e;
        }
        if (aVar != null && bVar2 != null && bVar != null) {
            if (this.c.aZ().aT()) {
                if ((bVar.o() && !TextUtils.isEmpty(bVar.m())) || bVar.r()) {
                    com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "创单前自动领取优惠券 新领券");
                    by(bVar.t(), bVar, bVar2.t(), new a() { // from class: com.xunmeng.pinduoduo.sku_checkout.d.u.6

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f21612a;

                        @Override // com.xunmeng.pinduoduo.sku_checkout.d.u.a
                        public void e(String str, String str2, JsonElement jsonElement, String str3, int i, String str4) {
                            if (com.android.efix.d.c(new Object[]{str, str2, jsonElement, str3, new Integer(i), str4}, this, f21612a, false, 13240).f1422a) {
                                return;
                            }
                            if (str != null && str2 != null) {
                                bVar.q(1);
                                bVar.j(str, str2);
                                aVar.b = true;
                            }
                            if (jsonElement != null && !jsonElement.isJsonNull()) {
                                bVar.c = true;
                                bVar.b = false;
                                bVar.e = jsonElement;
                                bVar.u(jsonElement);
                                aVar.b = true;
                            }
                            aVar.c = i;
                            aVar.d = str4;
                            if (com.xunmeng.pinduoduo.sku_checkout.i.a.al() && !TextUtils.isEmpty(str3)) {
                                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "领券成功，展示toast:" + str3);
                                u.this.c.aE(str3, 1300);
                                if (com.xunmeng.pinduoduo.sku_checkout.i.a.am()) {
                                    u.this.t();
                                    return;
                                }
                            }
                            u.this.af();
                        }

                        @Override // com.xunmeng.pinduoduo.sku_checkout.d.u.a
                        public void f() {
                            if (com.android.efix.d.c(new Object[0], this, f21612a, false, 13253).f1422a) {
                                return;
                            }
                            u.this.an(-1, "[autoTakeCoupon] auto taken failed");
                        }
                    });
                    return true;
                }
            } else if ((bVar.o() && !TextUtils.isEmpty(bVar.l())) || bVar.r()) {
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "创单前自动领取优惠券 新领券");
                Y(bVar.t(), bVar.l(), bVar2.t(), new b() { // from class: com.xunmeng.pinduoduo.sku_checkout.d.u.7

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f21613a;

                    @Override // com.xunmeng.pinduoduo.sku_checkout.d.u.b
                    public void e(JsonElement jsonElement, JsonElement jsonElement2, String str, int i, String str2) {
                        if (com.android.efix.d.c(new Object[]{jsonElement, jsonElement2, str, new Integer(i), str2}, this, f21613a, false, 13233).f1422a) {
                            return;
                        }
                        if (jsonElement != null && !jsonElement.isJsonNull()) {
                            bVar.q(1);
                            if (jsonElement instanceof JsonObject) {
                                bVar.i((JsonObject) jsonElement);
                            } else {
                                Logger.logE(com.pushsdk.a.d, "\u0005\u00074XC", "0");
                            }
                            aVar.b = true;
                        }
                        if (jsonElement2 != null && !jsonElement2.isJsonNull()) {
                            bVar.c = true;
                            bVar.b = false;
                            bVar.e = jsonElement2;
                            bVar.u(jsonElement2);
                            aVar.b = true;
                        }
                        aVar.c = i;
                        aVar.d = str2;
                        if (com.xunmeng.pinduoduo.sku_checkout.i.a.al() && !TextUtils.isEmpty(str)) {
                            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "领券成功，展示toast:" + str);
                            u.this.c.aE(str, 1300);
                            if (com.xunmeng.pinduoduo.sku_checkout.i.a.am()) {
                                u.this.t();
                                return;
                            }
                        }
                        u.this.af();
                    }

                    @Override // com.xunmeng.pinduoduo.sku_checkout.d.u.b
                    public void f() {
                        if (com.android.efix.d.c(new Object[0], this, f21613a, false, 13241).f1422a) {
                            return;
                        }
                        u.this.an(-1, "[autoTakeCoupon] auto taken failed");
                    }
                });
                return true;
            }
        }
        return false;
    }

    private boolean aS(boolean z) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 13325);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        final com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.b W = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.W(this.d.e.m);
        Logger.logI("SkuCheckOrderModel", "[handlerLiteContract] liteContractRetrievePromotionVo:" + JSONFormatUtils.toJson(W) + " isChooseLiteContract:" + this.c.bO() + " takeLiteContract:" + z, "0");
        if (W == null || W.f != 36 || !this.c.bO() || !z) {
            return false;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.g.a.e(2, this.c, W.e, this.c.aZ().C, W.g(), com.xunmeng.pinduoduo.sku.n.o.b(this.e), false, new LiteContractHelper.a() { // from class: com.xunmeng.pinduoduo.sku_checkout.d.u.9
            public static com.android.efix.a c;

            @Override // com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.LiteContractHelper.a
            public void a(String str, int i) {
                if (com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, c, false, 13247).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "移动轻合约关闭,liteContractCode:" + str + " closeType:" + i);
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            u.this.s(false);
                            return;
                        }
                        return;
                    }
                    com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.a aVar = u.this.d.e.C;
                    if (aVar != null) {
                        aVar.b = str;
                    }
                    if (W.h()) {
                        u.this.s(false);
                        return;
                    }
                    u.this.h.l();
                    u.this.c.H();
                    return;
                }
                u.this.h.l();
            }

            @Override // com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.LiteContractHelper.a
            public void b() {
                if (com.android.efix.d.c(new Object[0], this, c, false, 13284).f1422a) {
                    return;
                }
                u.this.an(-1, "[autoTakeCoupon] auto taken liteContract");
            }
        });
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "创单前:唤起移动轻合约");
        return true;
    }

    private boolean aT(SkuEntity skuEntity) {
        String str;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{skuEntity}, this, f, false, 13327);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        Locale locale = Locale.US;
        Object[] objArr = new Object[5];
        if (skuEntity != null) {
            str = skuEntity.getSku_id();
        } else {
            str = com.pushsdk.a.d;
        }
        objArr[0] = str;
        objArr[1] = Long.valueOf(this.d.c);
        objArr[2] = this.aK;
        objArr[3] = Long.valueOf(this.aL);
        objArr[4] = Boolean.valueOf(this.j);
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", com.xunmeng.pinduoduo.aop_defensor.h.i(locale, "当前sku面板选中的sku_id和数量为:(%s,%d),morgan接口返回的sku_id和数量为:(%s,%d),是否发生降级：%b", objArr));
        return !this.j && skuEntity != null && TextUtils.equals(skuEntity.getSku_id(), this.aK) && this.d.c == this.aL;
    }

    private boolean aU(boolean z) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 13331);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.sku_checkout.checkout.b.d.c(this.d.e)) {
            if (z) {
                this.c.aM(true);
            }
            return false;
        }
        return true;
    }

    private boolean aV(boolean z) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.a aVar;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 13333);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (this.d.e.au("receive_method_none", 0) == 1) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ym", "0");
            return true;
        } else if (!com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.r(this.d.e)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Yq", "0");
            return true;
        } else {
            String b2 = de.b(this.d.e.z);
            if (b2 != null && com.xunmeng.pinduoduo.aop_defensor.l.m(com.xunmeng.pinduoduo.aop_defensor.l.l(b2)) != 0) {
                if (de.c(this.d.e.z)) {
                    return true;
                }
                if (z && (aVar = this.d.e.z) != null) {
                    String str = aVar.g;
                    if (!TextUtils.isEmpty(str)) {
                        this.c.aD(str);
                    }
                }
                return false;
            }
            if (z) {
                this.c.aD(ImString.getString((int) R.string.app_sku_checkout_virtual_edit_hint));
            }
            return false;
        }
    }

    private boolean aW(boolean z) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 13334);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        PayMethod g = com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc.g(this.d.e);
        if (g == null) {
            if (z) {
                this.c.aD(ImString.getString((int) R.string.app_sku_checkout_need_select_pay_method));
            }
            return false;
        }
        if (PayMethod.isAlternativeType(14, g.type)) {
            d.a aVar = (d.a) g.getExtra("key_selected_installment");
            com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.a aVar2 = this.c.aZ().A;
            if (aVar2 == null || aVar == null || TextUtils.isEmpty(aVar2.f13213a)) {
                if (z) {
                    com.xunmeng.pinduoduo.sku.n.r.c("SkuCheckOrderModel", "支付方式校验失败，自动打开支付方式弹窗（添加分期信用卡）");
                    this.c.bA();
                    ToastUtil.showToast(this.e, ImString.getString((int) R.string.app_sku_checkout_guide_add_credit));
                }
                return false;
            }
        }
        if (g.type != 6 || com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.j(this.d.e.m) > 0) {
            return true;
        }
        if (z) {
            this.c.aD(ImString.getString((int) R.string.app_sku_checkout_friend_pay_disable));
        }
        return false;
    }

    private void aX(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f, false, 13337).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074YR\u0005\u0007%s", "0", str);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074YS\u0005\u0007%s", "0", com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.E(this.d.e.m));
    }

    private boolean aY(boolean z) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 13339);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (this.d.e.au("receive_method_none", 0) == 1) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ym", "0");
            return true;
        } else if (this.d.e.z != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Zo", "0");
            return true;
        } else if (com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.q(this.d.e)) {
            return ba(z);
        } else if (aZ()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Zp", "0");
            return true;
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Zq", "0");
            if (z) {
                this.c.aK(com.pushsdk.a.d);
            }
            return false;
        }
    }

    private boolean aZ() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f, false, 13341);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return this.d.e.au("order_non_address", 0) == 1 || com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.Q(this.d.e.m);
    }

    public static Map<String, String> ao(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{bVar}, null, f, true, 13457);
        if (c2.f1422a) {
            return (Map) c2.b;
        }
        HashMap hashMap = new HashMap();
        if (bVar != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", bVar.d);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "sku_id", bVar.e);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "group_id", bVar.f);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "group_order_id", bVar.h);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "source_channel", bVar.K);
        }
        return hashMap;
    }

    private void bA(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar, String str) {
        if (com.android.efix.d.c(new Object[]{aVar, str}, this, f, false, 13439).f1422a) {
            return;
        }
        if (!TextUtils.isEmpty(aVar.j)) {
            this.c.aD(aVar.j);
            Logger.logW(com.pushsdk.a.d, "\u0005\u000757U\u0005\u0007%s", "0", aVar.j);
        } else if (!TextUtils.isEmpty(str)) {
            this.c.aD(str);
            Logger.logW(com.pushsdk.a.d, "\u0005\u000757V\u0005\u0007%s", "0", aVar.j);
        }
    }

    private void bC() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 13446).f1422a) {
            return;
        }
        this.h.u();
        final String[] strArr = new String[1];
        final com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b i = com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc.i(this.d.e, strArr);
        if (i == null) {
            this.h.l();
            com.xunmeng.pinduoduo.sku.n.r.c("SkuCheckOrderModel", "[orderAndPrepay] selectedPaymentChannel is null");
            return;
        }
        PayParam H = H(i, null, null, strArr[0]);
        final OnResultFragment a2 = com.xunmeng.pinduoduo.checkout_core.startforresult.a.a(this.e);
        if (a2 == null) {
            this.h.l();
            com.xunmeng.pinduoduo.sku.n.r.c("SkuCheckOrderModel", "[orderAndPrepay] onResultFragment is null");
            return;
        }
        N().recordPageTime(a2, "start_request");
        JSONObject prepayRequestParams = N().getPrepayRequestParams(a2, H);
        PayChannel payChannel = i.f13214a;
        boolean z = false;
        if (payChannel != null) {
            z = payChannel.isNeedExecutePrepay();
        }
        this.d.P(z, prepayRequestParams, new com.xunmeng.pinduoduo.pay_core.error.h<com.xunmeng.pinduoduo.checkout_core.data.d.a>() { // from class: com.xunmeng.pinduoduo.sku_checkout.d.u.18

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21604a;

            @Override // com.xunmeng.pinduoduo.pay_core.error.h
            public void e(int i2, HttpError httpError, ErrorPayload errorPayload) {
                if (com.android.efix.d.c(new Object[]{new Integer(i2), httpError, errorPayload}, this, f21604a, false, 13304).f1422a) {
                    return;
                }
                u.this.ag(i2, httpError, errorPayload);
            }

            @Override // com.xunmeng.pinduoduo.pay_core.error.h
            public void g(int i2, HttpError httpError, ErrorPayload errorPayload, JSONObject jSONObject) {
                String httpError2;
                if (com.android.efix.d.c(new Object[]{new Integer(i2), httpError, errorPayload, jSONObject}, this, f21604a, false, 13302).f1422a) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("创单失败[onResponseErrorWithPayload],httpError:");
                if (httpError == null) {
                    httpError2 = com.pushsdk.a.d;
                } else {
                    httpError2 = httpError.toString();
                }
                sb.append(httpError2);
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", sb.toString());
                if (jSONObject != null) {
                    com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.w(u.this.d.e, jSONObject.optString("order_path"));
                    com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.x(u.this.d.e, jSONObject.optLong("cure_ncov", -1L));
                }
                e(i2, httpError, errorPayload);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: h */
            public void onResponseSuccess(int i2, com.xunmeng.pinduoduo.checkout_core.data.d.a aVar) {
                if (com.android.efix.d.c(new Object[]{new Integer(i2), aVar}, this, f21604a, false, 13291).f1422a || !com.xunmeng.pinduoduo.util.x.a(u.this.e)) {
                    return;
                }
                u.this.h.v();
                OrderResponse orderResponse = aVar.f13181a;
                if (orderResponse != null) {
                    u.this.ap(orderResponse);
                } else {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074XT", "0");
                }
                PayParam H2 = u.this.H(i, orderResponse, null, strArr[0]);
                H2.setPrepayExecuteStatus(aVar.d);
                if (aVar.d == 1) {
                    H2.setPrepayInfo(JSONFormatUtils.jsonElementToJSONObject(aVar.b));
                } else if (aVar.d == 3) {
                    H2.setPrepayErrorInfo(JSONFormatUtils.jsonElementToJSONObject(aVar.c));
                }
                u uVar = u.this;
                uVar.I(uVar.N(), a2, H2);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: i */
            public com.xunmeng.pinduoduo.checkout_core.data.d.a parseResponseStringWrapper(String str) throws Throwable {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, this, f21604a, false, 13305);
                if (c2.f1422a) {
                    return (com.xunmeng.pinduoduo.checkout_core.data.d.a) c2.b;
                }
                u.this.N().recordPageTime(a2, "end_request");
                return (com.xunmeng.pinduoduo.checkout_core.data.d.a) super.parseResponseStringWrapper(str);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f21604a, false, 13298).f1422a) {
                    return;
                }
                super.onFailure(exc);
                u.this.ah(exc);
            }
        });
    }

    private void bD() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 13449).f1422a) {
            return;
        }
        this.h.u();
        this.d.O(new com.xunmeng.pinduoduo.pay_core.error.h<OrderResponse>() { // from class: com.xunmeng.pinduoduo.sku_checkout.d.u.19

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21605a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, OrderResponse orderResponse) {
                String str;
                if (com.android.efix.d.c(new Object[]{new Integer(i), orderResponse}, this, f21605a, false, 13278).f1422a || !com.xunmeng.pinduoduo.util.x.a(u.this.e)) {
                    return;
                }
                u.this.h.v();
                if (orderResponse != null && !TextUtils.isEmpty(orderResponse.order_sn)) {
                    com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "创单成功，order_sn为" + orderResponse.order_sn + ",进入预支付流程");
                    u.this.ap(orderResponse);
                    u.this.G(orderResponse);
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("创单失败，response:");
                if (orderResponse != null) {
                    str = orderResponse.toString();
                } else {
                    str = com.pushsdk.a.d;
                }
                sb.append(str);
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", sb.toString());
                onFailure(new IllegalArgumentException("create order on response but order is null or orderSn is null"));
            }

            @Override // com.xunmeng.pinduoduo.pay_core.error.h
            public void e(int i, HttpError httpError, ErrorPayload errorPayload) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, errorPayload}, this, f21605a, false, 13317).f1422a) {
                    return;
                }
                u.this.ag(i, httpError, errorPayload);
            }

            @Override // com.xunmeng.pinduoduo.pay_core.error.h
            public void g(int i, HttpError httpError, ErrorPayload errorPayload, JSONObject jSONObject) {
                String httpError2;
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, errorPayload, jSONObject}, this, f21605a, false, 13283).f1422a) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("创单失败[onResponseErrorWithPayload],httpError:");
                if (httpError == null) {
                    httpError2 = com.pushsdk.a.d;
                } else {
                    httpError2 = httpError.toString();
                }
                sb.append(httpError2);
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", sb.toString());
                if (jSONObject != null) {
                    com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.w(u.this.d.e, jSONObject.optString("order_path"));
                    com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.x(u.this.d.e, jSONObject.optLong("cure_ncov", -1L));
                }
                e(i, httpError, errorPayload);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f21605a, false, 13280).f1422a) {
                    return;
                }
                super.onFailure(exc);
                u.this.ah(exc);
            }
        });
    }

    private void bE(int i, final HttpError httpError, final ErrorPayload errorPayload) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, errorPayload}, this, f, false, 13454).f1422a) {
            return;
        }
        Object[] objArr = {Integer.valueOf(i), httpError};
        String str = com.pushsdk.a.d;
        Logger.logI(com.pushsdk.a.d, "\u0005\u000758u\u0005\u0007%s\u0005\u0007%s", "0", objArr);
        long j = this.d.e.H;
        if (j < 0) {
            j = 0;
        } else if (j > 3000) {
            j = 3000;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Checkout).postDelayed("SkuCheckOrderModel#freezeCreateOrder", new Runnable() { // from class: com.xunmeng.pinduoduo.sku_checkout.d.u.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21609a;

            @Override // java.lang.Runnable
            public void run() {
                if (com.android.efix.d.c(new Object[0], this, f21609a, false, 13227).f1422a) {
                    return;
                }
                if (!com.xunmeng.pinduoduo.util.x.a(u.this.e)) {
                    u.this.h.l();
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00074Xg", "0");
                    return;
                }
                u.this.h.l();
                if (errorPayload == null || !u.this.g.e(u.this.e, httpError.getError_code(), errorPayload)) {
                    AlertDialogHelper.build(u.this.e).title(ImString.getString((int) R.string.app_sku_checkout_creat_order_busy)).content(null).showCloseBtn(true).confirm(ImString.getString((int) R.string.app_sku_checkout_confirm)).cancelable(false).canceledOnTouchOutside(false).show();
                }
            }
        }, j);
        Map<String, String> C = com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.C(this.d.e);
        com.xunmeng.pinduoduo.aop_defensor.l.I(C, "order_freeze_time", String.valueOf(j));
        com.xunmeng.pinduoduo.aop_defensor.l.I(C, "order_req_status_code", String.valueOf(i));
        if (httpError != null) {
            str = httpError.toString();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(C, "order_req_http_error", str);
        com.xunmeng.pinduoduo.sku.n.u.w(httpError, "创单冷却", JSONFormatUtils.toJson(C));
    }

    private void bF(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f, false, 13459).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.e.a.f(this.d.e.d, this.d.e.e, str);
    }

    private boolean bG() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f, false, 13460);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return this.d.e.au("order_refresh", 0) == 1;
    }

    private String bH(ActionVO actionVO) {
        JsonElement param;
        JsonElement jsonElement;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{actionVO}, this, f, false, 13462);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        if (actionVO == null || (param = actionVO.getParam()) == null || !param.isJsonObject() || (jsonElement = param.getAsJsonObject().get(BaseFragment.EXTRA_KEY_PUSH_URL)) == null || !jsonElement.isJsonPrimitive() || !jsonElement.getAsJsonPrimitive().e()) {
            return null;
        }
        return jsonElement.getAsJsonPrimitive().getAsString();
    }

    private int bI(ActionVO actionVO) {
        JsonElement param;
        JsonElement jsonElement;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{actionVO}, this, f, false, 13463);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        if (actionVO == null || (param = actionVO.getParam()) == null || !param.isJsonObject() || (jsonElement = param.getAsJsonObject().get("forward_style")) == null || !jsonElement.isJsonPrimitive() || !jsonElement.getAsJsonPrimitive().e()) {
            return 0;
        }
        return jsonElement.getAsJsonPrimitive().getAsInt();
    }

    private void bK(com.xunmeng.pinduoduo.popup.highlayer.a.b bVar, String str) {
        if (com.android.efix.d.c(new Object[]{bVar, str}, this, f, false, 13467).f1422a) {
            return;
        }
        String str2 = null;
        try {
            str2 = Uri.parse(str).getQueryParameter("new_window");
        } catch (Exception e) {
            Logger.e("SkuCheckOrderModel", e);
        }
        if (TextUtils.isEmpty(str2)) {
            bVar.l();
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("1", str2)) {
            bVar.l();
        }
    }

    private String bL() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f, false, 13468);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        boolean z = this.d.e.au("fast_return", -1) == 1;
        String aw = this.d.e.aw("fast_return_url", com.pushsdk.a.d);
        if (!z || TextUtils.isEmpty(aw)) {
            return com.pushsdk.a.d;
        }
        return aw;
    }

    private String bM() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f, false, 13469);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        return this.d.e.aw("system_language", com.pushsdk.a.d);
    }

    private int bN(List<PageStack> list) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{list}, this, f, false, 13470);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        PageStack bh = this.c.bh();
        if (bh == null) {
            return -1;
        }
        for (int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1; u >= 0; u--) {
            PageStack pageStack = (PageStack) com.xunmeng.pinduoduo.aop_defensor.l.y(list, u);
            if (pageStack != null && bh.getPageHash() == pageStack.getPageHash()) {
                return u;
            }
        }
        return -1;
    }

    private boolean ba(boolean z) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 13342);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.s(this.d.e)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Zs", "0");
            if (this.e != null && z) {
                AlertDialogHelper.build(this.e).content(ImString.getString((int) R.string.app_sku_checkout_address_warehouse_no_quantity)).showCloseBtn(true).confirm(ImString.getString((int) R.string.app_sku_common_known)).cancelable(false).show();
            }
            return false;
        }
        return true;
    }

    private void bb(String str, JsonElement jsonElement) {
        if (com.android.efix.d.c(new Object[]{str, jsonElement}, this, f, false, 13345).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "请求创建实名流程&风控活体认证sdk前置校验接口");
        y(str, jsonElement, new CMTCallback<com.xunmeng.pinduoduo.sku_checkout.checkout.data.b.b>() { // from class: com.xunmeng.pinduoduo.sku_checkout.d.u.10

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21597a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.sku_checkout.checkout.data.b.b bVar) {
                b.a aVar;
                if (com.android.efix.d.c(new Object[]{new Integer(i), bVar}, this, f21597a, false, 13246).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "创建实名流程&风控活体认证sdk前置校验接口请求成功！");
                if (bVar != null) {
                    aVar = bVar.b;
                } else {
                    aVar = null;
                }
                if (aVar != null) {
                    u.this.x(aVar);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str2) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, str2}, this, f21597a, false, 13251).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "创建实名流程&风控活体认证sdk前置校验接口请求失败！originResp:" + str2);
                super.onErrorWithOriginResponse(i, httpError, str2);
                u.this.c.aD(ImString.getString((int) R.string.app_sku_checkout_face_cert_create_process_and_validate_fail));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                String str2;
                if (com.android.efix.d.c(new Object[]{exc}, this, f21597a, false, 13255).f1422a) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("创建实名流程&风控活体认证sdk前置校验接口请求失败！ Exception:");
                if (exc != null) {
                    str2 = exc.toString();
                } else {
                    str2 = com.pushsdk.a.d;
                }
                sb.append(str2);
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", sb.toString());
                super.onFailure(exc);
                u.this.c.aD(ImString.getString((int) R.string.app_sku_checkout_face_cert_create_process_and_validate_fail));
            }
        });
    }

    private void bc(OrderResponse orderResponse, Map<String, String> map, com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar, String str) {
        if (com.android.efix.d.c(new Object[]{orderResponse, map, bVar, str}, this, f, false, 13374).f1422a) {
            return;
        }
        if (!com.xunmeng.pinduoduo.util.x.a(this.e)) {
            this.h.l();
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074ZZ", "0");
        } else if ((com.xunmeng.pinduoduo.sku_checkout.i.a.g() && com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.j(this.d.e.m) <= 0) || com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.n(this.d.e.m) == 7) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007500", "0");
            bl();
        } else if (bVar == null) {
            this.h.l();
            this.c.aD(ImString.getString((int) R.string.app_sku_checkout_pay_channel_no_selected));
            Logger.logE(com.pushsdk.a.d, "\u0005\u0007501", "0");
            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "当前未选中支付方式");
        } else {
            PayMethod payMethod = bVar.b;
            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "预支付流程开始，当前支付方式为：" + payMethod.toString());
            PayParam H = H(bVar, orderResponse, map, str);
            IPaymentService N = N();
            OnResultFragment a2 = com.xunmeng.pinduoduo.checkout_core.startforresult.a.a(this.e);
            if (a2 == null) {
                this.h.l();
                Logger.logE(com.pushsdk.a.d, "\u0005\u000750y", "0");
            } else if (N != null) {
                if (!this.h.i()) {
                    this.h.w(bVar.n);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000750z", "0");
                    I(N, a2, H);
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u000750A", "0");
            } else {
                this.h.l();
                Logger.logI(com.pushsdk.a.d, "\u0005\u000750B", "0");
            }
        }
    }

    private void bd(PayParam payParam) {
        String str;
        if (!com.android.efix.d.c(new Object[]{payParam}, this, f, false, 13387).f1422a && (str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.c.aZ()).h(al.f21542a).h(am.f21543a).h(new com.xunmeng.pinduoduo.arch.foundation.a.c<com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b, JsonElement>() { // from class: com.xunmeng.pinduoduo.sku_checkout.d.u.12

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21599a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            /* renamed from: c */
            public JsonElement apply(com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.b bVar) {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[]{bVar}, this, f21599a, false, 13250);
                if (c2.f1422a) {
                    return (JsonElement) c2.b;
                }
                if (bVar.h != null) {
                    return bVar.h;
                }
                return bVar.B();
            }
        }).h(an.f21544a).j(null)) != null) {
            payParam.addExtra("promotion_info", str);
        }
    }

    private void be(PayParam payParam, PayMethod payMethod) {
        if (com.android.efix.d.c(new Object[]{payParam, payMethod}, this, f, false, 13391).f1422a || !PayMethod.isAlternativeType(15, payMethod.type)) {
            return;
        }
        InstallmentItemInfo installmentItemInfo = (InstallmentItemInfo) payMethod.getExtra("key_selected_huan_tai_installment");
        if (installmentItemInfo != null) {
            payParam.setTerm(String.valueOf(installmentItemInfo.term));
        }
        bj();
    }

    private void bf(PayParam payParam, PayMethod payMethod) {
        if (com.android.efix.d.c(new Object[]{payParam, payMethod}, this, f, false, 13393).f1422a || !PayMethod.isAlternativeType(14, payMethod.type)) {
            return;
        }
        d.a aVar = (d.a) payMethod.getExtra("key_selected_installment");
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a.a aVar2 = this.c.aZ().A;
        if (aVar2 != null && aVar != null) {
            payParam.addExtra("app_id", String.valueOf(45001));
            payParam.addExtra("bind_id", aVar2.f13213a);
            payParam.setTerm(String.valueOf(aVar.f13194a));
            if (!com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.checkout_core.data.pay.d) payMethod.getExtra("pay_method_credit_card")).h(ao.f21545a).h(ap.f21546a).j(false))) {
                bi();
            }
        }
    }

    private void bg(PayParam payParam, PayMethod payMethod) {
        if (com.android.efix.d.c(new Object[]{payParam, payMethod}, this, f, false, 13395).f1422a) {
            return;
        }
        HuabeiInstallment huabeiInstallment = (HuabeiInstallment) payMethod.getExtra("installment");
        if (huabeiInstallment != null) {
            payParam.setTerm(String.valueOf(huabeiInstallment.term));
        }
        if (PayMethod.isAlternativeType(7, payMethod.type)) {
            bh();
        }
    }

    private void bh() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 13397).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc.n(this.d.e);
        this.c.bx(this.d.e.s);
    }

    private void bi() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 13398).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc.o(this.d.e);
        this.c.bw(this.d.e.s);
    }

    private void bj() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 13400).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc.p(this.d.e);
        if (this.d.e != null) {
            this.c.bv(this.d.e.s);
        }
    }

    private void bk() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 13401).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc.q(this.d.e);
    }

    private void bl() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 13402).f1422a) {
            return;
        }
        bm();
    }

    private void bm() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 13404).f1422a) {
            return;
        }
        if (E()) {
            OrderResponse orderResponse = this.d.e.o;
            if (orderResponse == null) {
                this.h.l();
                return;
            } else if (this.h.j()) {
                return;
            } else {
                this.h.x();
                ((IPayService) Router.build("PAY_MODULE_SERVICE").getModuleService(IPayService.class)).callPayCheck(new com.xunmeng.pinduoduo.pay_core.paycheck.b(orderResponse.order_sn, null), new com.xunmeng.pinduoduo.pay_core.paycheck.a() { // from class: com.xunmeng.pinduoduo.sku_checkout.d.u.14

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f21600a;

                    @Override // com.xunmeng.pinduoduo.pay_core.paycheck.a
                    public boolean b() {
                        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f21600a, false, 13258);
                        if (c2.f1422a) {
                            return ((Boolean) c2.b).booleanValue();
                        }
                        return com.xunmeng.pinduoduo.util.x.a(u.this.e);
                    }

                    @Override // com.xunmeng.pinduoduo.pay_core.paycheck.a
                    public void d(PayCheckResp payCheckResp, boolean z) {
                        String str;
                        if (com.android.efix.d.c(new Object[]{payCheckResp, new Byte(z ? (byte) 1 : (byte) 0)}, this, f21600a, false, 13260).f1422a) {
                            return;
                        }
                        Object[] objArr = new Object[1];
                        if (payCheckResp != null) {
                            str = payCheckResp.toString();
                        } else {
                            str = com.pushsdk.a.d;
                        }
                        objArr[0] = str;
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Xx\u0005\u0007%s", "0", objArr);
                        u.this.h.y();
                        u.this.K(z);
                    }

                    @Override // com.xunmeng.pinduoduo.pay_core.paycheck.a
                    public void e(int i, String str) {
                        if (com.android.efix.d.c(new Object[]{new Integer(i), str}, this, f21600a, false, 13262).f1422a) {
                            return;
                        }
                        HttpError httpError = new HttpError();
                        httpError.setError_code(i);
                        httpError.setError_msg(str);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074XN\u0005\u0007%s", "0", httpError.toString());
                        com.xunmeng.pinduoduo.sku.n.u.w(httpError, "execPayCheckPolling failure", httpError.toString());
                        u.this.h.y();
                        u.this.K(false);
                    }

                    @Override // com.xunmeng.pinduoduo.pay_core.paycheck.a
                    public void f(Exception exc) {
                        if (com.android.efix.d.c(new Object[]{exc}, this, f21600a, false, 13265).f1422a) {
                            return;
                        }
                        u.this.h.y();
                        u.this.K(false);
                    }

                    @Override // com.xunmeng.pinduoduo.pay_core.paycheck.a
                    public Object c() {
                        return null;
                    }
                });
                return;
            }
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u000752o", "0");
        an(-1, "[execPayCheckPolling] order is not created");
    }

    private void bn(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f, false, 13408).f1422a) {
            return;
        }
        String str2 = this.d.e.h;
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "group_order_id", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "order_sn", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.d.e).h(aq.f21547a).h(ar.f21548a).j(null));
        String k = com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.k(str, hashMap);
        Logger.logI("SkuCheckOrderModel", "[jumpToLive] url:" + k, "0");
        RouterService.getInstance().builder(this.e, k).r();
        this.c.bc();
    }

    private void bo() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 13410).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.w()) {
            bp();
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000753s", "0");
        OrderResponse orderResponse = this.d.e.o;
        if (this.e != null && orderResponse != null) {
            com.xunmeng.pinduoduo.router.e.v(this.e, orderResponse.order_sn, 0, null);
            this.c.aj();
        }
        this.c.bc();
    }

    private void bp() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 13412).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000753Y", "0");
        OrderResponse orderResponse = this.d.e.o;
        if (this.e != null && orderResponse != null) {
            RouterService.getInstance().go(this.e, com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.h(orderResponse.order_sn, orderResponse.prepay_url), null);
            this.c.aj();
        }
        this.c.bc();
    }

    private void bq() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 13413).f1422a) {
            return;
        }
        if (bJ()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000754s", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000754Y", "0");
        if (this.e == null) {
            return;
        }
        this.c.aj();
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar = this.d.e.m;
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.d.e).h(at.f21550a).h(au.f21551a).j(null);
        if (aVar != null && !TextUtils.isEmpty(aVar.k)) {
            RouterService.getInstance().builder(this.e, com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.g(aVar.k, this.d.e.h, this.d.e.K, str, br())).r();
        } else {
            com.xunmeng.pinduoduo.router.e.t(this.e, com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.f(this.d.e.h, this.d.e.K, str));
        }
        this.c.bc();
    }

    private int br() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f, false, 13414);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a aVar = this.c.aZ().q;
        if (aVar != null) {
            return aVar.c;
        }
        return 0;
    }

    private String bs() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f, false, 13415);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a aVar = this.c.aZ().q;
        if (aVar != null) {
            return aVar.d;
        }
        return null;
    }

    private void bt() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 13416).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000755w", "0");
        this.c.ac();
    }

    private void bu(PayResult payResult) {
        if (com.android.efix.d.c(new Object[]{payResult}, this, f, false, 13420).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000756H", "0");
        this.h.l();
        bv(payResult);
    }

    private void bv(PayResult payResult) {
        if (com.android.efix.d.c(new Object[]{payResult}, this, f, false, 13421).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000756I", "0");
        this.c.bs(payResult);
    }

    private void bw(PayResult payResult) {
        if (com.android.efix.d.c(new Object[]{payResult}, this, f, false, 13422).f1422a) {
            return;
        }
        if (payResult == null) {
            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "支付挽留弹窗（payResult为null）");
            bu(null);
            return;
        }
        int payResult2 = payResult.getPayResult();
        if (payResult2 != 2) {
            if (payResult2 != 3) {
                if (payResult2 != 4) {
                    J(false);
                    return;
                } else if (payResult.getPaymentType() == 2) {
                    an(-1, "[onPayCheckNotPaid] notinstall");
                    return;
                } else {
                    this.c.aD(ImString.getString((int) R.string.app_sku_checkout_uninstall_app));
                    com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "支付挽留弹窗（未安装相关应用）");
                    bu(payResult);
                    return;
                }
            }
            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "支付挽留弹窗（用户取消支付）");
            bu(payResult);
        } else if (payResult.getPayResultCode() != 60105 && payResult.getPayResultCode() != 60100) {
            J(false);
        } else {
            an(-1, "[onPayCheckNotPaid] failed");
        }
    }

    private void bx(final boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 13430).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.a H = com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.H((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.d.e).h(aw.f21552a).h(ax.f21553a).j(null), this.d.e);
        if (H != null && z) {
            H.f21480a = true;
        }
        this.d.R(new com.xunmeng.pinduoduo.pay_core.error.h<com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a>() { // from class: com.xunmeng.pinduoduo.sku_checkout.d.u.17

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21603a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), aVar}, this, f21603a, false, 13264).f1422a || !com.xunmeng.pinduoduo.util.x.a(u.this.e)) {
                    return;
                }
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "创单后刷新请求morgan接口成功");
                u.this.V(aVar);
                u.this.aa(aVar, false, z);
                u.this.U(aVar.E);
            }

            @Override // com.xunmeng.pinduoduo.pay_core.error.h
            public void e(int i, HttpError httpError, ErrorPayload errorPayload) {
                String httpError2;
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, errorPayload}, this, f21603a, false, 13272).f1422a) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("创单后刷新请求morgan接口失败（无降级行为）[onResponseErrorWithPayload],httpError:");
                if (httpError == null) {
                    httpError2 = com.pushsdk.a.d;
                } else {
                    httpError2 = httpError.toString();
                }
                sb.append(httpError2);
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", sb.toString());
                u.this.ad();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                String str;
                if (com.android.efix.d.c(new Object[]{exc}, this, f21603a, false, 13268).f1422a) {
                    return;
                }
                super.onFailure(exc);
                StringBuilder sb = new StringBuilder();
                sb.append("创单后刷新请求morgan接口失败（无降级行为）[onFailure],Exception:");
                if (exc != null) {
                    str = exc.toString();
                } else {
                    str = com.pushsdk.a.d;
                }
                sb.append(str);
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", sb.toString());
                u.this.ad();
            }
        }, H);
    }

    private boolean bz(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{aVar}, this, f, false, 13438);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (aVar == null || aVar.L != 1) {
            return false;
        }
        this.c.bF();
        return true;
    }

    public static void y(String str, JsonElement jsonElement, CMTCallback<com.xunmeng.pinduoduo.sku_checkout.checkout.data.b.b> cMTCallback) {
        if (com.android.efix.d.c(new Object[]{str, jsonElement, cMTCallback}, null, f, true, 13351).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("snapshot_id", str);
            jSONObject.put("extMap", jsonElement);
        } catch (JSONException e) {
            Logger.e("SkuCheckOrderModel", e);
        }
        HttpCall.get().method("post").url(com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.l()).params(jSONObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(cMTCallback).build().execute();
    }

    public static void z(String str, String str2, String str3, CMTCallback<com.xunmeng.pinduoduo.sku_checkout.checkout.data.b.a> cMTCallback) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3, cMTCallback}, null, f, true, 13355).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("verify_auth_token", str);
            jSONObject.put("ticket", str2);
            jSONObject.put("process_id", str3);
        } catch (JSONException e) {
            Logger.e("SkuCheckOrderModel", e);
        }
        HttpCall.get().method("post").url(com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.m()).params(jSONObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(cMTCallback).build().execute();
    }

    public void A(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f, false, 13361).f1422a) {
            return;
        }
        this.c.bi(str);
    }

    public void B(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 13363).f1422a) {
            return;
        }
        this.c.bj(z);
    }

    public void C() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 13364).f1422a) {
            return;
        }
        B(true);
    }

    public void D() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 13366).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "刷新前清除订单信息");
        this.d.e.am(null);
        this.d.e.h = null;
        this.h.l();
        bk();
    }

    public boolean E() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f, false, 13367);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        OrderResponse orderResponse = this.d.e.o;
        return (orderResponse == null || TextUtils.isEmpty(orderResponse.order_sn)) ? false : true;
    }

    public void F(OrderResponse orderResponse, Map<String, String> map, com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar) {
        if (com.android.efix.d.c(new Object[]{orderResponse, map, bVar}, this, f, false, 13370).f1422a || this.h.e()) {
            return;
        }
        this.h.k();
        bc(orderResponse, map, bVar, null);
    }

    public void G(OrderResponse orderResponse) {
        if (com.android.efix.d.c(new Object[]{orderResponse}, this, f, false, 13372).f1422a) {
            return;
        }
        String[] strArr = new String[1];
        bc(orderResponse, null, com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc.i(this.d.e, strArr), strArr[0]);
    }

    public void I(IPaymentService iPaymentService, BaseFragment baseFragment, PayParam payParam) {
        if (com.android.efix.d.c(new Object[]{iPaymentService, baseFragment, payParam}, this, f, false, 13389).f1422a) {
            return;
        }
        Window O = this.c.O();
        if (O != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000751k", "0");
            View q = this.c.q();
            payParam.setPayBiz(PayBiz.SKU_CHECKOUT);
            iPaymentService.pay(baseFragment, O, q, payParam, this.aN);
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u000751R", "0");
        com.xunmeng.pinduoduo.sku.n.u.E();
    }

    public void J(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 13406).f1422a) {
            return;
        }
        this.h.l();
        if (z) {
            String bs = bs();
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.au() && ((br() == 2 || br() == 3) && !TextUtils.isEmpty(bs))) {
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "支付成功：跳直播");
                bn(bs);
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000752V", "0");
                if (!TextUtils.isEmpty(this.d.e.h)) {
                    com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "支付成功：跳团页面");
                    bq();
                } else {
                    com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "支付成功：跳订单详情页");
                    bo();
                }
            }
        } else {
            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "支付失败：跳订单详情页");
            bo();
        }
        this.c.bc();
    }

    public void K(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 13417).f1422a) {
            return;
        }
        if (z) {
            J(true);
        } else {
            an(-1, "[onResPayCheckResult] not paid");
        }
    }

    public void L(PayResult payResult, boolean z) {
        if (com.android.efix.d.c(new Object[]{payResult, new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 13418).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007569\u0005\u0007%s", "0", Boolean.valueOf(z));
        if (z) {
            String i = com.xunmeng.pinduoduo.basekit.util.l.i(payResult.paySuccessExtra, "inner_pay_score");
            Logger.logI("SkuCheckOrderModel", "[onResPayCheckResultV2] innerPayCore:" + i + " abPaySuccessActivityType:" + com.xunmeng.pinduoduo.sku_checkout.i.a.aq(), "0");
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.aq() && i != null) {
                M(i);
                return;
            } else {
                J(true);
                return;
            }
        }
        List<Integer> e = com.xunmeng.pinduoduo.sku_checkout.i.c.e();
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.c()) {
            bw(payResult);
        } else if (com.xunmeng.pinduoduo.sku_checkout.i.a.d() && e != null && e.contains(Integer.valueOf(payResult.getPaymentType()))) {
            bw(payResult);
        } else {
            an(-1, "[onResPayCheckResultV2] not paid");
        }
    }

    public void M(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f, false, 13419).f1422a) {
            return;
        }
        Activity d2 = com.xunmeng.pinduoduo.util.x.d(this.e);
        if (d2 != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("inner_pay_score", str);
                jSONObject.put(PayCheckReq.EXTRA_INFO_KEY_PAY_TICKET, com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.u(this.d.e));
            } catch (JSONException e) {
                Logger.e("SkuCheckOrderModel", "[loadSuccessActivityType] json object put failed", e);
            }
            com.xunmeng.pinduoduo.popup.j.w().b(com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.x()).e(jSONObject).c("credit_sign").s(new com.xunmeng.pinduoduo.popup.highlayer.e() { // from class: com.xunmeng.pinduoduo.sku_checkout.d.u.15

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f21601a;

                @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                public void b(com.xunmeng.pinduoduo.popup.highlayer.a aVar, int i, String str2) {
                    if (com.android.efix.d.c(new Object[]{aVar, new Integer(i), str2}, this, f21601a, false, 13274).f1422a) {
                        return;
                    }
                    super.b(aVar, i, str2);
                    com.xunmeng.pinduoduo.sku.n.u.F("credit_sign", i, str2);
                    u.this.J(true);
                }

                @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                public void c(com.xunmeng.pinduoduo.popup.highlayer.a aVar, int i, String str2) {
                    if (com.android.efix.d.c(new Object[]{aVar, new Integer(i), str2}, this, f21601a, false, 13269).f1422a) {
                        return;
                    }
                    super.c(aVar, i, str2);
                    com.xunmeng.pinduoduo.sku.n.u.F("credit_sign", i, str2);
                    u.this.J(true);
                }

                /* JADX WARN: Removed duplicated region for block: B:31:0x0087  */
                @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void e(com.xunmeng.pinduoduo.popup.highlayer.a r7, com.xunmeng.pinduoduo.popup.base.PopupState r8, com.xunmeng.pinduoduo.popup.base.PopupState r9) {
                    /*
                        r6 = this;
                        r0 = 3
                        java.lang.Object[] r0 = new java.lang.Object[r0]
                        r1 = 0
                        r0[r1] = r7
                        r2 = 1
                        r0[r2] = r8
                        r3 = 2
                        r0[r3] = r9
                        com.android.efix.a r3 = com.xunmeng.pinduoduo.sku_checkout.d.u.AnonymousClass15.f21601a
                        r4 = 13263(0x33cf, float:1.8585E-41)
                        com.android.efix.e r0 = com.android.efix.d.c(r0, r6, r3, r1, r4)
                        boolean r0 = r0.f1422a
                        if (r0 == 0) goto L19
                        return
                    L19:
                        super.e(r7, r8, r9)
                        com.xunmeng.pinduoduo.popup.base.PopupState r8 = com.xunmeng.pinduoduo.popup.base.PopupState.IMPRN
                        if (r9 != r8) goto L25
                        com.xunmeng.pinduoduo.sku_checkout.d.u r8 = com.xunmeng.pinduoduo.sku_checkout.d.u.this
                        r8.C()
                    L25:
                        com.xunmeng.pinduoduo.popup.base.PopupState r8 = com.xunmeng.pinduoduo.popup.base.PopupState.DISMISSED
                        if (r9 == r8) goto L2a
                        return
                    L2a:
                        java.lang.Object r7 = r7.getCompleteResult()
                        org.json.JSONObject r7 = (org.json.JSONObject) r7
                        java.lang.String r8 = "SkuCheckOrderModel"
                        r9 = 0
                        if (r7 != 0) goto L37
                        r0 = 0
                        goto L3d
                    L37:
                        java.lang.String r0 = "confirmed"
                        int r0 = r7.optInt(r0)     // Catch: java.lang.Exception -> L59
                    L3d:
                        if (r7 != 0) goto L40
                        goto L46
                    L40:
                        java.lang.String r3 = "signStatus"
                        int r1 = r7.optInt(r3)     // Catch: java.lang.Exception -> L56
                    L46:
                        if (r7 != 0) goto L49
                        goto L63
                    L49:
                        java.lang.String r3 = "toast"
                        java.lang.String r7 = r7.optString(r3)     // Catch: java.lang.Exception -> L51
                        r9 = r7
                        goto L63
                    L51:
                        r7 = move-exception
                        r5 = r1
                        r1 = r0
                        r0 = r5
                        goto L5b
                    L56:
                        r7 = move-exception
                        r1 = r0
                        goto L5a
                    L59:
                        r7 = move-exception
                    L5a:
                        r0 = 0
                    L5b:
                        java.lang.String r3 = "[loadSuccessActivityType] onStateChange"
                        com.xunmeng.core.log.Logger.e(r8, r3, r7)
                        r5 = r1
                        r1 = r0
                        r0 = r5
                    L63:
                        java.lang.StringBuilder r7 = new java.lang.StringBuilder
                        r7.<init>()
                        java.lang.String r3 = "[loadSuccessActivityType] confirmed:"
                        r7.append(r3)
                        r7.append(r0)
                        java.lang.String r0 = " signStatus:"
                        r7.append(r0)
                        r7.append(r1)
                        java.lang.String r7 = r7.toString()
                        java.lang.String r0 = "0"
                        com.xunmeng.core.log.Logger.logI(r8, r7, r0)
                        boolean r7 = android.text.TextUtils.isEmpty(r9)
                        if (r7 != 0) goto L92
                        com.xunmeng.pinduoduo.sku_checkout.d.u r7 = com.xunmeng.pinduoduo.sku_checkout.d.u.this
                        android.content.Context r7 = r7.e
                        android.app.Activity r7 = com.xunmeng.pinduoduo.util.x.d(r7)
                        com.aimi.android.common.util.ActivityToastUtil.showActivityToast(r7, r9)
                    L92:
                        com.xunmeng.pinduoduo.sku_checkout.d.u r7 = com.xunmeng.pinduoduo.sku_checkout.d.u.this
                        r7.J(r2)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.sku_checkout.d.u.AnonymousClass15.e(com.xunmeng.pinduoduo.popup.highlayer.a, com.xunmeng.pinduoduo.popup.base.PopupState, com.xunmeng.pinduoduo.popup.base.PopupState):void");
                }
            }).r(av.b).n().k(true).A(d2);
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u000756a", "0");
        com.xunmeng.pinduoduo.sku.n.u.K("SkuCheckOrderModel[loadSuccessActivityType] activity is null");
        J(true);
    }

    public IPaymentService N() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f, false, 13423);
        if (c2.f1422a) {
            return (IPaymentService) c2.b;
        }
        if (this.aB == null) {
            this.aB = (IPaymentService) Router.build(IPaymentService.NAME).getModuleService(IPaymentService.class);
        }
        return this.aB;
    }

    public void O(PayResult payResult, d dVar) {
        if (com.android.efix.d.c(new Object[]{payResult, dVar}, this, f, false, 13424).f1422a) {
            return;
        }
        int paymentType = payResult.getPaymentType();
        if (PayMethod.isAlternativeType(paymentType, 6) && payResult.isPayResult() == 1) {
            dVar.c(payResult);
        } else if (PayMethod.isAlternativeType(paymentType, 13) && payResult.isPayResult() == 1) {
            dVar.d();
        } else {
            int i = payResult.period;
            if (i != 4) {
                if (i != 5) {
                    if (i != 6) {
                        if (i != 7) {
                            if (i != 11) {
                                switch (i) {
                                    case 51:
                                    case 52:
                                    case 53:
                                        break;
                                    default:
                                        dVar.j(payResult);
                                        return;
                                }
                            } else {
                                dVar.i(payResult);
                                return;
                            }
                        } else {
                            dVar.h(payResult);
                            return;
                        }
                    } else {
                        dVar.g(payResult);
                        return;
                    }
                }
                dVar.f(payResult);
                return;
            }
            dVar.e(payResult);
        }
    }

    public void P(com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b bVar, boolean z, boolean z2) {
        if (com.android.efix.d.c(new Object[]{bVar, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f, false, 13425).f1422a) {
            return;
        }
        if (!z2 && this.h.e()) {
            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "下单过程中，禁止刷新");
            return;
        }
        if (!z && E()) {
            this.c.bt();
        }
        if (ae()) {
            bx(z2);
        } else {
            R(bVar);
        }
    }

    public void Q(com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b bVar, boolean z) {
        if (com.android.efix.d.c(new Object[]{bVar, new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 13426).f1422a) {
            return;
        }
        P(bVar, z, false);
    }

    public void R(com.xunmeng.pinduoduo.sku_checkout.checkout.data.c.b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, f, false, 13427).f1422a) {
            return;
        }
        this.aG = true;
        this.aH = bVar.k;
        this.i = new com.xunmeng.pinduoduo.pay_core.error.h<com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a>() { // from class: com.xunmeng.pinduoduo.sku_checkout.d.u.16

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21602a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
                SkuEntity y;
                Integer num = new Integer(i);
                boolean z = false;
                if (com.android.efix.d.c(new Object[]{num, aVar}, this, f21602a, false, 13273).f1422a || this != u.this.i || !com.xunmeng.pinduoduo.util.x.a(u.this.e)) {
                    return;
                }
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "创单前刷新请求morgan接口成功");
                if (!u.this.S()) {
                    return;
                }
                if (com.xunmeng.pinduoduo.sku_checkout.i.a.bF() && (y = u.this.d.y()) != null && !TextUtils.equals(y.getSku_id(), com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aj(aVar))) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074Xu", "0");
                } else {
                    z = true;
                }
                if (z) {
                    u.this.V(aVar);
                }
                u.this.Z(aVar);
                u.this.T("onResponseSuccess");
                u.this.c.aR(true);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a parseResponseString(String str) throws Throwable {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, this, f21602a, false, 13303);
                if (c2.f1422a) {
                    return (com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a) c2.b;
                }
                Logger.logD("SkuCheckOrderModel", "[refreshNoOrderData] " + str, "0");
                u.this.c.L(str);
                return (com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a) super.parseResponseString(str);
            }

            @Override // com.xunmeng.pinduoduo.pay_core.error.h
            public void e(int i, HttpError httpError, ErrorPayload errorPayload) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, errorPayload}, this, f21602a, false, 13301).f1422a || this != u.this.i) {
                    return;
                }
                if (httpError != null && com.xunmeng.pinduoduo.util.x.a(u.this.e)) {
                    u.this.g.e(u.this.e, httpError.getError_code(), errorPayload);
                }
                com.xunmeng.pinduoduo.sku.n.u.C(httpError, u.this.j);
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0048 A[Catch: JSONException -> 0x0036, TryCatch #0 {JSONException -> 0x0036, blocks: (B:10:0x002c, B:16:0x0039, B:20:0x004c, B:24:0x0058, B:28:0x006d, B:29:0x0073, B:19:0x0048), top: B:34:0x002c }] */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x006a A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
            @Override // com.xunmeng.pinduoduo.pay_core.error.h
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void g(int r6, com.xunmeng.pinduoduo.basekit.http.entity.HttpError r7, com.xunmeng.pinduoduo.pay_core.error.ErrorPayload r8, org.json.JSONObject r9) {
                /*
                    r5 = this;
                    r0 = 4
                    java.lang.Object[] r0 = new java.lang.Object[r0]
                    java.lang.Integer r1 = new java.lang.Integer
                    r1.<init>(r6)
                    r2 = 0
                    r0[r2] = r1
                    r1 = 1
                    r0[r1] = r7
                    r3 = 2
                    r0[r3] = r8
                    r3 = 3
                    r0[r3] = r9
                    com.android.efix.a r3 = com.xunmeng.pinduoduo.sku_checkout.d.u.AnonymousClass16.f21602a
                    r4 = 13294(0x33ee, float:1.8629E-41)
                    com.android.efix.e r0 = com.android.efix.d.c(r0, r5, r3, r2, r4)
                    boolean r0 = r0.f1422a
                    if (r0 == 0) goto L21
                    return
                L21:
                    com.xunmeng.pinduoduo.sku_checkout.d.u r0 = com.xunmeng.pinduoduo.sku_checkout.d.u.this
                    com.xunmeng.pinduoduo.pay_core.error.h<com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a> r0 = r0.i
                    if (r5 == r0) goto L28
                    return
                L28:
                    java.lang.String r0 = "SkuCheckOrderModel"
                    if (r9 == 0) goto L38
                    java.lang.String r3 = "not_degrade_sku"
                    boolean r9 = r9.getBoolean(r3)     // Catch: org.json.JSONException -> L36
                    if (r9 == 0) goto L38
                    r9 = 1
                    goto L39
                L36:
                    r9 = move-exception
                    goto L79
                L38:
                    r9 = 0
                L39:
                    java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: org.json.JSONException -> L36
                    r3.<init>()     // Catch: org.json.JSONException -> L36
                    java.lang.String r4 = "创单前刷新请求morgan接口失败[onResponseErrorWithPayload],httpError:"
                    r3.append(r4)     // Catch: org.json.JSONException -> L36
                    if (r7 != 0) goto L48
                    java.lang.String r4 = ""
                    goto L4c
                L48:
                    java.lang.String r4 = r7.toString()     // Catch: org.json.JSONException -> L36
                L4c:
                    r3.append(r4)     // Catch: org.json.JSONException -> L36
                    java.lang.String r4 = ",是否降级为商详数据:"
                    r3.append(r4)     // Catch: org.json.JSONException -> L36
                    if (r9 != 0) goto L57
                    goto L58
                L57:
                    r1 = 0
                L58:
                    r3.append(r1)     // Catch: org.json.JSONException -> L36
                    java.lang.String r1 = r3.toString()     // Catch: org.json.JSONException -> L36
                    com.xunmeng.pinduoduo.sku.n.r.c(r0, r1)     // Catch: org.json.JSONException -> L36
                    com.xunmeng.pinduoduo.sku_checkout.d.u r1 = com.xunmeng.pinduoduo.sku_checkout.d.u.this     // Catch: org.json.JSONException -> L36
                    boolean r1 = r1.S()     // Catch: org.json.JSONException -> L36
                    if (r1 != 0) goto L6b
                    return
                L6b:
                    if (r9 == 0) goto L73
                    com.xunmeng.pinduoduo.sku_checkout.d.u r9 = com.xunmeng.pinduoduo.sku_checkout.d.u.this     // Catch: org.json.JSONException -> L36
                    r9.ac()     // Catch: org.json.JSONException -> L36
                    goto L99
                L73:
                    com.xunmeng.pinduoduo.sku_checkout.d.u r9 = com.xunmeng.pinduoduo.sku_checkout.d.u.this     // Catch: org.json.JSONException -> L36
                    r9.ab()     // Catch: org.json.JSONException -> L36
                    goto L99
                L79:
                    com.xunmeng.core.log.Logger.e(r0, r9)
                    java.lang.StringBuilder r1 = new java.lang.StringBuilder
                    r1.<init>()
                    java.lang.String r3 = "创单前刷新请求morgan接口失败（降级为商详数据）,JSONException:"
                    r1.append(r3)
                    java.lang.String r9 = r9.toString()
                    r1.append(r9)
                    java.lang.String r9 = r1.toString()
                    com.xunmeng.pinduoduo.sku.n.r.c(r0, r9)
                    com.xunmeng.pinduoduo.sku_checkout.d.u r9 = com.xunmeng.pinduoduo.sku_checkout.d.u.this
                    r9.ab()
                L99:
                    r5.e(r6, r7, r8)
                    com.xunmeng.pinduoduo.sku_checkout.d.u r6 = com.xunmeng.pinduoduo.sku_checkout.d.u.this
                    java.lang.String r7 = "onResponseErrorWithPayload"
                    r6.T(r7)
                    com.xunmeng.pinduoduo.sku_checkout.d.u r6 = com.xunmeng.pinduoduo.sku_checkout.d.u.this
                    com.xunmeng.pinduoduo.sku_checkout.g.a r6 = r6.c
                    r6.aR(r2)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.sku_checkout.d.u.AnonymousClass16.g(int, com.xunmeng.pinduoduo.basekit.http.entity.HttpError, com.xunmeng.pinduoduo.pay_core.error.ErrorPayload, org.json.JSONObject):void");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                String str;
                if (com.android.efix.d.c(new Object[]{exc}, this, f21602a, false, 13290).f1422a || this != u.this.i) {
                    return;
                }
                super.onFailure(exc);
                StringBuilder sb = new StringBuilder();
                sb.append("创单前刷新请求morgan接口失败（降级为商详数据）[onFailure],Exception:");
                if (exc != null) {
                    str = exc.toString();
                } else {
                    str = com.pushsdk.a.d;
                }
                sb.append(str);
                com.xunmeng.pinduoduo.sku.n.r.c("SkuCheckOrderModel", sb.toString());
                if (!u.this.S()) {
                    return;
                }
                u.this.ab();
                u.this.T("onFailure");
                u.this.c.aR(false);
            }
        };
        this.d.Q(this.i, bVar);
    }

    public boolean S() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f, false, 13428);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (!com.xunmeng.pinduoduo.sku_checkout.i.a.ai() || !this.h.b || this.h.c) {
            return true;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "支付过程中屏蔽请求后刷新, checkoutStatus:" + this.h);
        return false;
    }

    public void T(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f, false, 13429).f1422a) {
            return;
        }
        this.h.n();
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.y() && this.aI) {
            com.xunmeng.pinduoduo.sku.n.u.J(System.currentTimeMillis() - this.aJ, str);
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.E() && this.k.hasMessages(4)) {
                this.k.removeMessages(4);
                if (com.xunmeng.pinduoduo.sku_checkout.i.a.bQ() && !aY(true)) {
                    com.xunmeng.pinduoduo.sku.n.r.c("SkuCheckOrderModel", "morgan刷新完毕，拦截触发继续创单: 地址错误");
                    aX("over wait address err");
                    com.xunmeng.pinduoduo.sku.n.u.w(null, "create order failed", "over wait address err");
                    this.h.l();
                } else {
                    r();
                    com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "morgan刷新完毕，自动触发继续创单");
                }
            }
        }
        this.aG = false;
        this.aI = false;
    }

    public void U(JsonElement jsonElement) {
        JsonElement ai;
        if (com.android.efix.d.c(new Object[]{jsonElement}, this, f, false, 13431).f1422a || jsonElement == null || (ai = this.c.aZ().ai()) == null) {
            return;
        }
        try {
            if (jsonElement.getAsJsonObject().has("order_refresh_not_display_address")) {
                JsonObject asJsonObject = ai.getAsJsonObject();
                asJsonObject.add("order_refresh_not_display_address", jsonElement.getAsJsonObject().get("order_refresh_not_display_address"));
                com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar = this.c.aZ().m;
                if (aVar != null) {
                    aVar.E = new com.google.gson.k().a(asJsonObject.toString());
                }
            }
        } catch (Exception e) {
            Logger.logD("SkuCheckOrderModel", com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
        }
    }

    public void V(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        if (!com.android.efix.d.c(new Object[]{aVar}, this, f, false, 13432).f1422a && aVar != null) {
            com.xunmeng.pinduoduo.checkout_core.data.j jVar = aVar.n;
            GoodVO goodVO = aVar.l;
            if (jVar != null && !TextUtils.isEmpty(jVar.f13187a)) {
                this.aK = jVar.f13187a;
            }
            if (goodVO != null) {
                this.aL = goodVO.getGoodsNumber();
            }
            this.j = false;
        }
    }

    public void W(CMTCallback<FavMallResponse> cMTCallback, String str, String str2, String str3, String str4) {
        if (com.android.efix.d.c(new Object[]{cMTCallback, str, str2, str3, str4}, this, f, false, 13433).f1422a) {
            return;
        }
        this.d.aa(cMTCallback, str, str2, str3, str4);
    }

    public void Y(String str, String str2, String str3, final b bVar) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3, bVar}, this, f, false, 13435).f1422a || this.h.f()) {
            return;
        }
        this.h.o();
        Logger.logI(com.pushsdk.a.d, "\u0005\u000756J", "0");
        String str4 = null;
        Postcard postcard = (Postcard) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.d.h).h(ba.f21555a).j(null);
        if (postcard != null) {
            str4 = postcard.getOcValue("_oc_source");
        }
        br.b(str, str2, str4, str3, this.c.aq(), br.a(), new com.xunmeng.pinduoduo.sku_checkout.entity.t(this, bVar) { // from class: com.xunmeng.pinduoduo.sku_checkout.d.bb

            /* renamed from: a  reason: collision with root package name */
            private final u f21556a;
            private final u.b b;

            @Override // com.xunmeng.pinduoduo.sku_checkout.entity.t
            public void e(boolean z, JsonElement jsonElement, JsonElement jsonElement2, String str5, int i, String str6) {
                this.f21556a.at(this.b, z, jsonElement, jsonElement2, str5, i, str6);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21556a = this;
                this.b = bVar;
            }
        }, this.d.e.aI(), this.d.e.K);
    }

    public void Z(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, f, false, 13436).f1422a) {
            return;
        }
        aa(aVar, true, true);
    }

    @Override // com.xunmeng.pinduoduo.pay_core.error.a.InterfaceC0769a
    public void a(int i, ActionVO actionVO) {
        if (!com.android.efix.d.c(new Object[]{new Integer(i), actionVO}, this, f, false, 13461).f1422a && actionVO != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000758Z\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), actionVO.toString());
            int type = actionVO.getType();
            if (type != 1) {
                if (type != 2) {
                    if (type != 3) {
                        if (type != 4) {
                            if (type != 7) {
                                if (type != 8) {
                                    Logger.logI(com.pushsdk.a.d, "\u0005\u000759u", "0");
                                    return;
                                } else {
                                    this.c.aI();
                                    return;
                                }
                            }
                            this.c.aF();
                            return;
                        }
                        String bH = bH(actionVO);
                        int bI = bI(actionVO);
                        if (!TextUtils.isEmpty(bH) && com.xunmeng.pinduoduo.util.x.a(this.e)) {
                            if (bI == 1 && com.xunmeng.pinduoduo.sku_checkout.i.a.aB()) {
                                Context context = this.e;
                                if (bH == null) {
                                    bH = com.pushsdk.a.d;
                                }
                                SkuCheckoutWebDialogFragment.b(context, bH, com.pushsdk.a.d);
                            } else {
                                RouterService.getInstance().go(this.e, bH, null);
                            }
                            this.c.aj();
                        }
                        this.c.bc();
                        return;
                    }
                    Activity b2 = com.xunmeng.pinduoduo.sku.n.o.b(this.e);
                    if (com.xunmeng.pinduoduo.util.x.a(b2)) {
                        com.xunmeng.pinduoduo.router.e.x(b2, 0);
                    }
                    this.c.bc();
                    return;
                }
                this.c.bc();
                return;
            }
            String bH2 = bH(actionVO);
            if (!TextUtils.isEmpty(bH2) && com.xunmeng.pinduoduo.util.x.a(this.e)) {
                RouterService.getInstance().go(this.e, bH2, null);
                this.c.aj();
            }
        }
    }

    public void aa(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar, boolean z, boolean z2) {
        String str;
        boolean z3 = false;
        if (com.android.efix.d.c(new Object[]{aVar, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f, false, 13437).f1422a) {
            return;
        }
        this.c.bW();
        if (!com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.G(aVar)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u000757m", "0");
            ad();
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000757n", "0");
        SkuEntity y = this.d.y();
        if (z && y != null && !TextUtils.equals(y.getSku_id(), com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.aj(aVar))) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000757P", "0");
            return;
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.M() && z2) {
            str = com.xunmeng.pinduoduo.sku_checkout.checkout.b.bc.I(this.d.e, aVar);
        } else {
            str = null;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.e(this.d, this.d.e, aVar, ae());
        if (y == null) {
            this.c.bn();
        } else {
            this.c.ba(false);
        }
        if (!bz(aVar)) {
            bA(aVar, str);
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.ck() && !TextUtils.isEmpty(this.d.e.Z)) {
            com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.c cVar = this.d.e.s;
            if (cVar != null && cVar.g() != null && com.xunmeng.pinduoduo.aop_defensor.l.u(cVar.g()) > 0) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(cVar.g());
                while (true) {
                    if (V.hasNext()) {
                        PayChannel payChannel = ((com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b) V.next()).f13214a;
                        if (payChannel != null && TextUtils.equals(payChannel.getChannel(), this.d.e.Z)) {
                            break;
                        }
                    } else {
                        z3 = true;
                        break;
                    }
                }
                if (z3) {
                    HashMap hashMap = new HashMap();
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "channel", this.d.e.Z);
                    ITracker.error().e(30025).d(com.xunmeng.pinduoduo.sku.n.u.v).c(NewBaseApplication.getContext()).f("关闭支付浮层时刷新未返回当前选中支付方式").g(hashMap).b(true).l();
                    com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "关闭支付浮层时刷新未返回当前选中支付方式 channel:" + this.d.e.Z);
                }
            }
            this.d.e.Z = null;
        }
    }

    public void ab() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 13440).f1422a) {
            return;
        }
        this.j = true;
        com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.f(this.d, true);
        Z(this.d.e.m);
    }

    public void ac() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 13441).f1422a) {
            return;
        }
        this.j = false;
        com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.f(this.d, false);
        Z(this.d.e.m);
    }

    public void ad() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 13442).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar = this.d.e.m;
        if (aVar != null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000757W", "0");
            com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.e(this.d, this.d.e, aVar, ae());
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u000757X", "0");
    }

    public boolean ae() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f, false, 13443);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return E() && bG();
    }

    public void af() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 13444).f1422a || this.h.h()) {
            return;
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.ak() && !aT(this.d.y())) {
            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "[createOrder] sku规格和数量校验失败：选中的sku规格和数量和morgan接口不一致");
            an(-1, "[createOrder] current sku is not valid");
        } else if (!bB()) {
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.af() && !TextUtils.isEmpty(this.d.e.G)) {
                bC();
            } else {
                bD();
            }
        }
    }

    public void ag(int i, HttpError httpError, ErrorPayload errorPayload) {
        String httpError2;
        String str;
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, errorPayload}, this, f, false, 13447).f1422a) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("创单失败[onResponseErrorWithPayload],httpError:");
        if (httpError == null) {
            httpError2 = com.pushsdk.a.d;
        } else {
            httpError2 = httpError.toString();
        }
        sb.append(httpError2);
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", sb.toString());
        Map<String, String> C = com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.C(this.d.e);
        com.xunmeng.pinduoduo.aop_defensor.l.I(C, "code", String.valueOf(i));
        if (httpError != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(C, "http_error", httpError.toString());
        }
        com.xunmeng.pinduoduo.sku.n.u.w(httpError, "create order failed", JSONFormatUtils.toJson(C));
        if (httpError != null && httpError.getError_code() == 47004) {
            AddressEntity addressEntity = new AddressEntity();
            if (this.d.e.p != null) {
                addressEntity = this.d.e.p.D(this.d.e.p);
            }
            AddressEntity addressEntity2 = addressEntity;
            Bundle bundle = null;
            com.xunmeng.pinduoduo.clipboard.a a2 = com.xunmeng.pinduoduo.app_address.a.a();
            if (a2 != null) {
                str = a2.i();
            } else {
                str = com.pushsdk.a.d;
            }
            if (a2 != null) {
                i2 = a2.b;
            }
            if (!TextUtils.isEmpty(str)) {
                bundle = new Bundle();
                bundle.putString("paste_content", str);
                bundle.putInt("paste_content_length", i2);
            }
            Bundle bundle2 = bundle;
            if (this.e != null) {
                OnResultFragment a3 = com.xunmeng.pinduoduo.checkout_core.startforresult.a.a(this.e);
                if (a3 == null) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u000750y", "0");
                    return;
                }
                a3.a(1010, this.c);
                com.xunmeng.pinduoduo.router.e.B(a3, null, null, 1, addressEntity2, bundle2);
                this.h.v();
                this.h.l();
                return;
            }
        }
        if (com.xunmeng.pinduoduo.sku_checkout.checkout.c.at.b().c(i, httpError)) {
            bE(i, httpError, errorPayload);
            return;
        }
        this.h.v();
        l(httpError, this.e, errorPayload);
    }

    public void ah(Exception exc) {
        String str;
        if (com.android.efix.d.c(new Object[]{exc}, this, f, false, 13448).f1422a) {
            return;
        }
        this.h.v();
        StringBuilder sb = new StringBuilder();
        sb.append("创单失败,Exception:");
        String str2 = com.pushsdk.a.d;
        if (exc != null) {
            str = exc.toString();
        } else {
            str = com.pushsdk.a.d;
        }
        sb.append(str);
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[createOrder] ");
        if (exc != null) {
            str2 = exc.toString();
        }
        sb2.append(str2);
        an(-1, sb2.toString());
    }

    public void ai() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 13450).f1422a || this.h.g()) {
            return;
        }
        this.h.q();
        this.d.M(new com.xunmeng.pinduoduo.pay_core.error.h<com.xunmeng.pinduoduo.sku_checkout.checkout.data.order.a.b>() { // from class: com.xunmeng.pinduoduo.sku_checkout.d.u.20

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21608a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.sku_checkout.checkout.data.order.a.b bVar) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), bVar}, this, f21608a, false, 13277).f1422a) {
                    return;
                }
                if (bVar != null && bVar.b && bVar.f21489a != null) {
                    u.this.h.r();
                    u.this.al();
                    return;
                }
                u.this.h.l();
                if (bVar != null) {
                    u.this.aj(bVar.c, bVar.d);
                } else {
                    u.this.ak(null);
                }
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074XP", "0");
            }

            @Override // com.xunmeng.pinduoduo.pay_core.error.h
            public void e(int i, HttpError httpError, ErrorPayload errorPayload) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, errorPayload}, this, f21608a, false, 13271).f1422a) {
                    return;
                }
                u.this.h.l();
                u.this.ak(httpError);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f21608a, false, 13279).f1422a) {
                    return;
                }
                u.this.h.l();
                u.this.ak(null);
                super.onFailure(exc);
            }
        });
    }

    public void aj(int i, String str) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), str}, this, f, false, 13451).f1422a) {
            return;
        }
        HttpError httpError = new HttpError();
        httpError.setError_code(i);
        httpError.setError_msg(str);
        ak(httpError);
    }

    public void ak(HttpError httpError) {
        if (com.android.efix.d.c(new Object[]{httpError}, this, f, false, 13452).f1422a) {
            return;
        }
        if (httpError != null && !TextUtils.isEmpty(httpError.getError_msg())) {
            this.c.aD(httpError.getError_msg());
        } else {
            this.c.aD(ImString.getString((int) R.string.app_sku_checkout_network_failed));
        }
    }

    public void al() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 13453).f1422a) {
            return;
        }
        this.h.s();
        this.d.N(new com.xunmeng.pinduoduo.pay_core.error.h<com.xunmeng.pinduoduo.sku_checkout.checkout.data.order.a.c>() { // from class: com.xunmeng.pinduoduo.sku_checkout.d.u.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21606a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.sku_checkout.checkout.data.order.a.c cVar) {
                c.a aVar;
                if (com.android.efix.d.c(new Object[]{new Integer(i), cVar}, this, f21606a, false, 13228).f1422a) {
                    return;
                }
                if (cVar != null && cVar.b && (aVar = cVar.f21491a) != null) {
                    if (aVar.b == 1) {
                        ThreadPool.getInstance().getMainHandler(ThreadBiz.Checkout).postDelayed("SkuCheckOrderModel#oldForNewCreateOrder", new Runnable() { // from class: com.xunmeng.pinduoduo.sku_checkout.d.u.2.1

                            /* renamed from: a  reason: collision with root package name */
                            public static com.android.efix.a f21607a;

                            @Override // java.lang.Runnable
                            public void run() {
                                if (com.android.efix.d.c(new Object[0], this, f21607a, false, 13222).f1422a) {
                                    return;
                                }
                                u.this.al();
                            }
                        }, com.xunmeng.pinduoduo.sku_checkout.i.c.h());
                        return;
                    } else if (aVar.b == 2) {
                        u.this.h.t();
                        u.this.s(true);
                        return;
                    } else {
                        u.this.ak(null);
                        u.this.h.l();
                        return;
                    }
                }
                if (cVar != null) {
                    u.this.aj(cVar.c, cVar.d);
                } else {
                    u.this.ak(null);
                }
                u.this.h.l();
            }

            @Override // com.xunmeng.pinduoduo.pay_core.error.h
            public void e(int i, HttpError httpError, ErrorPayload errorPayload) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, errorPayload}, this, f21606a, false, 13226).f1422a) {
                    return;
                }
                u.this.ak(httpError);
                u.this.h.l();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f21606a, false, 13230).f1422a) {
                    return;
                }
                u.this.h.l();
                u.this.ak(null);
                super.onFailure(exc);
            }
        });
    }

    public void am(HttpError httpError, String str) {
        int i;
        if (com.android.efix.d.c(new Object[]{httpError, str}, this, f, false, 13455).f1422a) {
            return;
        }
        if (httpError != null) {
            i = httpError.getError_code();
        } else {
            i = -1;
        }
        an(i, str);
    }

    public void an(int i, String str) {
        String str2;
        if (com.android.efix.d.c(new Object[]{new Integer(i), str}, this, f, false, 13456).f1422a) {
            return;
        }
        this.h.l();
        boolean E = E();
        com.xunmeng.pinduoduo.sku.n.u.x(i, str, E, ao(this.c.aZ()));
        StringBuilder sb = new StringBuilder();
        sb.append("兜底处理：");
        if (E) {
            str2 = "跳转订单详情页";
        } else {
            str2 = "跳转下单页";
        }
        sb.append(str2);
        sb.append(",errorCode:");
        sb.append(i);
        sb.append(",error_msg:");
        sb.append(str);
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", sb.toString());
        if (E) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000758T", "0");
            bo();
            return;
        }
        bt();
    }

    public void ap(OrderResponse orderResponse) {
        if (com.android.efix.d.c(new Object[]{orderResponse}, this, f, false, 13458).f1422a) {
            return;
        }
        this.d.e.am(orderResponse);
        this.d.e.h = orderResponse.group_order_id;
        com.aimi.android.common.e.d.a().l().putString("jsCommonKey_batchOrdered", "1").apply();
        bF(orderResponse.order_sn);
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.e.a aVar = this.d.e.q;
        if (aVar != null) {
            aVar.b = true;
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.k() && this.c.aZ().C != null) {
            this.c.aZ().C.b = null;
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.av()) {
            bx(true);
        }
        this.c.aZ().aS();
        EventTrackSafetyUtils.with(this.e).pddId().append("order_sn", orderResponse.order_sn).append("goods_id", this.d.e.d).op(EventStat.Op.EVENT).subOp("create_order").track();
    }

    public void aq() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 13465).f1422a) {
            return;
        }
        OnResultFragment a2 = com.xunmeng.pinduoduo.checkout_core.startforresult.a.a(this.e);
        if (a2 == null) {
            this.h.l();
            Logger.logE(com.pushsdk.a.d, "\u0005\u000759A", "0");
            return;
        }
        com.xunmeng.pinduoduo.pay_core.common.c cVar = new com.xunmeng.pinduoduo.pay_core.common.c();
        cVar.f18895a = this.c.q();
        cVar.b = "30";
        N().signWXCredit(a2, cVar, new IPaymentService.c() { // from class: com.xunmeng.pinduoduo.sku_checkout.d.u.5

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21611a;

            @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.c
            public void b() {
                if (com.android.efix.d.c(new Object[0], this, f21611a, false, 13239).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.pay_core.interfaces.a.c(this);
            }

            @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.c
            public void c() {
                if (com.android.efix.d.c(new Object[0], this, f21611a, false, 13232).f1422a) {
                    return;
                }
                if (!com.xunmeng.pinduoduo.util.x.a(u.this.e)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074XF", "0");
                    return;
                }
                u.this.c.aZ().aO(1018);
                u uVar = u.this;
                uVar.R(com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.j(uVar.c.aZ(), u.this.d));
            }

            @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.c
            public void d(String str) {
                if (com.android.efix.d.c(new Object[]{str}, this, f21611a, false, 13235).f1422a) {
                    return;
                }
                if (!com.xunmeng.pinduoduo.util.x.a(u.this.e)) {
                    Logger.logI("SkuCheckOrderModel", "[go2creditSign.onSignSuccess] onSignFailed. reason:" + str, "0");
                    return;
                }
                u.this.c.aZ().aO(1018);
                u uVar = u.this;
                uVar.R(com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.j(uVar.c.aZ(), u.this.d));
                Activity b2 = com.xunmeng.pinduoduo.sku.n.o.b(u.this.e);
                if (b2 != null) {
                    com.aimi.android.common.util.a.b(b2, str);
                }
            }
        });
    }

    public boolean ar() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f, false, 13471);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return this.h.e();
    }

    @Override // com.xunmeng.pinduoduo.pay_core.error.g
    public boolean b(Context context, int i, ErrorPayload errorPayload) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{context, new Integer(i), errorPayload}, this, f, false, 13464);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        List<String> list = this.aC;
        if (list == null || !list.contains(String.valueOf(i))) {
            return false;
        }
        an(-1, "[onIntercept] code:" + i);
        return true;
    }

    public void l(HttpError httpError, Context context, ErrorPayload errorPayload) {
        int i;
        if (com.android.efix.d.c(new Object[]{httpError, context, errorPayload}, this, f, false, 13281).f1422a) {
            return;
        }
        this.h.l();
        if (com.xunmeng.pinduoduo.util.x.a(context) && !aO(httpError, context, errorPayload)) {
            com.xunmeng.pinduoduo.pay_core.error.a aVar = this.g;
            if (httpError != null) {
                i = httpError.getError_code();
            } else {
                i = -1;
            }
            if (!aVar.e(context, i, errorPayload)) {
                am(httpError, "handleErrorResult");
            }
        }
    }

    public void m(HttpError httpError, Context context, ErrorPayload errorPayload) {
        if (!com.android.efix.d.c(new Object[]{httpError, context, errorPayload}, this, f, false, 13295).f1422a && httpError != null && com.xunmeng.pinduoduo.util.x.a(context)) {
            this.g.e(context, httpError.getError_code(), errorPayload);
        }
    }

    public void n(CommonCallback<com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a> commonCallback) {
        if (com.android.efix.d.c(new Object[]{commonCallback}, this, f, false, 13297).f1422a) {
            return;
        }
        this.d.U(this.c.aZ().O, commonCallback, true);
    }

    public void o(CommonCallback<com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a> commonCallback) {
        if (com.android.efix.d.c(new Object[]{commonCallback}, this, f, false, 13299).f1422a) {
            return;
        }
        this.d.U(this.c.aZ().O, commonCallback, false);
    }

    public boolean p() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f, false, 13307);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        EventTrackSafetyUtils.with(this.e).pageElSn(4259117).append("type", 1).click().track();
        if (u(true)) {
            if (com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ax(this.d.e)) {
                v();
                return false;
            }
            return q();
        }
        return false;
    }

    public boolean q() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f, false, 13309);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (this.h.e()) {
            return false;
        }
        this.h.k();
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.y() && this.aG) {
            com.xunmeng.pinduoduo.sku.n.u.I(this.aH);
            this.aI = true;
            this.aJ = System.currentTimeMillis();
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.E()) {
                this.k.sendEmptyMessageDelayed("SkuCheckOrderModel#createOrderProcess", 4, com.xunmeng.pinduoduo.sku_checkout.i.c.i());
                this.h.m();
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "创单时，morgan正在刷新，等待刷新完毕，最多等待" + com.xunmeng.pinduoduo.sku_checkout.i.c.i() + "ms");
                return false;
            }
        }
        return r();
    }

    public boolean r() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f, false, 13311);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.c.aZ()).h(w.f21617a).h(ah.f21538a).h(as.f21549a).h(bd.f21558a).h(bm.f21567a).h(bn.f21568a).h(bo.f21569a).j(false)) && this.c.aV()) {
            if (this.c.aU(this.c.aZ().m)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074XQ", "0");
            } else {
                EventTrackSafetyUtils.with(this.e).pageElSn(4259117).click().append("type", 5).track();
                ai();
            }
        } else {
            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "前端校验通过，下单过程开始");
            s(true);
        }
        return true;
    }

    public void s(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 13314).f1422a) {
            return;
        }
        if (!aT(this.d.y())) {
            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "[autoTakenCouponAndCreateOrder] sku规格和数量校验失败：选中的sku规格和数量和morgan接口不一致");
            an(-1, "[checkAndPay] current sku is not valid");
        } else if (com.xunmeng.pinduoduo.sku_checkout.i.a.ao() && !aP()) {
            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "[autoTakenCouponAndCreateOrder] group_id校验失败，group_id与morgan的group_id不一致");
            an(-1, "[checkAndPay] group_id sku is not valid");
        } else if (com.xunmeng.pinduoduo.sku_checkout.i.a.ap() && !aQ()) {
            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "[autoTakenCouponAndCreateOrder] morgan failed类型校验失败，morganFailedFrontAction=" + this.c.aZ().Q);
            an(-1, "[checkAndPay] group_id sku is not valid");
        } else if (E()) {
            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "当前已创单，直接进入预支付过程");
            OrderResponse orderResponse = this.d.e.o;
            if (orderResponse != null) {
                G(orderResponse);
            }
        } else {
            if (!aS(z) && !aR()) {
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "创单前无需领取优惠券,直接开始创单");
                af();
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074XW", "0");
        }
    }

    public void t() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 13324).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "展示toast，阻塞创单流程");
        C();
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.HX, "SkuCheckOrderModel#takeCouponBlock", new Runnable() { // from class: com.xunmeng.pinduoduo.sku_checkout.d.u.8

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21614a;

            @Override // java.lang.Runnable
            public void run() {
                if (com.android.efix.d.c(new Object[0], this, f21614a, false, 13234).f1422a) {
                    return;
                }
                if (com.xunmeng.pinduoduo.sku_checkout.i.a.aF() && !com.xunmeng.pinduoduo.util.x.a(u.this.e)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074XB", "0");
                    return;
                }
                u.this.A(null);
                u.this.af();
            }
        }, 1300L);
    }

    public boolean u(boolean z) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 13330);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (!aW(z)) {
            com.xunmeng.pinduoduo.sku.n.r.c("SkuCheckOrderModel", "点击立即支付前端拦截：支付方式错误");
            aX("selected payment method err");
            return false;
        } else if (!aY(z)) {
            com.xunmeng.pinduoduo.sku.n.r.c("SkuCheckOrderModel", "点击立即支付前端拦截：地址错误");
            aX("address err");
            return false;
        } else if (!aV(z)) {
            com.xunmeng.pinduoduo.sku.n.r.c("SkuCheckOrderModel", "点击立即支付前端拦截：虚拟商品账号错误");
            aX("virtual account err");
            return false;
        } else if (aU(z)) {
            return true;
        } else {
            com.xunmeng.pinduoduo.sku.n.r.c("SkuCheckOrderModel", "点击立即支付前端拦截：实名信息错误");
            aX("auth err");
            return false;
        }
    }

    public void v() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 13343).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "人脸识别校验");
        bb((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.d.e).h(bq.f21571a).h(x.f21618a).h(y.f21619a).j(null), (JsonElement) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.d.e).h(z.f21620a).h(aa.f21531a).h(ab.f21532a).j(null));
    }

    public void w(String str, String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3}, this, f, false, 13347).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "请求查询活体认证结果接口");
        z(str, str2, str3, new CMTCallback<com.xunmeng.pinduoduo.sku_checkout.checkout.data.b.a>() { // from class: com.xunmeng.pinduoduo.sku_checkout.d.u.11

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21598a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.sku_checkout.checkout.data.b.a aVar) {
                a.C0871a c0871a;
                if (com.android.efix.d.c(new Object[]{new Integer(i), aVar}, this, f21598a, false, 13261).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "查询活体认证结果接口请求成功！");
                if (aVar != null) {
                    c0871a = aVar.b;
                } else {
                    c0871a = null;
                }
                if (c0871a != null && c0871a.f21477a) {
                    com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "活体认证成功，进入下单流程！");
                    u.this.q();
                    return;
                }
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "活体认证失败！");
                u.this.c.aD(ImString.getString((int) R.string.app_sku_checkout_face_cert_query_fail));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str4) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, str4}, this, f21598a, false, 13266).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "查询活体认证结果接口请求失败！originResp:" + str4);
                super.onErrorWithOriginResponse(i, httpError, str4);
                u.this.c.aD(ImString.getString((int) R.string.app_sku_checkout_face_cert_query_fail));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                String str4;
                if (com.android.efix.d.c(new Object[]{exc}, this, f21598a, false, 13306).f1422a) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("查询活体认证结果接口请求失败！ Exception:");
                if (exc != null) {
                    str4 = exc.toString();
                } else {
                    str4 = com.pushsdk.a.d;
                }
                sb.append(str4);
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", sb.toString());
                super.onFailure(exc);
                u.this.c.aD(ImString.getString((int) R.string.app_sku_checkout_face_cert_query_fail));
            }
        });
    }

    public void x(final b.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, f, false, 13349).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "调用活体认证sdk");
        HashMap hashMap = new HashMap(4);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "ticket", aVar.b);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "process_id", aVar.d);
        com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.b q = new b.a().k("cpdd_risk_common_toxic_order").o(hashMap).l(true).p(true).n(new com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a() { // from class: com.xunmeng.pinduoduo.sku_checkout.d.u.13
            public static com.android.efix.a c;

            @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a
            public void a(int i, String str) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), str}, this, c, false, 13256).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "调用活体认证sdk成功!");
                u.this.w(aVar.f21479a, str, aVar.d);
            }

            @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a
            public void b(int i, String str, boolean z) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), str, new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 13257).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "调用活体认证sdk失败! errorCode: " + i + " errorMsg: " + str);
            }
        }).q();
        Activity b2 = com.xunmeng.pinduoduo.sku.n.o.b(this.e);
        if (b2 != null) {
            com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.c.a().b(b2, q);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String az(JsonElement jsonElement) {
        if (jsonElement instanceof JsonObject) {
            try {
                return ((JsonObject) jsonElement).getAsJsonPrimitive("promotion_id").getAsString();
            } catch (Exception e) {
                Logger.e("SkuCheckOrderModel", e);
                return null;
            }
        }
        return null;
    }

    private boolean bB() {
        SkuEntity bJ;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f, false, 13445);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "orderDirectConso");
        if (!com.xunmeng.pinduoduo.sku_checkout.i.a.bH() || !com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.D(this.c.aZ()) || (bJ = this.c.bJ()) == null) {
            return false;
        }
        String sku_id = bJ.getSku_id();
        String goods_id = bJ.getGoods_id();
        String ak = this.c.h.ak();
        CreateOrderRequest createOrderRequest = new CreateOrderRequest();
        createOrderRequest.setGroupOrderId(this.c.aZ().h);
        int B = com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.B(this.d, createOrderRequest, this.c.aZ(), 0);
        String groupOrderId = createOrderRequest.getGroupOrderId();
        JSONArray jSONArray = new JSONArray();
        long currentTimeMillis = System.currentTimeMillis();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("group_order_id", groupOrderId);
            jSONObject.put("goods_id", goods_id);
            jSONObject.put("sku_id", sku_id);
            jSONObject.put("group_id", ak);
            jSONObject.put("goods_number", this.c.al());
            jSONObject.put("source_type", B);
            jSONArray.put(jSONObject);
        } catch (Exception e) {
            Logger.logE("SkuCheckOrderModel", com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
        }
        String str = "transac_batch_checkout.html?goods_list=" + Uri.encode(jSONArray.toString());
        HashMap hashMap = new HashMap();
        Map<String, String> aM2 = this.c.aZ().aM();
        if (aM2 != null) {
            for (Map.Entry<String, String> entry : aM2.entrySet()) {
                if (entry != null && !TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                    if (entry.getKey().startsWith("_oc_")) {
                        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, entry.getKey(), Uri.encode(entry.getValue()));
                    } else {
                        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "_oc_" + entry.getKey(), Uri.encode(entry.getValue()));
                    }
                }
            }
        }
        String ar = this.c.aZ().ar("from_single_token");
        if (!TextUtils.isEmpty(ar)) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "_oc_from_single_token", ar);
        }
        String ar2 = this.c.aZ().ar("from_single_msg");
        if (!TextUtils.isEmpty(ar2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "_oc_from_single_msg", ar2);
        }
        String E = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.E(this.d.e.m);
        if (!TextUtils.isEmpty(E)) {
            str = str + "&sel_address_id=" + E;
        }
        String str2 = str + "&source_channel=" + this.c.aZ().K;
        if (hashMap.size() > 0) {
            str2 = str2 + "&" + com.xunmeng.pinduoduo.sku.n.k.h(hashMap);
        }
        String str3 = str2 + "&sku_timestamp=" + currentTimeMillis;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("timestamp", currentTimeMillis);
            jSONObject2.put("price", ((Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.c).h(bc.f21557a).h(be.f21559a).h(bf.f21560a).j(0L)).longValue());
            jSONObject2.put("payment", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.c.aZ()).h(bg.f21561a).h(bh.f21562a).h(bi.f21563a).j(null));
        } catch (Exception e2) {
            Logger.logI("SkuCheckOrderModel", com.xunmeng.pinduoduo.aop_defensor.l.s(e2), "0");
        }
        JsonObject k = com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.k(this.c.aZ());
        if (k != null && !TextUtils.isEmpty(k.toString())) {
            str3 = str3 + "&trans_params=" + Uri.encode(k.toString());
        }
        com.xunmeng.pinduoduo.base_pinbridge.b.a("goods_sku").putString("sku_direct_order_info", jSONObject2.toString()).apply();
        com.xunmeng.pinduoduo.sku.n.q.c(this.e, str3, "web", null, null);
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "直邮跳转H5合买页面:" + str3 + " hybrid:" + jSONObject2.toString());
        this.h.l();
        this.c.bF();
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "直邮跳转H5关闭面板");
        return true;
    }

    private boolean bJ() {
        boolean z;
        int i;
        boolean z2;
        String str;
        boolean z3;
        boolean z4;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, f, false, 13466);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (this.d.e.au("fast_return", 0) != 1) {
            return false;
        }
        boolean bC = this.c.bC();
        String str2 = com.pushsdk.a.d;
        if (!bC) {
            List arrayList = new ArrayList();
            List<PageStack> b2 = com.xunmeng.pinduoduo.api_router.a.a.b();
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(b2) > 1) {
                if (NewAppConfig.debuggable()) {
                    for (int u = com.xunmeng.pinduoduo.aop_defensor.l.u(b2) - 1; u >= 0; u--) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00075aa\u0005\u0007%s\u0005\u0007%s", "0", ((PageStack) com.xunmeng.pinduoduo.aop_defensor.l.y(b2, u)).page_url, Integer.valueOf(((PageStack) com.xunmeng.pinduoduo.aop_defensor.l.y(b2, u)).getPageHash()));
                    }
                }
                if (com.xunmeng.pinduoduo.sku_checkout.i.a.ax()) {
                    str = "(\\/|^)(((vns_)?goods)|((vns_)?group)|(order_checkout)|(home-lego-pages-m2))\\d*(\\.html)(.*midway_recommend_page.*)";
                } else {
                    str = "(\\/|^)(((vns_)?goods)|((vns_)?group)|(order_checkout))\\d*\\.html";
                }
                Pattern compile = Pattern.compile(com.xunmeng.pinduoduo.apollo.a.l().y("OrderCheckout.fast_return_url", str));
                String str3 = "goods_id=" + this.d.e.d;
                String[] strArr = {"pdd_goods_detail", "pdd_order_confirm", "pdd_goods_detail_photo_video_browser", "pdd_comment_browse", "pdd_comment_picture_list"};
                int bN = bN(b2);
                if (bN >= 0 && bN < com.xunmeng.pinduoduo.aop_defensor.l.u(b2)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3) {
                    bN = com.xunmeng.pinduoduo.aop_defensor.l.u(b2) - 1;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075ad\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(bN), Boolean.valueOf(z3));
                i = 0;
                while (true) {
                    if (bN >= 0) {
                        PageStack pageStack = (PageStack) com.xunmeng.pinduoduo.aop_defensor.l.y(b2, bN);
                        if (pageStack != null) {
                            if (!TextUtils.isEmpty(pageStack.page_url)) {
                                z4 = compile.matcher(pageStack.page_url).find();
                                if (com.xunmeng.pinduoduo.aop_defensor.l.R("pdd_goods_detail", pageStack.page_type) && pageStack.page_url.contains(str3)) {
                                    i = pageStack.page_hash;
                                }
                            } else {
                                z4 = false;
                            }
                            if (!z4 && !TextUtils.isEmpty(pageStack.page_type) && Arrays.asList(strArr).contains(pageStack.page_type)) {
                                z4 = true;
                            }
                            if (!z4 && com.xunmeng.pinduoduo.aop_defensor.l.u(b2) - 1 != bN) {
                                z = true;
                                break;
                            }
                            arrayList.add(Integer.valueOf(pageStack.page_hash));
                        }
                        bN--;
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                z = false;
                i = 0;
            }
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.aL() && com.xunmeng.pinduoduo.aop_defensor.l.u(b2) == 1) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2 && !z) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) <= 1 || i == 0) {
                    return false;
                }
                int indexOf = arrayList.indexOf(Integer.valueOf(i));
                if (indexOf > 0 && indexOf < com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList)) {
                    arrayList = arrayList.subList(0, indexOf);
                }
            }
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
            while (V.hasNext()) {
                int b3 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                if (NewAppConfig.debuggable()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075aH\u0005\u0007%s", "0", Integer.valueOf(b3));
                }
                Message0 message0 = new Message0(BotMessageConstants.PAGE_REMOVE_MESSAGE);
                message0.put("page_hash", Integer.valueOf(b3));
                MessageCenter.getInstance().send(message0);
            }
        }
        String bL = bL();
        if (!TextUtils.isEmpty(bL)) {
            str2 = com.xunmeng.pinduoduo.sku_checkout.checkout.a.a.j(bL, this.d.e.h, (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.d.e).h(bj.f21564a).h(bk.f21565a).j(null), br(), bM());
            Logger.logI("SkuCheckOrderModel", "jumpToLiteGroupPage fastReturn " + str2, "0");
        }
        Activity b4 = com.xunmeng.pinduoduo.sku.n.o.b(this.e);
        if (b4 != null) {
            com.xunmeng.pinduoduo.popup.highlayer.a.b c3 = com.xunmeng.pinduoduo.popup.j.w().b(str2).c("grp_lite_group_native");
            bK(c3, str2);
            c3.z(b4.getApplication());
        }
        return true;
    }

    private void by(String str, com.xunmeng.pinduoduo.sku_checkout.entity.b bVar, String str2, final a aVar) {
        String str3;
        JsonElement jsonElement;
        if (com.android.efix.d.c(new Object[]{str, bVar, str2, aVar}, this, f, false, 13434).f1422a || this.h.f()) {
            return;
        }
        this.h.o();
        Logger.logI(com.pushsdk.a.d, "\u0005\u000756J", "0");
        Postcard postcard = (Postcard) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.d.h).h(ay.f21554a).j(null);
        if (postcard != null) {
            str3 = postcard.getOcValue("_oc_source");
        } else {
            str3 = null;
        }
        String str4 = this.c.aZ().d;
        JsonElement X = X();
        if (bVar.r() && !TextUtils.isEmpty(str)) {
            jsonElement = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.ad(this.c.aZ().m);
        } else {
            jsonElement = null;
        }
        br.d(jsonElement, str, bVar.m(), bVar.n(), str3, str2, br.a(), str4, X, new com.xunmeng.pinduoduo.sku_checkout.entity.s(this, aVar) { // from class: com.xunmeng.pinduoduo.sku_checkout.d.az
            private final u b;
            private final u.a c;

            @Override // com.xunmeng.pinduoduo.sku_checkout.entity.s
            public void a(boolean z, String str5, String str6, JsonElement jsonElement2, String str7, int i, String str8) {
                this.b.au(this.c, z, str5, str6, jsonElement2, str7, i, str8);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = aVar;
            }
        }, this.d.e.aI(), this.d.e.K);
    }

    public PayParam H(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar, OrderResponse orderResponse, Map<String, String> map, String str) {
        int i;
        int i2;
        com.xunmeng.pinduoduo.checkout_core.data.c cVar;
        com.xunmeng.pinduoduo.checkout_core.data.pay.e eVar;
        com.xunmeng.pinduoduo.checkout_core.data.pay.e eVar2;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{bVar, orderResponse, map, str}, this, f, false, 13380);
        if (c2.f1422a) {
            return (PayParam) c2.b;
        }
        PayMethod payMethod = bVar.b;
        PayParam payParam = new PayParam();
        String u = com.xunmeng.pinduoduo.sku_checkout.checkout.b.g.u(this.d.e);
        com.xunmeng.pinduoduo.arch.foundation.b.f h = com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(ac.f21533a);
        com.xunmeng.pinduoduo.arch.foundation.a.c<PayChannel, com.xunmeng.pinduoduo.checkout_core.data.pay.e> cVar2 = aM;
        com.xunmeng.pinduoduo.checkout_core.data.pay.e eVar3 = (com.xunmeng.pinduoduo.checkout_core.data.pay.e) h.h(cVar2).j(null);
        if (eVar3 != null) {
            i = eVar3.d;
        } else {
            i = 0;
        }
        payParam.setToastStressOnFreePayType(i);
        if (payMethod.type == 12 && (eVar2 = bVar.i) != null && eVar2.b == 2) {
            C();
            payParam.setScoreSignStatus(false);
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.h() && this.c.aZ().t != null) {
                payParam.addExtra("sign_scene", "33");
            } else {
                payParam.addExtra("sign_scene", "19");
            }
        }
        if (payMethod.type == 17 && (eVar = bVar.i) != null && eVar.c == 2) {
            payParam.setAlipayCreditSignStatus(false);
        }
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.B() && payMethod.type == 10 && bVar.o) {
            payParam.addExtra("pay_open_rec_bank_code", bVar.p);
            Logger.logI("SkuCheckOrderModel", "pay_open_rec_bank_code:" + bVar.p, "0");
        }
        String bM = bM();
        if (!TextUtils.isEmpty(bM)) {
            payParam.addExtra("wallet_dis_language", bM);
        }
        payParam.setPaymentType(payMethod.type);
        if ((this.e instanceof com.aimi.android.common.interfaces.c) && ((com.aimi.android.common.interfaces.c) this.e).getPassThroughContext() != null) {
            payParam.addExtra("pass_data", JSONFormatUtils.getGson().toJson(((com.aimi.android.common.interfaces.c) this.e).getPassThroughContext()));
        }
        payParam.setPaycheck(true);
        payParam.addExtra("goods_id", this.d.e.d);
        payParam.addExtra("group_order_id", this.d.e.h);
        payParam.addExtra("payTicket", u);
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.h()) {
            bd(payParam);
        }
        Map<String, String> extra = payParam.getExtra();
        if (map != null && !map.isEmpty()) {
            if (extra == null) {
                payParam.setExtra(map);
            } else {
                extra.putAll(map);
            }
        }
        PayChannel payChannel = bVar.f13214a;
        bg(payParam, payMethod);
        bf(payParam, payMethod);
        be(payParam, payMethod);
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.k.a aVar = this.c.aZ().D;
        com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b ax = this.c.aZ().ax();
        if (com.xunmeng.pinduoduo.sku_checkout.i.a.bk()) {
            if (aVar != null && ax != null && (cVar = aVar.c) != null && cVar.h && ax.f13214a != null) {
                String channel = ax.f13214a.getChannel();
                List<String> j = cVar.j();
                if (j == null || com.xunmeng.pinduoduo.aop_defensor.l.u(j) == 0 || (!TextUtils.isEmpty(channel) && j.contains(channel))) {
                    i2 = aVar.b;
                    if (ax != null && ax.j != null) {
                        i2 = ax.z();
                    }
                    com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "当前协议选中态：" + i2);
                    if (!E() && i2 != -1) {
                        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "带参数：" + i2);
                        payParam.addExtra("silence_sign_alipay_credit", i2 + com.pushsdk.a.d);
                    }
                }
            }
            i2 = -1;
            if (ax != null) {
                i2 = ax.z();
            }
            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "当前协议选中态：" + i2);
            if (!E()) {
                com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "带参数：" + i2);
                payParam.addExtra("silence_sign_alipay_credit", i2 + com.pushsdk.a.d);
            }
        }
        if (TextUtils.isEmpty(str)) {
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.G()) {
                payParam.setPayScoreNormalWeixinSelectExpFlag(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(payChannel).h(cVar2).h(ad.f21534a).j(0)));
            }
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.H()) {
                payParam.setDistributePapToNormalPayExpFlag(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(payChannel).h(cVar2).h(ae.f21535a).j(0)));
            }
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.S()) {
                payParam.setPayCancelDecisionFlag(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(payChannel).h(cVar2).h(af.f21536a).j(0)));
            }
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.W()) {
                payParam.setDdPayOpenCancelDecisionFlag(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(payChannel).h(cVar2).h(ag.f21537a).j(0)));
            }
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.X()) {
                payParam.setDdPayCancelDecisionFlag(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(payChannel).h(cVar2).h(ai.f21539a).j(0)));
            }
            if (com.xunmeng.pinduoduo.sku_checkout.i.a.Y()) {
                payParam.setPayDecisionStrategyScene((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(payChannel).h(cVar2).g(aj.f21540a).h(ak.f21541a).j(null));
            }
        } else if (com.xunmeng.pinduoduo.sku_checkout.i.a.Y()) {
            payParam.setPayDecisionStrategyScene(str);
        }
        if (orderResponse != null) {
            long b2 = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.b(this.d.e.m);
            payParam.setOrderSn(orderResponse.order_sn);
            payParam.addExtra("order_amount", String.valueOf(b2));
            payParam.setPrepayURL(orderResponse.prepay_url);
            try {
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("goods_id", this.d.e.d);
                jSONObject.put("goods_number", this.d.e.i);
                jSONArray.put(jSONObject);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("goods_list", jSONArray);
                jSONObject2.put("amount", String.valueOf(b2));
                payParam.addExtra("track_info", jSONObject2.toString());
            } catch (Exception e) {
                Logger.logW("SkuCheckOrderModel", Log.getStackTraceString(e), "0");
            }
        }
        return payParam;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void at(b bVar, boolean z, JsonElement jsonElement, JsonElement jsonElement2, String str, int i, String str2) {
        String str3;
        Logger.logI("SkuCheckOrderModel", "[takeCouponCallback]:" + z, "0");
        boolean a2 = com.xunmeng.pinduoduo.util.x.a(this.e);
        String str4 = com.pushsdk.a.d;
        if (!a2) {
            this.h.l();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075aK", "0");
            return;
        }
        this.h.p();
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append("自动领取优惠券成功 mallIdentity：");
            if (jsonElement != null) {
                str3 = jsonElement.toString();
            } else {
                str3 = com.pushsdk.a.d;
            }
            sb.append(str3);
            sb.append("platformIdentity：");
            if (jsonElement2 != null) {
                str4 = jsonElement2.toString();
            }
            sb.append(str4);
            sb.append(",开始创单");
            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", sb.toString());
            bVar.e(jsonElement, jsonElement2, str, i, str2);
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "自动领取优惠券失败");
        bVar.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void au(a aVar, boolean z, String str, String str2, JsonElement jsonElement, String str3, int i, String str4) {
        String str5;
        Logger.logI("SkuCheckOrderModel", "[takeCouponCallback]:" + z, "0");
        boolean a2 = com.xunmeng.pinduoduo.util.x.a(this.e);
        String str6 = com.pushsdk.a.d;
        if (!a2) {
            this.h.l();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075aK", "0");
            return;
        }
        this.h.p();
        if (z) {
            StringBuilder sb = new StringBuilder();
            sb.append("自动领取优惠券成功 mallIdentity：");
            if (str != null) {
                str5 = str;
            } else {
                str5 = com.pushsdk.a.d;
            }
            sb.append(str5);
            sb.append("platformIdentity：");
            if (str2 != null) {
                str6 = str2;
            }
            sb.append(str6);
            sb.append("takeToast:");
            sb.append(str3);
            sb.append("takeType:");
            sb.append(str3);
            sb.append("redirectUrl:");
            sb.append(str4);
            sb.append(",开始创单");
            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", sb.toString());
            aVar.e(str, str2, jsonElement, str3, i, str4);
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "自动领取优惠券失败");
        aVar.f();
    }

    public u(com.xunmeng.pinduoduo.sku_checkout.d.d dVar, com.xunmeng.pinduoduo.sku_checkout.g.a aVar, Context context) {
        super(dVar, aVar, context);
        this.aD = 2;
        this.aE = 3;
        this.aF = 4;
        this.aG = false;
        this.aH = 0;
        this.aI = false;
        this.aJ = 0L;
        this.k = ThreadPool.getInstance().newMainHandler(ThreadBiz.Checkout, new PddHandler.b() { // from class: com.xunmeng.pinduoduo.sku_checkout.d.u.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21596a;

            private void c() {
                if (com.android.efix.d.c(new Object[0], this, f21596a, false, 13224).f1422a) {
                    return;
                }
                u.this.C();
                u.this.A("即将生成新机\n订单");
            }

            private void d() {
                if (com.android.efix.d.c(new Object[0], this, f21596a, false, 13225).f1422a) {
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Xh", "0");
                if (u.this.h.i()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074XA", "0");
                    u.this.c.B(true);
                }
            }

            @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
            public void handleMessage(Message message) {
                if (com.android.efix.d.c(new Object[]{message}, this, f21596a, false, 13220).f1422a) {
                    return;
                }
                int i = message.what;
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            com.xunmeng.pinduoduo.sku.n.r.b("SkuCheckOrderModel", "等待刷新超时，自动触发创单");
                            u.this.h.n();
                            if (com.xunmeng.pinduoduo.sku_checkout.i.a.E()) {
                                u.this.r();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    c();
                    return;
                }
                d();
            }
        });
        this.aN = new IPaymentService.a() { // from class: com.xunmeng.pinduoduo.sku_checkout.d.u.4
            public static com.android.efix.a e;

            @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.a
            public void b(PayResult payResult) {
                if (com.android.efix.d.c(new Object[]{payResult}, this, e, false, 13259).f1422a) {
                    return;
                }
                u.this.O(payResult, new d() { // from class: com.xunmeng.pinduoduo.sku_checkout.d.u.4.1

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f21610a;

                    @Override // com.xunmeng.pinduoduo.sku_checkout.d.u.d
                    public void c(PayResult payResult2) {
                        if (com.android.efix.d.c(new Object[]{payResult2}, this, f21610a, false, 13238).f1422a) {
                            return;
                        }
                        u.this.h.l();
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Xd", "0");
                        u.this.c.bc();
                    }

                    @Override // com.xunmeng.pinduoduo.sku_checkout.d.u.d
                    public void d() {
                        if (com.android.efix.d.c(new Object[0], this, f21610a, false, 13243).f1422a) {
                            return;
                        }
                        u.this.h.l();
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074XD", "0");
                        u.this.c.bc();
                    }

                    @Override // com.xunmeng.pinduoduo.sku_checkout.d.u.d
                    public void e(PayResult payResult2) {
                        if (com.android.efix.d.c(new Object[]{payResult2}, this, f21610a, false, 13244).f1422a) {
                            return;
                        }
                        u.this.h.l();
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074XH", "0");
                        com.xunmeng.pinduoduo.sku.n.u.w(payResult2.httpError, "onPrepayFailed", JSONFormatUtils.toJson(payResult2.errorPayload));
                        u.this.l(payResult2.httpError, u.this.e, payResult2.errorPayload);
                    }

                    @Override // com.xunmeng.pinduoduo.sku_checkout.d.u.d
                    public void f(PayResult payResult2) {
                        if (com.android.efix.d.c(new Object[]{payResult2}, this, f21610a, false, 13248).f1422a) {
                            return;
                        }
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074XI\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(payResult2.getPayResult()), Integer.valueOf(payResult2.errorAction));
                        if (payResult2.period == 52 && payResult2.getPayResult() != 1) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Y6\u0005\u0007%s", "0", String.valueOf(payResult2.code));
                            u.this.am(payResult2.httpError, "onSignedPayResult");
                            return;
                        }
                        Logger.logI("SkuCheckOrderModel", "[onSignedPayResult] period: " + payResult2.period, "0");
                        HashMap hashMap = new HashMap();
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "period", String.valueOf(payResult2.period));
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "payment_type", String.valueOf(payResult2.getPaymentType()));
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "order_paid", String.valueOf(payResult2.orderPaid));
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pay_biz", String.valueOf(PayBiz.SKU_CHECKOUT));
                        PayBizMarmot.a(PayBizMarmot.MarmotError.PERIOD_SIGNED_ERROR, hashMap);
                        u.this.L(payResult2, payResult2.orderPaid);
                    }

                    @Override // com.xunmeng.pinduoduo.sku_checkout.d.u.d
                    public void g(PayResult payResult2) {
                        if (com.android.efix.d.c(new Object[]{payResult2}, this, f21610a, false, 13252).f1422a) {
                            return;
                        }
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Yc\u0005\u0007%s", "0", Integer.valueOf(payResult2.getPaymentType()));
                        HashMap hashMap = new HashMap();
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "payment_type", String.valueOf(payResult2.getPaymentType()));
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "order_paid", String.valueOf(payResult2.orderPaid));
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pay_biz", String.valueOf(PayBiz.SKU_CHECKOUT));
                        PayBizMarmot.a(PayBizMarmot.MarmotError.PERIOD_PAYING_ERROR, hashMap);
                        u.this.L(payResult2, payResult2.orderPaid);
                    }

                    @Override // com.xunmeng.pinduoduo.sku_checkout.d.u.d
                    public void h(PayResult payResult2) {
                        if (com.android.efix.d.c(new Object[]{payResult2}, this, f21610a, false, 13275).f1422a) {
                            return;
                        }
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074YA\u0005\u0007%s", "0", Boolean.valueOf(payResult2.orderPaid));
                        u.this.L(payResult2, payResult2.orderPaid);
                    }

                    @Override // com.xunmeng.pinduoduo.sku_checkout.d.u.d
                    public void i(PayResult payResult2) {
                        if (com.android.efix.d.c(new Object[]{payResult2}, this, f21610a, false, 13285).f1422a) {
                            return;
                        }
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074YJ\u0005\u0007%s", "0", Integer.valueOf(payResult2.getPaymentType()));
                        u.this.L(payResult2, false);
                    }

                    @Override // com.xunmeng.pinduoduo.sku_checkout.d.u.d
                    public void j(PayResult payResult2) {
                        if (com.android.efix.d.c(new Object[]{payResult2}, this, f21610a, false, 13286).f1422a) {
                            return;
                        }
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Z6\u0005\u0007%s", "0", Integer.valueOf(payResult2.period));
                        HashMap hashMap = new HashMap();
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "period", String.valueOf(payResult2.period));
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pay_biz", String.valueOf(PayBiz.SKU_CHECKOUT));
                        PayBizMarmot.a(PayBizMarmot.MarmotError.PERIOD_UNKNOWN_ERROR, hashMap);
                        u.this.L(payResult2, false);
                    }
                });
            }

            @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.a
            public void c(PayParam payParam, com.xunmeng.pinduoduo.pay_core.common.b bVar) {
                if (com.android.efix.d.c(new Object[]{payParam, bVar}, this, e, false, 13231).f1422a) {
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Xe", "0");
                int paymentType = payParam.getPaymentType();
                if (paymentType == 12 || (paymentType == 17 && payParam.isAlipayCreditSignStatus())) {
                    u.this.C();
                }
            }

            @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.a
            public void d(int i, com.xunmeng.pinduoduo.pay_core.common.b bVar) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), bVar}, this, e, false, 13237).f1422a) {
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Xf\u0005\u0007%s", "0", Integer.valueOf(i));
                if (!com.xunmeng.pinduoduo.util.x.a(u.this.e)) {
                    Logger.logI("SkuCheckOrderModel", "fragment is null update pay period " + i, "0");
                } else if (i != 6) {
                    if (i != 7) {
                        if (i == 51 || i == 53 || i == 91 || i == 92) {
                            u.this.B(false);
                            return;
                        }
                        return;
                    }
                    u.this.C();
                } else if (bVar.f18894a == 10 || bVar.f18894a == 14) {
                    u.this.B(false);
                }
            }
        };
        this.h = new c();
        this.aC = com.xunmeng.pinduoduo.sku.m.a();
        com.xunmeng.pinduoduo.pay_core.error.a aVar2 = new com.xunmeng.pinduoduo.pay_core.error.a();
        this.g = aVar2;
        aVar2.b = this;
        aVar2.d(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void aw(JSONObject jSONObject) {
    }

    public JsonElement X() {
        return null;
    }
}
