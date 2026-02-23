package com.xunmeng.pinduoduo.market_ad_common.network;

import android.os.Build;
import android.text.TextUtils;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private static String d = "MRS.BlinkenNetWork";
    private static final AtomicBoolean e = new AtomicBoolean(false);
    private static final AtomicBoolean f = new AtomicBoolean(false);

    public static String b(String str) {
        return com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + str;
    }

    public static boolean c(int i) {
        if (!com.aimi.android.common.build.a.f883a && !com.xunmeng.pinduoduo.bridge.a.e()) {
            long b = com.xunmeng.pinduoduo.market_ad_common.util.c.b() - com.xunmeng.pinduoduo.market_ad_common.scheduler.d.a.f(i);
            String str = d;
            Logger.logI(str, i + " blinken cold down in " + (-b), "0");
            if (b >= 0) {
                return true;
            }
            return false;
        }
        Logger.logI(d, "\u0005\u00073WE", "0");
        return true;
    }

    private static String g(int i) {
        if (com.xunmeng.pinduoduo.market_ad_common.util.b.f("ab_mrs_enable_blinken_api_0_6790", true) && i == 0) {
            return "bright_screen";
        }
        if (com.xunmeng.pinduoduo.market_ad_common.util.b.f("ab_mrs_enable_blinken_api_3_6790", false) && i == 3) {
            return "unlock";
        }
        return com.pushsdk.a.d;
    }

    private static AtomicBoolean h(int i) {
        if (i == 0) {
            return e;
        }
        if (i == 3) {
            return f;
        }
        return null;
    }

    public static void a(int i) {
        JSONObject optJSONObject;
        String g = g(i);
        if (TextUtils.isEmpty(g)) {
            String str = d;
            Logger.logI(str, "not support " + i, "0");
            return;
        }
        AtomicBoolean h = h(i);
        if (h == null) {
            String str2 = d;
            Logger.logI(str2, "requesting flag null " + i, "0");
        } else if (h.get()) {
            String str3 = d;
            Logger.logI(str3, i + " blinken api is requesting, skip", "0");
        } else if (!c(i)) {
            String str4 = d;
            Logger.logI(str4, i + " blinken api is not expired", "0");
        } else {
            h.set(true);
            long e2 = com.xunmeng.pinduoduo.market_ad_common.util.b.e("ab_mrs_blinken_client_ttl_6740", 600L);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("manufac", Build.MANUFACTURER);
                jSONObject.put("operation", g);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("internal_version", com.aimi.android.common.build.a.n);
                jSONObject2.put("install_token", a.a());
                jSONObject.put("ext", jSONObject2);
                String str5 = d;
                Logger.logI(str5, "request: " + com.xunmeng.pinduoduo.basekit.a.b.b().e() + ", " + jSONObject, "0");
                String call = HttpCall.get().method("POST").url(b("/api/blinken/user/event/publish")).params(jSONObject.toString()).build().call();
                String str6 = d;
                Logger.logI(str6, "response : " + call, "0");
                if (!TextUtils.isEmpty(call) && (optJSONObject = new JSONObject(call).optJSONObject("result")) != null) {
                    long optLong = optJSONObject.optLong("req_ttl");
                    String str7 = d;
                    Logger.logI(str7, "server ttl " + optLong, "0");
                    e2 = Math.max(e2, optLong);
                }
            } finally {
                try {
                } finally {
                }
            }
        }
    }
}
