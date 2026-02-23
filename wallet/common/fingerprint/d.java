package com.xunmeng.pinduoduo.wallet.common.fingerprint;

import com.xunmeng.pinduoduo.wallet.common.network.g;
import com.xunmeng.pinduoduo.wallet.common.util.n;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class d {
    public static void a(String str, String str2, String str3, com.xunmeng.pinduoduo.wallet.common.network.a aVar) {
        n.h(null, new g().c("service_code", 100031).c("public_key", str2).c("pay_token", str).c("sign", str3).c("biometric_type", "1"), aVar);
    }

    public static void b(com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject> aVar) {
        n.h(null, new g().c("service_code", 100032), aVar);
    }
}
