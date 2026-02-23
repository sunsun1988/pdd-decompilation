package com.xunmeng.pinduoduo.web_url_handler;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.r;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {
    private static final boolean e = com.xunmeng.pinduoduo.apollo.a.l().s("ab_enable_on_demand_host_sync_cookie_6520", false);

    public static boolean d(String str) {
        if (e) {
            return f.a().b(str);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076ab", "0");
        return false;
    }

    public static Uri a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Uri.parse(str);
        } catch (Exception e2) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000769A\u0005\u0007%s", "0", Log.getStackTraceString(e2));
            return null;
        }
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "null";
        }
        return r.a(str).getHost();
    }

    public static String c(String str, String str2) {
        Uri a2 = a(str);
        if (a2 == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076a8", "0");
            return str;
        } else if (TextUtils.isEmpty(str2)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076a9", "0");
            return str;
        } else {
            return a2.buildUpon().authority(str2).build().toString();
        }
    }
}
