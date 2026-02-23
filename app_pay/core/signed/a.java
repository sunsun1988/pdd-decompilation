package com.xunmeng.pinduoduo.app_pay.core.signed;

import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.http.HttpCall;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aj.c;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_pay.core.b.e;
import com.xunmeng.pinduoduo.app_pay.core.j;
import com.xunmeng.pinduoduo.app_pay.core.signed.SignedPayPushHandler;
import com.xunmeng.pinduoduo.app_pay.f;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.pay_core.g;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends g<SignedPayResult> implements SignedPayPushHandler.a {
    private Runnable i;
    private boolean j;
    private WeakReference<BaseFragment> l;
    private SignedPayPushHandler m;
    private e.a n;
    private String o;
    private String p;
    private String q;
    private int h = 1;
    private int r = 10050;

    private synchronized void y(SignedPayResult signedPayResult) {
        BaseFragment baseFragment;
        boolean z = false;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072do\u0005\u0007%s", "0", signedPayResult.toString());
        if (this.j) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072dp", "0");
            x();
            return;
        }
        WeakReference<BaseFragment> weakReference = this.l;
        if (weakReference != null && (baseFragment = weakReference.get()) != null && baseFragment.isAdded()) {
            switch (signedPayResult.getStatus()) {
                case 10001:
                    e.a aVar = this.n;
                    if (aVar != null) {
                        aVar.a();
                    }
                    z = true;
                    break;
                case 10002:
                    long min = Math.min(signedPayResult.getWaitTime(), com.xunmeng.pinduoduo.app_pay.a.r());
                    if (min >= 0) {
                        this.h++;
                        u(min * 1000);
                        break;
                    } else {
                        e.a aVar2 = this.n;
                        if (aVar2 != null) {
                            aVar2.d();
                        }
                        z = true;
                        break;
                    }
                case 10003:
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072dS\u0005\u0007%s", "0", signedPayResult.getErrorInfo());
                    if (this.n != null) {
                        JSONObject jSONObject = null;
                        try {
                            JsonElement errorInfo = signedPayResult.getErrorInfo();
                            if (errorInfo != null) {
                                jSONObject = k.a(errorInfo.toString());
                            }
                        } catch (JSONException e) {
                            Logger.e("Pay.SignedPayQueryHelper", e);
                        }
                        this.n.c(jSONObject);
                    }
                    z = true;
                    break;
                default:
                    e.a aVar3 = this.n;
                    if (aVar3 != null) {
                        aVar3.d();
                    }
                    z = true;
                    break;
            }
            if (z) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072e7", "0");
                this.j = true;
                Runnable runnable = this.i;
                if (runnable != null) {
                    f.c(runnable);
                }
                x();
            }
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072dq", "0");
        x();
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.signed.SignedPayPushHandler.a
    public void a(SignedPayResult signedPayResult) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072dm\u0005\u0007%s", "0", signedPayResult);
        if (signedPayResult.getStatus() != 10001 && signedPayResult.getStatus() != 10003) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072dn", "0");
        } else {
            y(signedPayResult);
        }
    }

    @Override // com.xunmeng.pinduoduo.pay_core.g
    public void c(int i, HttpError httpError) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072dl\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i), String.valueOf(httpError));
        e.a aVar = this.n;
        if (aVar != null) {
            aVar.b(httpError);
        }
        x();
    }

    @Override // com.xunmeng.pinduoduo.pay_core.g
    public void d(Exception exc) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072d9\u0005\u0007%s", "0", Log.getStackTraceString(exc));
        e.a aVar = this.n;
        if (aVar != null) {
            aVar.d();
        }
        x();
    }

    private void s() {
        if (this.m == null) {
            this.m = new SignedPayPushHandler(this.o, this.q);
        }
        this.m.a(this.r, this);
    }

    private void t() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072cI", "0");
        SignedPayPushHandler signedPayPushHandler = this.m;
        if (signedPayPushHandler != null) {
            signedPayPushHandler.b(this.r);
        }
    }

    private void u(long j) {
        if (j > 0) {
            Runnable runnable = new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_pay.core.signed.b

                /* renamed from: a  reason: collision with root package name */
                private final a f7695a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7695a.g();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7695a = this;
                }
            };
            this.i = runnable;
            f.b("Pay.SignedPayQueryHelper#execQueryDelay", runnable, j);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072d3\u0005\u0007%d", "0", Long.valueOf(j));
            return;
        }
        g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public void g() {
        BaseFragment baseFragment;
        if (this.j) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072d4", "0");
            x();
            return;
        }
        WeakReference<BaseFragment> weakReference = this.l;
        if (weakReference != null && (baseFragment = weakReference.get()) != null && baseFragment.isAdded()) {
            if (this.h > com.xunmeng.pinduoduo.app_pay.a.q()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072d6", "0");
                e.a aVar = this.n;
                if (aVar != null) {
                    aVar.d();
                }
                x();
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072d7\u0005\u0007%d", "0", Integer.valueOf(this.h));
            w();
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072d5", "0");
        x();
    }

    public void b(WeakReference<BaseFragment> weakReference, String str, String str2, String str3, long j, e.a aVar) {
        if (aVar == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072cH", "0");
            return;
        }
        this.l = weakReference;
        this.o = str;
        this.p = str2;
        this.q = str3;
        this.n = aVar;
        if (TextUtils.equals(str3, com.xunmeng.pinduoduo.pay_core.b.d)) {
            this.r = 3;
        } else if (TextUtils.equals(str3, com.xunmeng.pinduoduo.pay_core.b.c) || TextUtils.equals(str3, com.xunmeng.pinduoduo.pay_core.b.e)) {
            this.r = 10137;
        }
        s();
        u(j);
    }

    @Override // com.xunmeng.pinduoduo.pay_core.g
    /* renamed from: f */
    public void e(int i, SignedPayResult signedPayResult) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072d8", "0");
        if (signedPayResult == null) {
            c(0, null);
        } else {
            y(signedPayResult);
        }
    }

    private void w() {
        String i = j.i();
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "times", String.valueOf(this.h));
        l.K(hashMap, "order_sn", this.o);
        l.K(hashMap, "channel", this.q);
        if (!TextUtils.isEmpty(this.p)) {
            l.K(hashMap, "transaction_id", this.p);
        } else if (com.xunmeng.pinduoduo.pay_core.b.g(this.q)) {
            HashMap hashMap2 = new HashMap();
            l.I(hashMap2, "pay_channel", this.q);
            com.xunmeng.pinduoduo.app_pay.e.l(60075, "免密轮询接口没xp单号", hashMap2);
        }
        HttpCall.get().method("post").url(i).header(c.b()).params(hashMap).callback(this).build().execute();
    }

    private void x() {
        t();
        this.n = null;
    }
}
