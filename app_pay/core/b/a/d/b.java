package com.xunmeng.pinduoduo.app_pay.core.b.a.d;

import android.app.Activity;
import android.util.Log;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_pay.core.b.a.b;
import com.xunmeng.pinduoduo.app_pay.g;
import com.xunmeng.pinduoduo.pay_core.f;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends com.xunmeng.pinduoduo.app_pay.core.b.a.b {
    private static String b(String str) {
        try {
            return f.e("Pay.DcepaymentSDK", new JSONObject(f.e("Pay.DcepaymentSDK", new JSONObject(str), "prepay_data")), "ecny_scheme");
        } catch (Exception e) {
            Logger.logW("Pay.DcepaymentSDK", Log.getStackTraceString(e), "0");
            return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_pay.core.b.a.b
    public boolean a(Activity activity, String str, b.InterfaceC0409b interfaceC0409b) {
        if (g.g(activity, "cn.gov.pbc.dcep")) {
            boolean a2 = com.xunmeng.pinduoduo.auth_pay.dcepay.a.a(activity, b(str));
            if (a2) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072bg", "0");
                if (interfaceC0409b != null) {
                    interfaceC0409b.a(b.a.g());
                    return a2;
                }
                return a2;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072bv", "0");
            if (interfaceC0409b != null) {
                interfaceC0409b.a(b.a.h());
                return a2;
            }
            return a2;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072bw", "0");
        if (interfaceC0409b != null) {
            interfaceC0409b.a(b.a.h().i(4));
        }
        return false;
    }

    public b(int i) {
        super(i);
    }
}
