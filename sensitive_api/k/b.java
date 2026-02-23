package com.xunmeng.pinduoduo.sensitive_api.k;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    public static String a(com.xunmeng.pinduoduo.supplier.a aVar, String str) {
        com.xunmeng.pinduoduo.sensitive_api_impl.b.b("4", "49", str);
        if (!com.xunmeng.pinduoduo.sa.b.a.a() && !d()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Ng", "0");
            return com.pushsdk.a.d;
        }
        return aVar.d();
    }

    public static String b(com.xunmeng.pinduoduo.supplier.a aVar, String str) {
        com.xunmeng.pinduoduo.sensitive_api_impl.b.b("4", "50", str);
        if (!com.xunmeng.pinduoduo.sa.b.a.a() && !d()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Nj", "0");
            return com.pushsdk.a.d;
        }
        return aVar.e();
    }

    public static void c(com.xunmeng.pinduoduo.supplier.a aVar, Context context, String str) {
        com.xunmeng.pinduoduo.sensitive_api_impl.b.b("4", "107", str);
        if (!com.xunmeng.pinduoduo.sa.b.a.a() && !d()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Nk", "0");
        } else {
            com.xunmeng.pinduoduo.supplier.a.b().c(context);
        }
    }

    private static boolean d() {
        if (TextUtils.equals(com.xunmeng.pinduoduo.basekit.a.b.b().c(), "baidu")) {
            return false;
        }
        return true;
    }
}
