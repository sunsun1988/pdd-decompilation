package com.xunmeng.pinduoduo.social.common.util;

import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class aq {
    public static int a(String str, String str2) {
        int i;
        int i2;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(str, "\\.");
            String[] k2 = com.xunmeng.pinduoduo.aop_defensor.l.k(str2, "\\.");
            for (int i3 = 0; i3 < Math.max(k.length, k2.length); i3++) {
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
                if (i < i2) {
                    return -1;
                }
                if (i > i2) {
                    return 1;
                }
            }
        }
        return 0;
    }
}
