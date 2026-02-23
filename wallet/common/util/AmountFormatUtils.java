package com.xunmeng.pinduoduo.wallet.common.util;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class AmountFormatUtils {
    public static String formatPrice(String str) {
        return com.xunmeng.pinduoduo.aop_defensor.h.h("%.2f", Double.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.d(str)));
    }

    public static String getCentPrice(String str) {
        return com.xunmeng.pinduoduo.aop_defensor.h.h("%.0f", Double.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.d(str) * 100.0d));
    }

    public static String getYuanPrice(String str) {
        return formatPrice(String.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.c(str) / 100.0f));
    }
}
