package com.xunmeng.pinduoduo.auth_pay.finshellpay;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.pay_core.f;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static boolean c(Activity activity, JSONObject jSONObject) {
        String e = f.e("Pay.FinShellPayApi", jSONObject, "urlParams");
        if (TextUtils.isEmpty(e)) {
            return false;
        }
        return com.xunmeng.pinduoduo.auth_pay.finshellpay.a.a.c(activity, e);
    }

    public static boolean a(Context context) {
        return com.xunmeng.pinduoduo.auth_pay.finshellpay.a.a.a(context);
    }

    public static String b(Context context) {
        return com.xunmeng.pinduoduo.auth_pay.finshellpay.a.a.b(context);
    }
}
