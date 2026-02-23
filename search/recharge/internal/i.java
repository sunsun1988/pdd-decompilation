package com.xunmeng.pinduoduo.search.recharge.internal;

import com.aimi.android.common.http.HttpCall;
import com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.aq;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i {
    public static void a(BaseCallback baseCallback, String str) {
        HashMap hashMap = new HashMap(4);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "charge_type", "0");
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mobile", str);
        HttpCall.Builder method = HttpCall.get().method("GET");
        method.url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/virginia/get_mobile_charge_router_in_search_v2?" + aq.a(hashMap)).header(com.xunmeng.pinduoduo.aj.c.b()).callback(baseCallback).build().execute();
    }

    public static void b(BaseCallback baseCallback) {
        HttpCall.Builder method = HttpCall.get().method("GET");
        method.url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/virginia/get_charge_history").header(com.xunmeng.pinduoduo.aj.c.b()).callback(baseCallback).build().execute();
    }

    public static void c(BaseCallback baseCallback) {
        HttpCall.Builder method = HttpCall.get().method("POST");
        method.url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/virginia/clear_charge_history").header(com.xunmeng.pinduoduo.aj.c.b()).callback(baseCallback).build().execute();
    }
}
