package com.xunmeng.pinduoduo.web_url_handler.b;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    private static boolean b;
    private static Set<String> c;

    public static boolean a(String str) {
        Set<String> set;
        if (!b) {
            d();
        }
        if (!TextUtils.isEmpty(str) && (set = c) != null && !set.isEmpty()) {
            return c.contains(str);
        }
        return false;
    }

    private static void d() {
        b = true;
        try {
            String y = com.xunmeng.pinduoduo.apollo.a.l().y("web.host_filter", com.pushsdk.a.d);
            if (!TextUtils.isEmpty(y)) {
                JSONArray jSONArray = new JSONArray(y);
                c = new HashSet();
                for (int i = 0; i < jSONArray.length(); i++) {
                    c.add(jSONArray.optString(i));
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076aE\u0005\u0007%s", "0", String.valueOf(c));
            }
        } catch (Exception e) {
            Logger.e("Web.HostFilter", "init, e:", e);
        }
    }
}
