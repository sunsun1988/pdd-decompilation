package com.xunmeng.pinduoduo.net_adapter.hera.specialcode.riskcontrol;

import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.net_base.hera.a.f;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    public static Pair<String, String> a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String a2 = f.a(str);
        String token = VerifyAuthTokenProcessor.getToken();
        if (!b(a2, token)) {
            return null;
        }
        Logger.logD(com.pushsdk.a.d, "\u0005\u000749S\u0005\u0007%s", "0", token);
        return new Pair<>("VerifyAuthToken", token);
    }

    private static boolean b(String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return false;
        }
        if (com.xunmeng.pinduoduo.net_base.hera.a.a.b(str, JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("RiskControl.black_list_verify_auth_token_apis", "[]"), String.class))) {
            Logger.logI("VerifyAuthToken", "currentApi:" + str + "\t in black list, can not add verifyAuthToken", "0");
            return false;
        }
        return true;
    }
}
