package com.xunmeng.pinduoduo.hybrid.a;

import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private static final Set<String> b = new HashSet();

    public static void a(String str, String str2, int i, JSONObject jSONObject) {
        String jSONObject2;
        String h = h.h("%s.%s", str, str2);
        if (!b.add(h)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Hw\u0005\u0007%s", "0", h);
            return;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        l.I(hashMap, "track_key", "duplicate_response");
        l.I(hashMap, "jsapi_name", h);
        l.I(hashMap3, "response_code", Long.valueOf(i));
        if (jSONObject == null) {
            jSONObject2 = com.pushsdk.a.d;
        } else {
            jSONObject2 = jSONObject.toString();
        }
        l.I(hashMap2, "response", jSONObject2);
        l.I(hashMap, "module_name", str);
        l.I(hashMap, "method_name", str2);
        Logger.logW(com.pushsdk.a.d, "\u0005\u00073HG\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", h, hashMap, hashMap2, hashMap3);
        ITracker.PMMReport().customReport(new c.a().q(70014L).l(hashMap).n(hashMap2).o(hashMap3).v());
    }
}
