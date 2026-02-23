package com.xunmeng.pinduoduo.web.thirdparty;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.aimi.android.common.entity.ForwardProps;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.aop_defensor.r;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private static volatile a d;

    public static synchronized a a() {
        a aVar;
        synchronized (a.class) {
            if (d == null) {
                synchronized (a.class) {
                    if (d == null) {
                        d = new a();
                    }
                }
            }
            aVar = d;
        }
        return aVar;
    }

    private static boolean e(String str) {
        String str2 = com.pushsdk.a.d;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            str2 = Uri.parse(str).getQueryParameter("__pdd_container_type");
        } catch (Exception e) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000765N\u0005\u0007%s\u0005\u0007%s", "0", str, l.s(e));
        }
        return TextUtils.equals(str2, "1");
    }

    public void c(ForwardProps forwardProps) {
        if (p.g(com.xunmeng.pinduoduo.bridge.a.y("network_test.allow_load_3rd_url", false))) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000766M", "0");
        } else if (!b()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000767n", "0");
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007681\u0005\u0007%s", "0", forwardProps);
            if (!TextUtils.equals(forwardProps.getType(), "web")) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000768B", "0");
                return;
            }
            String d2 = c.d(forwardProps);
            if (TextUtils.isEmpty(d2)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000769f", "0");
            } else if (!URLUtil.isNetworkUrl(d2) && !e(d2)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000769S", "0");
            } else if (c.g(d2) && !e(d2)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076aA\u0005\u0007%s", "0", d2);
            } else {
                String f = f(d2);
                if (!l.R(f, d2)) {
                    c.h(f, forwardProps);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00076bf\u0005\u0007%s\u0005\u0007%s", "0", d2, f);
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076bW\u0005\u0007%s", "0", "third_party_web");
                forwardProps.setType("third_party_web");
                b.a().b(forwardProps);
            }
        }
    }

    private static String f(String str) {
        Uri a2 = r.a(str);
        if (a2.getAuthority() != null && a2.getScheme() != null) {
            return str;
        }
        Uri.Builder buildUpon = a2.buildUpon();
        Uri a3 = r.a(com.xunmeng.pinduoduo.web.j.c.d());
        buildUpon.scheme(a3.getScheme());
        buildUpon.authority(a3.getAuthority());
        return com.xunmeng.pinduoduo.web.j.c.b(buildUpon.build().toString());
    }

    public boolean b() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_open_third_party_web_5170", false);
    }

    private a() {
    }
}
