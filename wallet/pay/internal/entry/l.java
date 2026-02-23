package com.xunmeng.pinduoduo.wallet.pay.internal.entry;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.pay_core.PayResultInfo;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import com.xunmeng.pinduoduo.wallet.pay.internal.a.c;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.DetainResult;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayInfoResult;
import com.xunmeng.pinduoduo.wallet.pay.internal.entry.h;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class l implements h.a {
    private j o;
    private com.xunmeng.pinduoduo.wallet.pay.internal.a.d p;
    private h.b s = (h.b) com.xunmeng.pinduoduo.wallet.common.util.e.a(h.b.class);
    public final Runnable h = new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.entry.m

        /* renamed from: a  reason: collision with root package name */
        private final l f25837a;

        @Override // java.lang.Runnable
        public void run() {
            this.f25837a.n();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f25837a = this;
        }
    };
    public h.b g = this.s;
    public final PddHandler i = ThreadPool.getInstance().newMainHandler(ThreadBiz.Wallet);

    public static com.xunmeng.pinduoduo.walletapi.a.b m(PayResultInfo payResultInfo) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075NA\u0005\u0007%s", "0", payResultInfo.toString());
        com.xunmeng.pinduoduo.walletapi.a.b bVar = new com.xunmeng.pinduoduo.walletapi.a.b();
        bVar.f25922a = payResultInfo.getPayResult();
        bVar.b = payResultInfo.getPayResultCode();
        bVar.c = payResultInfo.getPayResultString();
        return bVar;
    }

    private void y(PayResultInfo payResultInfo) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Nb\u0005\u0007%s", "0", payResultInfo.toString());
        this.g.G(m(payResultInfo));
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.entry.h.a
    public void c(PayInfoResult payInfoResult) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075MA\u0005\u0007%s", "0", payInfoResult.toString());
        this.o.c = payInfoResult;
        this.o.j(com.xunmeng.pinduoduo.wallet.pay.internal.c.d.b(payInfoResult));
        this.o.k(payInfoResult.walletDisLanguage);
        if (w(payInfoResult)) {
            this.g.z();
            return;
        }
        boolean x = x(payInfoResult);
        if (payInfoResult.jumpToH5 == 0) {
            this.g.aF();
            this.g.B(null);
            return;
        }
        this.g.A(payInfoResult, x);
    }

    public static boolean l(PayInfoResult payInfoResult) {
        if (payInfoResult.payPassWordStatus == 1) {
            return true;
        }
        return false;
    }

    private boolean t(boolean z) {
        if (!z || TextUtils.isEmpty(this.o.g)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(this.o.g);
            if (jSONObject.has("front_extra_params")) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.optString("front_extra_params"));
                if (!jSONObject2.has("skip_pappay_fail_popup")) {
                    return false;
                }
                if (jSONObject2.optInt("skip_pappay_fail_popup") != 1) {
                    return false;
                }
                return true;
            }
        } catch (Exception e) {
            Logger.e("DDPay.PayEntryPresenter", e);
        }
        return false;
    }

    private void u() {
        this.g.y(true);
        com.xunmeng.pinduoduo.wallet.common.f.c.e(this.o.d, new com.xunmeng.pinduoduo.wallet.common.f.a() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.entry.l.2
            @Override // com.xunmeng.pinduoduo.wallet.common.f.a
            public void d(com.xunmeng.pinduoduo.wallet.common.f.b bVar) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ld", "0");
                l.this.g.aF();
                l.this.g.F();
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.f.a
            public void e(int i, HttpError httpError) {
                l.this.g.aF();
                k kVar = new k();
                kVar.f25833a = i;
                kVar.b = httpError;
                l.this.g.C(kVar);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.f.a
            public void f(String str) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00075LI", "0");
                HttpError httpError = new HttpError();
                httpError.setError_code(0);
                httpError.setError_msg(str);
                e(0, httpError);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.f.a
            public boolean c() {
                return true;
            }
        });
    }

    private void v(final com.xunmeng.pinduoduo.wallet.pay.internal.data.b bVar) {
        if (this.o.c == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075LF", "0");
            e(false);
            return;
        }
        this.g.y(true);
        c.n nVar = new c.n(this.o.d, this.o.e, this.o.c.orderAmount, this.o.c.extendPayInfo, bVar.f25823a);
        nVar.y(bVar.b);
        nVar.p = z();
        nVar.q = A(bVar.h);
        nVar.b = bVar.c;
        nVar.c = bVar.d;
        nVar.k = bVar.e;
        nVar.l = bVar.g;
        if (TextUtils.isEmpty(bVar.f25823a)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075Mo", "0");
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "payTag", "DDPay.PayEntryPresenter");
            WalletMarmot.d(WalletMarmot.MarmotError.PAY_TOKEN_EMPTY).g(hashMap).l();
        }
        if (TextUtils.isEmpty(bVar.b)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075Mz", "0");
            HashMap hashMap2 = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "payToken", bVar.f25823a);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "bindPay", Boolean.toString(bVar.c));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "useBalance", Boolean.toString(bVar.d));
            WalletMarmot.d(WalletMarmot.MarmotError.PAY_BIND_ID_EMPTY).g(hashMap2).l();
        }
        this.p.e(nVar, new com.xunmeng.pinduoduo.wallet.pay.internal.a.a() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.entry.l.3
            public void f(int i, HttpError httpError, JSONObject jSONObject) {
                a(i, httpError, jSONObject, null);
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.a.a
            public void a(int i, HttpError httpError, JSONObject jSONObject, Action action) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075LD", "0");
                l.this.g.aF();
                k kVar = new k();
                kVar.f25833a = i;
                kVar.b = httpError;
                kVar.c = bVar.b;
                kVar.d = true;
                l.this.g.C(kVar);
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.a.b
            public void b(JSONObject jSONObject) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075LC", "0");
                l.this.g.aF();
                l.this.g.F();
            }

            @Override // com.xunmeng.pinduoduo.wallet.pay.internal.a.b
            public void c(String str) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075LZ", "0");
                HttpError httpError = new HttpError();
                httpError.setError_code(0);
                httpError.setError_msg(str);
                f(0, httpError, null);
            }
        });
    }

    private boolean x(PayInfoResult payInfoResult) {
        if (payInfoResult.verifyLevel >= 1) {
            return true;
        }
        return false;
    }

    private String z() {
        String str = this.o.h;
        if (!TextUtils.isEmpty(str)) {
            try {
                return new JSONObject(str).optString("wormhole_ext_map");
            } catch (Exception e) {
                Logger.e("DDPay.PayEntryPresenter", e);
                return null;
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.entry.h.a
    public void d(com.xunmeng.pinduoduo.wallet.pay.internal.data.b bVar) {
        if (this.o.c == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075LF", "0");
            e(false);
        } else if (bVar.f) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075LG", "0");
            u();
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075LV", "0");
            v(bVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.entry.h.a
    public void e(boolean z) {
        PayResultInfo payResultInfo = new PayResultInfo();
        payResultInfo.setPayResult(3);
        if (z) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Na", "0");
            payResultInfo.setPayResultCode(-201);
        }
        y(payResultInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n() {
        this.g.y(true);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.d
    public void q(boolean z) {
        this.g = this.s;
        this.i.removeCallbacks(this.h);
    }

    public l(j jVar, com.xunmeng.pinduoduo.wallet.pay.internal.a.d dVar) {
        this.o = jVar;
        this.p = dVar;
    }

    private String A(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = this.o.h;
        if (!TextUtils.isEmpty(str2)) {
            try {
                return new JSONObject(str2).optString("wormhole_extend_map_info");
            } catch (Exception e) {
                Logger.e("DDPay.PayEntryPresenter", e);
                return null;
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.entry.h.a
    public void b(final boolean z, final int i, String str) {
        String str2;
        if (t(z)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Lg", "0");
            this.i.postDelayed("DDPay.PayEntryPresenter#showLoadingDelay", this.h, 500L);
        } else {
            this.g.y(true);
        }
        final c.p pVar = new c.p();
        pVar.k = this.o.e;
        pVar.j = this.o.d;
        pVar.m = this.o.g;
        pVar.l = this.o.f;
        pVar.n = str;
        if (i == 1) {
            str2 = "1";
        } else {
            str2 = null;
        }
        pVar.q = str2;
        pVar.p = Boolean.valueOf(com.xunmeng.pinduoduo.wallet.common.fingerprint.c.k());
        this.p.c(pVar, new com.xunmeng.pinduoduo.wallet.common.network.a<PayInfoResult>() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.entry.l.1
            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: e */
            public void onResponseErrorWithAction(int i2, HttpError httpError, PayInfoResult payInfoResult, Action action) {
                l.this.i.removeCallbacks(l.this.h);
                l.this.g.aF();
                k kVar = new k();
                kVar.f25833a = i2;
                kVar.b = httpError;
                kVar.e = i;
                l.this.g.C(kVar);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: f */
            public void onResponseSuccess(int i2, PayInfoResult payInfoResult) {
                l.this.i.removeCallbacks(l.this.h);
                if (payInfoResult != null) {
                    l.this.c(payInfoResult);
                    if (z) {
                        l.this.k(payInfoResult, p.g(pVar.p));
                        return;
                    }
                    return;
                }
                onResponseErrorWithAction(0, null, null, null);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.a, com.xunmeng.pinduoduo.wallet.common.network.i
            public void onFailure(Exception exc) {
                l.this.i.removeCallbacks(l.this.h);
                l.this.g.aF();
                l.this.g.D(exc);
            }
        });
    }

    public void k(PayInfoResult payInfoResult, boolean z) {
        com.xunmeng.pinduoduo.wallet.pay.internal.c.b.a().b(false);
        if (payInfoResult.tryRetention) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075N1", "0");
            c.a q = com.xunmeng.pinduoduo.wallet.pay.internal.c.d.q(this.o);
            q.p = Boolean.valueOf(z);
            this.p.d(q, new com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.entry.l.4
                @Override // com.xunmeng.pinduoduo.wallet.common.network.i
                /* renamed from: b */
                public void onResponseSuccess(int i, JSONObject jSONObject) {
                    boolean z2;
                    if (jSONObject != null) {
                        DetainResult detainResult = (DetainResult) JSONFormatUtils.fromJson(jSONObject, DetainResult.class);
                        com.xunmeng.pinduoduo.wallet.pay.internal.c.b a2 = com.xunmeng.pinduoduo.wallet.pay.internal.c.b.a();
                        if (detainResult != null && detainResult.needDetain) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        a2.b(z2);
                    }
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.network.i
                /* renamed from: c */
                public void onResponseErrorWithAction(int i, HttpError httpError, JSONObject jSONObject, Action action) {
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.entry.h.a
    public void a(boolean z, int i) {
        i.a(this, z, i);
    }

    private boolean w(PayInfoResult payInfoResult) {
        return payInfoResult.needUnfreeze;
    }

    @Override // com.xunmeng.pinduoduo.wallet.pay.internal.entry.h.a
    public void f(PayResultInfo payResultInfo) {
        y(payResultInfo);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.d
    /* renamed from: j */
    public void r(h.b bVar) {
        this.g = bVar;
    }
}
