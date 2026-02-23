package com.xunmeng.pinduoduo.push_plugin_init.interfaces.adpter.marcket_ad_common;

import com.xunmeng.pinduoduo.market_ad_common.c.a;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class QuotaRecordUtil {
    public static boolean allowPushToShow(String str) {
        return a.f(str);
    }

    public static void onResourceImpl(String str, String str2, JSONObject jSONObject, long j) {
        a.a(str, str2, jSONObject, j);
    }
}
