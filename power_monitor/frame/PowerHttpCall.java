package com.xunmeng.pinduoduo.power_monitor.frame;

import android.text.TextUtils;
import com.xunmeng.basiccomponent.titan.api.TitanApiRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.IOException;
import java.util.HashMap;
import okhttp3.aa;
import okhttp3.af;
import okhttp3.ag;
import okhttp3.ah;
import okhttp3.g;
import okhttp3.w;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PowerHttpCall {
    private static final String LOG_TAG = "PowerHttpCall";

    public static void httpCallByRequestBodyString(String str, String str2) {
        w.a().e().aQ(new af.a().l(str).s(buildRequestBody("[" + str2 + "]")).y()).enqueue(new g() { // from class: com.xunmeng.pinduoduo.power_monitor.frame.PowerHttpCall.1
            @Override // okhttp3.g
            public void f(okhttp3.f fVar, IOException iOException) {
                Logger.logE(PowerHttpCall.LOG_TAG, "call failure: " + iOException, "0");
            }

            @Override // okhttp3.g
            public void g(okhttp3.f fVar, ah ahVar) throws IOException {
                Logger.logI(PowerHttpCall.LOG_TAG, "on response: " + ahVar, "0");
            }
        });
    }

    public static ag buildRequestBody(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074zE", "0");
            return null;
        }
        HashMap<String, String> b = com.xunmeng.pinduoduo.aj.c.b();
        if (b.containsKey(TitanApiRequest.CONTENT_TYPE)) {
            str2 = (String) l.L(b, TitanApiRequest.CONTENT_TYPE);
        } else {
            str2 = "application/json";
        }
        return ag.l(aa.b(str2), str);
    }
}
