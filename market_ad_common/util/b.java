package com.xunmeng.pinduoduo.market_ad_common.util;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.m;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    public static boolean f(String str, boolean z) {
        String str2;
        if (z) {
            str2 = "true";
        } else {
            str2 = "false";
        }
        return l.R("true", a(str, str2));
    }

    public static String a(String str, String str2) {
        return m.j().y(str, str2);
    }

    public static int b(String str, int i) {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.e(m.j().y(str, com.pushsdk.a.d), i);
    }

    public static boolean c(String str, String str2) {
        if (!TextUtils.equals(a(str, str2), "true") && !com.aimi.android.common.build.a.f883a) {
            return false;
        }
        return true;
    }

    public static boolean d(String str, boolean z) {
        return TextUtils.equals(a(str, String.valueOf(z)), "true");
    }

    public static long e(String str, long j) {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.f(a(str, String.valueOf(j)), j);
    }
}
