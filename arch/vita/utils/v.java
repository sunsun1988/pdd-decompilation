package com.xunmeng.pinduoduo.arch.vita.utils;

import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class v {
    public static boolean e(String str, String str2) {
        String str3 = com.aimi.android.common.build.a.h;
        if ((!TextUtils.equals(str, "-∞") && !c(str3, str)) || (!TextUtils.equals(str2, "+∞") && !c(str2, str3))) {
            return false;
        }
        return true;
    }

    @Deprecated
    public static boolean a(String str, String str2) {
        return b(str, str2);
    }

    public static boolean b(String str, String str2) {
        int i;
        int i2;
        if (TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return true;
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.equals(str, str2)) {
            String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(str, "\\.");
            String[] k2 = com.xunmeng.pinduoduo.aop_defensor.l.k(str2, "\\.");
            int max = Math.max(com.xunmeng.pinduoduo.aop_defensor.l.m(str), com.xunmeng.pinduoduo.aop_defensor.l.m(str2));
            for (int i3 = 0; i3 < max; i3++) {
                if (i3 < k.length) {
                    i = com.xunmeng.pinduoduo.aop_defensor.h.c(k[i3]);
                } else {
                    i = 0;
                }
                if (i3 < k2.length) {
                    i2 = com.xunmeng.pinduoduo.aop_defensor.h.c(k2[i3]);
                } else {
                    i2 = 0;
                }
                if (i != i2) {
                    if (i2 > i) {
                        return true;
                    }
                    return false;
                }
            }
        }
        return false;
    }

    public static boolean c(String str, String str2) {
        if (TextUtils.equals(str2, str)) {
            return true;
        }
        return d(str, str2);
    }

    public static boolean d(String str, String str2) {
        int i;
        int i2;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            return true;
        }
        String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(str2, "\\.");
        String[] k2 = com.xunmeng.pinduoduo.aop_defensor.l.k(str, "\\.");
        int max = Math.max(com.xunmeng.pinduoduo.aop_defensor.l.m(str2), com.xunmeng.pinduoduo.aop_defensor.l.m(str));
        for (int i3 = 0; i3 < max; i3++) {
            if (i3 < k.length) {
                i = com.xunmeng.pinduoduo.aop_defensor.h.c(k[i3]);
            } else {
                i = 0;
            }
            if (i3 < k2.length) {
                i2 = com.xunmeng.pinduoduo.aop_defensor.h.c(k2[i3]);
            } else {
                i2 = 0;
            }
            if (i != i2) {
                if (i2 <= i) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }
}
