package com.xunmeng.pinduoduo.auth_pay.finshellpay.a.a;

import android.content.Context;
import android.content.pm.Signature;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class a implements d {
    public boolean c(Context context) {
        try {
            Signature[] signatureArr = com.xunmeng.pinduoduo.aop_defensor.d.a(context.getPackageManager(), i(), 64).signatures;
            if (signatureArr != null && signatureArr.length > 0) {
                for (Signature signature : signatureArr) {
                    if (j().equalsIgnoreCase(signature.toCharsString())) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e) {
            Logger.e("Pay.FinShellAppBase", e);
            return false;
        }
    }

    public boolean a(Context context) {
        return AppUtils.h(context, i());
    }

    @Override // com.xunmeng.pinduoduo.auth_pay.finshellpay.a.a.d
    public boolean b(Context context) {
        if (!a(context)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Fs", "0");
            return false;
        } else if (!f(context)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ft", "0");
            return false;
        } else if (!g(context)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Fu", "0");
            return false;
        } else if (!h(context)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Fv", "0");
            return false;
        } else if (!c(context)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Fw", "0");
            return false;
        } else {
            return true;
        }
    }

    @Override // com.xunmeng.pinduoduo.auth_pay.finshellpay.a.a.d
    public String d() {
        if (TextUtils.equals("com.finshell.finance", i())) {
            return "finshell://finance/main/openorderurl?";
        }
        return "wallet://fintech/main/openorderurl?";
    }

    public int e(Context context) {
        return com.xunmeng.pinduoduo.auth_pay.finshellpay.a.b.b.b(context, i());
    }
}
