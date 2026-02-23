package com.xunmeng.pinduoduo.auth_pay.alipay;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.alipay.sdk.app.PayTask;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.pay_core.PayResultInfo;
import com.xunmeng.pinduoduo.pay_core.f;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    public static void a(Activity activity, String str) {
        if (!TextUtils.isEmpty(str) && activity != null) {
            try {
                JSONObject a2 = k.a(str);
                String str2 = "https://mapi.alipay.com/gateway.do?" + h(a2);
                try {
                    com.xunmeng.pinduoduo.sa.aop.b.a(activity, new Intent("android.intent.action.VIEW", r.a("alipays://platformapi/startapp?appId=20000067&url=" + Uri.encode(str2, "utf-8"))), "com.xunmeng.pinduoduo.auth_pay.alipay.a_2#a");
                    return;
                } catch (ActivityNotFoundException e) {
                    ThrowableExtension.printStackTrace(e);
                    if (AbTest.instance().isFlowControl("ab_auth_pay_log_exception_5910", true)) {
                        Logger.logE("AlipayAPI", "[directDebit] exception: " + Log.getStackTraceString(e), "0");
                    }
                    g(2, false);
                    return;
                }
            } catch (JSONException e2) {
                Logger.e("AlipayAPI", e2);
                g(2, true);
                return;
            }
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072F7", "0");
        g(2, true);
    }

    public static void c(final Activity activity, String str, final boolean z) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
        } catch (Throwable th) {
            jSONObject = new JSONObject();
            Logger.e("AlipayAPI", th);
        }
        final String e = f.e("AlipayAPI", jSONObject, "order_info");
        Runnable runnable = new Runnable() { // from class: com.xunmeng.pinduoduo.auth_pay.alipay.b.1
            @Override // java.lang.Runnable
            public void run() {
                PayTask payTask = new PayTask(activity);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072F5", "0");
                if (z) {
                    b.d(true);
                }
                String pay = payTask.pay(e, false);
                if (z) {
                    b.d(false);
                }
                Logger.logI("AlipayAPI", "after passThrough pay " + pay, "0");
                AliPayResult aliPayResult = new AliPayResult(pay);
                String resultStatus = aliPayResult.getResultStatus();
                PayResultInfo payResultInfo = new PayResultInfo();
                if (TextUtils.equals(resultStatus, "9000")) {
                    payResultInfo.setPayResult(1);
                } else if (TextUtils.equals(resultStatus, "6001")) {
                    payResultInfo.setPayResult(3);
                } else {
                    payResultInfo.setPayResult(2);
                }
                payResultInfo.addExtra("sdk_return_code", aliPayResult.getResultStatus());
                payResultInfo.addExtra("sdk_return_msg", aliPayResult.getMemo());
                b.e(payResultInfo);
            }
        };
        if (f()) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Wallet, "AlipayAPI#passThrough", runnable);
        } else {
            ThreadPool.getInstance().computeTask(ThreadBiz.Wallet, "AlipayAPI#passThrough", runnable);
        }
    }

    public static void d(boolean z) {
        try {
            Logger.logI("AlipayAPI", "forceWeb:" + z, "0");
            PayTask.class.getField("forceWeb").setBoolean(PayTask.class, z);
        } catch (Exception e) {
            Logger.logE("AlipayAPI", "forceWeb error: " + l.s(e), "0");
        }
    }

    public static void e(PayResultInfo payResultInfo) {
        Message0 message0 = new Message0("pay_message");
        message0.put("extra", payResultInfo);
        MessageCenter.getInstance().send(message0);
    }

    private static void g(int i, boolean z) {
        String str;
        PayResultInfo payResultInfo = new PayResultInfo();
        payResultInfo.setPaymentType(5);
        payResultInfo.setPayResult(i);
        if (z) {
            str = "2";
        } else {
            str = GalerieService.APPID_C;
        }
        payResultInfo.addExtra("key_pay_app_start_status", str);
        e(payResultInfo);
    }

    private static String h(JSONObject jSONObject) {
        try {
            return i(jSONObject, f.d("AlipayAPI", jSONObject, "_input_charset", "utf-8"));
        } catch (UnsupportedEncodingException e) {
            Logger.e("AlipayAPI", e);
            return com.pushsdk.a.d;
        }
    }

    private static String i(JSONObject jSONObject, String str) throws UnsupportedEncodingException {
        if (jSONObject == null) {
            return com.pushsdk.a.d;
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            String e = f.e("AlipayAPI", jSONObject, next);
            if (sb.length() > 0) {
                sb.append('&');
            }
            sb.append(next);
            sb.append('=');
            sb.append(r.d(e, str));
        }
        return sb.toString();
    }

    public static int b(Activity activity, String str) {
        if (TextUtils.isEmpty(str)) {
            return 60003;
        }
        try {
            com.xunmeng.pinduoduo.sa.aop.b.a(activity, new Intent("android.intent.action.VIEW", r.a(str)), "com.xunmeng.pinduoduo.auth_pay.alipay.a_2#b");
            return -1;
        } catch (ActivityNotFoundException e) {
            Logger.e("AlipayAPI", e);
            return 60140;
        }
    }

    private static boolean f() {
        if (!NewAppConfig.debuggable() && !AbTest.instance().isFlowControl("ab_auth_pay_ali_io_0522", false)) {
            return false;
        }
        return true;
    }
}
