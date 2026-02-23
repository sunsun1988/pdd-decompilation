package com.xunmeng.pinduoduo.app_pay.core.b.a.j;

import android.app.Activity;
import android.util.Log;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_pay.core.b.a.b;
import com.xunmeng.pinduoduo.auth_pay.wxpay.a;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e extends com.xunmeng.pinduoduo.app_pay.core.b.a.b {
    public static void f(boolean z, boolean z2, b.InterfaceC0409b interfaceC0409b) {
        boolean z3;
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "register_app_result", String.valueOf(z));
        l.K(hashMap, "send_req_result", String.valueOf(z2));
        Logger.logI("WechatPaymentSDKApi", "register_app_result: " + z, "0");
        Logger.logI("WechatPaymentSDKApi", "send_req_result: " + z2, "0");
        if (z && z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            if (interfaceC0409b != null) {
                interfaceC0409b.a(b.a.g().l(hashMap));
            }
        } else if (interfaceC0409b != null) {
            interfaceC0409b.a(b.a.h().i(2).j(60105).l(hashMap));
        }
    }

    private void i(final Activity activity, String str, final b.InterfaceC0409b interfaceC0409b) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072bM", "0");
        HashMap<String, String> hashMap = new HashMap<>();
        if (!k(activity)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072bN", "0");
            if (interfaceC0409b != null) {
                interfaceC0409b.a(b.a.h().i(4).l(hashMap));
                return;
            }
            return;
        }
        try {
            final JSONObject a2 = k.a(str);
            if (com.xunmeng.pinduoduo.app_pay.a.Z()) {
                ThreadPool.getInstance().ioTask(ThreadBiz.Wallet, "WechatPaymentSDKApi#realExec", new Runnable(activity, a2, interfaceC0409b) { // from class: com.xunmeng.pinduoduo.app_pay.core.b.a.j.f

                    /* renamed from: a  reason: collision with root package name */
                    private final Activity f7671a;
                    private final JSONObject b;
                    private final b.InterfaceC0409b c;

                    @Override // java.lang.Runnable
                    public void run() {
                        e.g(this.f7671a, this.b, this.c);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7671a = activity;
                        this.b = a2;
                        this.c = interfaceC0409b;
                    }
                });
            } else {
                boolean[] d = com.xunmeng.pinduoduo.auth_pay.wxpay.a.d(activity, a2);
                f(d[0], d[1], interfaceC0409b);
            }
        } catch (JSONException e) {
            Logger.i("WechatPaymentSDKApi", e);
            l.K(hashMap, Consts.ERROR_MSG, Log.getStackTraceString(e));
            if (interfaceC0409b != null) {
                interfaceC0409b.a(b.a.h().i(-1).k(3).l(hashMap));
            }
        }
    }

    private void j(Activity activity, String str, final b.InterfaceC0409b interfaceC0409b) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072c7", "0");
        com.xunmeng.pinduoduo.app_pay.e.l(60045, "微信支付v2方案启用", null);
        if (!com.xunmeng.pinduoduo.auth_pay.wxpay.a.a(activity).isWXAppInstalled()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072bN", "0");
            if (interfaceC0409b != null) {
                interfaceC0409b.a(b.a.h().i(4));
                return;
            }
            return;
        }
        try {
            com.xunmeng.pinduoduo.auth_pay.wxpay.a.f(activity, k.a(str), new a.InterfaceC0479a() { // from class: com.xunmeng.pinduoduo.app_pay.core.b.a.j.e.2
                @Override // com.xunmeng.pinduoduo.auth_pay.wxpay.a.InterfaceC0479a
                public void c(boolean z, boolean z2) {
                    e.f(z, z2, interfaceC0409b);
                }
            });
        } catch (JSONException e) {
            Logger.logI("WechatPaymentSDKApi", e.getMessage(), "0");
            ThrowableExtension.printStackTrace(e);
            if (interfaceC0409b != null) {
                interfaceC0409b.a(b.a.h().i(-1).k(3));
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.a.b
    public boolean a(final Activity activity, final String str, final b.InterfaceC0409b interfaceC0409b) {
        boolean g = com.xunmeng.pinduoduo.aop_defensor.h.g(e("distribute_to_normal_pay"));
        boolean g2 = com.xunmeng.pinduoduo.aop_defensor.h.g(e("wx_credit_sign_failed_to_pay"));
        if (!g && !g2) {
            com.xunmeng.pinduoduo.app_pay.f.b("WechatPaymentSDKApi#executePay", new Runnable() { // from class: com.xunmeng.pinduoduo.app_pay.core.b.a.j.e.1
                @Override // java.lang.Runnable
                public void run() {
                    e.this.b(activity, str, interfaceC0409b);
                }
            }, com.xunmeng.pinduoduo.app_pay.b.c());
            return false;
        }
        Logger.logI("WechatPaymentSDKApi", "no delay isWxSignScene: " + g2, "0");
        b(activity, str, interfaceC0409b);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(Activity activity, JSONObject jSONObject, final b.InterfaceC0409b interfaceC0409b) {
        final boolean[] d = com.xunmeng.pinduoduo.auth_pay.wxpay.a.d(activity, jSONObject);
        com.xunmeng.pinduoduo.app_pay.f.a("WechatPaymentSDKApi#execWXResult", new Runnable(d, interfaceC0409b) { // from class: com.xunmeng.pinduoduo.app_pay.core.b.a.j.g

            /* renamed from: a  reason: collision with root package name */
            private final boolean[] f7672a;
            private final b.InterfaceC0409b b;

            @Override // java.lang.Runnable
            public void run() {
                e.f(r0[0], this.f7672a[1], this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7672a = d;
                this.b = interfaceC0409b;
            }
        });
    }

    private boolean k(Activity activity) {
        return com.xunmeng.pinduoduo.auth_pay.wxpay.a.a(activity).isWXAppInstalled();
    }

    private static boolean l() {
        if (com.xunmeng.pinduoduo.app_pay.a.j() && com.xunmeng.pinduoduo.app_pay.g.e()) {
            return true;
        }
        return false;
    }

    public void b(Activity activity, String str, b.InterfaceC0409b interfaceC0409b) {
        if (l()) {
            j(activity, str, interfaceC0409b);
        } else {
            i(activity, str, interfaceC0409b);
        }
    }

    public e(int i) {
        super(i);
    }
}
