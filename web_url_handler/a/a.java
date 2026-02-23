package com.xunmeng.pinduoduo.web_url_handler.a;

import android.net.Uri;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.web_url_handler.c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private static volatile a f;
    private final Map<String, String> e = new HashMap();

    public static a a() {
        if (f == null) {
            synchronized (a.class) {
                if (f == null) {
                    String t = m.j().t("web.ipv6_only_hosts", "{\n    \"m.pinduoduo.net\":{\n        \"ipv6_host\":\"m-ipv6.pinduoduo.net\"\n    }\n}");
                    f = new a();
                    if (!TextUtils.isEmpty(t)) {
                        try {
                            JSONObject a2 = k.a(t);
                            Iterator<String> keys = a2.keys();
                            while (keys.hasNext()) {
                                String next = keys.next();
                                JSONObject jSONObject = a2.getJSONObject(next);
                                String optString = jSONObject.optString("monica");
                                if (TextUtils.isEmpty(optString) || h.g(m.j().y(optString, "false"))) {
                                    f.g(next, jSONObject.optString("ipv6_host"));
                                }
                            }
                        } catch (JSONException e) {
                            Logger.e("Uno.IPv6OnlyConfigHelper", "get, parse json caught: ", e);
                            f.h();
                        }
                    }
                }
            }
        }
        Logger.logI("Uno.IPv6OnlyConfigHelper", "get: %s", "0", f);
        return f;
    }

    private void g(String str, String str2) {
        l.I(this.e, str, str2);
    }

    private void h() {
        this.e.clear();
    }

    public boolean b(String str) {
        return this.e.containsValue(str);
    }

    private a() {
    }

    public String c(String str) {
        return c.c(str, (String) l.h(this.e, r.a(str).getHost()));
    }

    public String d(String str) {
        Uri a2 = r.a(str);
        String host = a2.getHost();
        if (!b(host)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076aD\u0005\u0007%s", "0", a2.getHost());
            return null;
        }
        for (Map.Entry<String, String> entry : this.e.entrySet()) {
            if (TextUtils.equals(host, entry.getValue())) {
                return c.c(str, entry.getKey());
            }
        }
        return null;
    }
}
