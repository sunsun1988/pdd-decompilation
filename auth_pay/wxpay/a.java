package com.xunmeng.pinduoduo.auth_pay.wxpay;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbiz.OpenWebview;
import com.tencent.mm.opensdk.modelpay.PayReq;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.tencent.mm.opensdk.utils.ILog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.bd.a.a;
import com.xunmeng.pinduoduo.pay_core.f;
import com.xunmeng.pinduoduo.sa.aop.b;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static ILog h = new ILog() { // from class: com.xunmeng.pinduoduo.auth_pay.wxpay.a.1
        @Override // com.tencent.mm.opensdk.utils.ILog
        public void d(String str, String str2) {
            Logger.logI(str, str2, "0");
        }

        @Override // com.tencent.mm.opensdk.utils.ILog
        public void e(String str, String str2) {
            Logger.logE(str, str2, "0");
        }

        @Override // com.tencent.mm.opensdk.utils.ILog
        public void i(String str, String str2) {
            Logger.logI(str, str2, "0");
        }

        @Override // com.tencent.mm.opensdk.utils.ILog
        public void v(String str, String str2) {
            Logger.logI(str, str2, "0");
        }

        @Override // com.tencent.mm.opensdk.utils.ILog
        public void w(String str, String str2) {
            Logger.logW(str, str2, "0");
        }
    };

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.auth_pay.wxpay.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public interface InterfaceC0479a {
        void c(boolean z, boolean z2);
    }

    public static IWXAPI a(Context context) {
        return b(context, true);
    }

    public static IWXAPI b(Context context, boolean z) {
        return c(context, z, false);
    }

    public static boolean[] d(Context context, JSONObject jSONObject) {
        boolean[] zArr = new boolean[2];
        String e = f.e("WxpayApi", jSONObject, "sign");
        String e2 = f.e("WxpayApi", jSONObject, "timestamp");
        String e3 = f.e("WxpayApi", jSONObject, "package");
        String e4 = f.e("WxpayApi", jSONObject, "noncestr");
        String e5 = f.e("WxpayApi", jSONObject, "partnerid");
        String e6 = f.e("WxpayApi", jSONObject, "appid");
        String e7 = f.e("WxpayApi", jSONObject, "prepayid");
        PayReq payReq = new PayReq();
        payReq.appId = e6;
        payReq.partnerId = e5;
        payReq.prepayId = e7;
        payReq.packageValue = e3;
        payReq.nonceStr = e4;
        payReq.timeStamp = l.l(e2);
        payReq.sign = e;
        IWXAPI a2 = a(context);
        if (com.xunmeng.pinduoduo.bridge.a.k()) {
            zArr[0] = a2.registerApp(com.xunmeng.pinduoduo.j.a.a().b());
            i(context, payReq);
            zArr[1] = true;
        } else {
            zArr[0] = a2.registerApp(com.xunmeng.pinduoduo.j.a.a().b());
            zArr[1] = a2.sendReq(payReq);
        }
        return zArr;
    }

    public static IWXAPI c(Context context, boolean z, boolean z2) {
        IWXAPI createWXAPI;
        if (z2) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072FG", "0");
            createWXAPI = new com.xunmeng.pinduoduo.bd.a(com.xunmeng.pinduoduo.bridge.a.b(context), com.xunmeng.pinduoduo.j.a.a().b(), z);
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072FZ", "0");
            createWXAPI = WXAPIFactory.createWXAPI(com.xunmeng.pinduoduo.bridge.a.b(context), com.xunmeng.pinduoduo.j.a.a().b(), z);
        }
        createWXAPI.setLogImpl(h);
        return createWXAPI;
    }

    public static boolean e(Context context, JSONObject jSONObject) {
        String e = f.e("WxpayApi", jSONObject, "sign_url");
        OpenWebview.Req req = new OpenWebview.Req();
        req.url = e;
        return WXAPIFactory.createWXAPI(com.xunmeng.pinduoduo.bridge.a.b(context), com.xunmeng.pinduoduo.j.a.a().b(), true).sendReq(req);
    }

    public static boolean[] g(Context context, String str) {
        JSONObject jSONObject;
        boolean[] zArr = new boolean[2];
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Gd", "0");
        try {
            jSONObject = k.a(str);
        } catch (JSONException e) {
            Logger.e("WxpayApi", e);
            jSONObject = null;
        }
        if (context != null && jSONObject != null) {
            String e2 = f.e("WxpayApi", jSONObject, "business_type");
            String e3 = f.e("WxpayApi", jSONObject, "query");
            String c = f.c("WxpayApi", jSONObject, "ext_info", com.pushsdk.a.d, true);
            IWXAPI c2 = c(context, true, true);
            if (c2.getWXAppSupportAPI() < 620889344) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072GP", "0");
                zArr[0] = false;
                return zArr;
            }
            zArr[0] = true;
            a.C0504a c0504a = new a.C0504a();
            c0504a.f8852a = e2;
            c0504a.b = e3;
            c0504a.c = c;
            if (!com.xunmeng.pinduoduo.bridge.a.k()) {
                zArr[1] = c2.sendReq(c0504a);
            } else {
                i(context, c0504a);
                zArr[1] = true;
            }
            return zArr;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072Gx", "0");
        zArr[0] = true;
        zArr[1] = false;
        return zArr;
    }

    private static void i(Context context, BaseReq baseReq) {
        Intent intent = new Intent();
        intent.putExtra("extra_wx_request_type", baseReq.getType());
        intent.setAction("htj_wx_proxy");
        Bundle bundle = new Bundle();
        baseReq.toBundle(bundle);
        intent.putExtras(bundle);
        b.a(context, intent, "com.xunmeng.pinduoduo.auth_pay.wxpay.a_2#a");
    }

    public static void f(Context context, JSONObject jSONObject, InterfaceC0479a interfaceC0479a) {
        WXPayActivity.a(context, jSONObject, interfaceC0479a);
    }
}
