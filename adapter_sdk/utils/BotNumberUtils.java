package com.xunmeng.pinduoduo.adapter_sdk.utils;

import com.xunmeng.pinduoduo.basekit.commonutil.b;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotNumberUtils {
    public static float parseFloat(String str) {
        return b.g(str, 0.0f);
    }

    public static int parseInt(String str) {
        return b.e(str, 0);
    }

    public static double parseDouble(String str) {
        return b.h(str, 0.0d);
    }

    public static long parseLong(String str) {
        return b.f(str, 0L);
    }

    public static double parseDouble(String str, double d) {
        return b.h(str, d);
    }

    public static float parseFloat(String str, float f) {
        return b.g(str, f);
    }

    public static int parseInt(String str, int i) {
        return b.e(str, i);
    }

    public static long parseLong(String str, long j) {
        return b.f(str, j);
    }
}
