package com.xunmeng.pinduoduo.wallet.common.sms;

import com.xunmeng.core.log.Logger;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class j {
    public static void a(String str, String str2, String str3, int i, String str4, com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject> aVar) {
        com.xunmeng.pinduoduo.wallet.common.util.n.h(null, new com.xunmeng.pinduoduo.wallet.common.network.g().a("100159").c("mobile", str).c("bind_id", str2).c("channel_type", str3).c("biz_type", String.valueOf(i)).c("trade_id", str4), aVar);
    }

    public static void b(String str, String str2, com.xunmeng.pinduoduo.wallet.common.network.a<com.xunmeng.pinduoduo.wallet.common.card.entity.e> aVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ih", "0");
        com.xunmeng.pinduoduo.wallet.common.util.n.h(null, new com.xunmeng.pinduoduo.wallet.common.network.g().c("service_code", 100002).c("sign_seq", str).c("auth_msg", str2), aVar);
    }
}
