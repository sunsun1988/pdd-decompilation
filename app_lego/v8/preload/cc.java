package com.xunmeng.pinduoduo.app_lego.v8.preload;

import android.net.Uri;
import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class cc {
    public static boolean a(Uri uri, String str) {
        if (uri == null) {
            return false;
        }
        return TextUtils.equals(com.xunmeng.pinduoduo.aop_defensor.q.a(uri, str), "true");
    }

    public static int b(Uri uri, String str, int i) {
        if (uri == null) {
            return i;
        }
        String a2 = com.xunmeng.pinduoduo.aop_defensor.q.a(uri, str);
        try {
            if (!TextUtils.isEmpty(a2)) {
                return Integer.parseInt(a2);
            }
        } catch (Exception unused) {
            com.xunmeng.pinduoduo.lego.log.d.f("UrlUtils", "getInt error: " + str);
        }
        return i;
    }

    public static long c(Uri uri, String str, int i) {
        if (uri == null) {
            return i;
        }
        String a2 = com.xunmeng.pinduoduo.aop_defensor.q.a(uri, str);
        try {
            if (!TextUtils.isEmpty(a2)) {
                return Long.parseLong(a2);
            }
        } catch (Exception unused) {
            com.xunmeng.pinduoduo.lego.log.d.f("UrlUtils", "getLong error: " + str);
        }
        return i;
    }

    public static String d(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        Uri a2 = com.xunmeng.pinduoduo.aop_defensor.r.a(str);
        return str2 + "&" + a2.getEncodedQuery();
    }
}
