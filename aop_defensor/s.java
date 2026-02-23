package com.xunmeng.pinduoduo.aop_defensor;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.event.error.ErrorCode;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class s {
    public static int a(String str) {
        return f(str, 0);
    }

    public static float c(String str) {
        return h(str, 0.0f);
    }

    public static boolean e(String str) {
        return j(str, false);
    }

    public static long b(String str) {
        return g(str, 0L);
    }

    public static double d(String str) {
        return i(str, 0.0d);
    }

    public static int f(String str, int i) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e) {
                com.xunmeng.pinduoduo.aop_defensor.report.a.a(ErrorCode.EVENT_TRANSFER_ERROR, "Integer.parseInt() throw IllegalArgumentException", e);
            }
        }
        return i;
    }

    public static long g(String str, long j) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Long.parseLong(str);
            } catch (NumberFormatException e) {
                com.xunmeng.pinduoduo.aop_defensor.report.a.a(ErrorCode.EVENT_TRANSFER_ERROR, "Long.parseLong() throw IllegalArgumentException", e);
            }
        }
        return j;
    }

    public static float h(String str, float f) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Float.parseFloat(str);
            } catch (NumberFormatException e) {
                com.xunmeng.pinduoduo.aop_defensor.report.a.a(ErrorCode.EVENT_TRANSFER_ERROR, "Float.parseFloat() throw IllegalArgumentException", e);
            }
        }
        return f;
    }

    public static double i(String str, double d) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Double.parseDouble(str);
            } catch (NumberFormatException e) {
                com.xunmeng.pinduoduo.aop_defensor.report.a.a(ErrorCode.EVENT_TRANSFER_ERROR, "Double.parseDouble() throw IllegalArgumentException", e);
            }
        }
        return d;
    }

    public static boolean j(String str, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Boolean.parseBoolean(str);
            } catch (NumberFormatException e) {
                com.xunmeng.pinduoduo.aop_defensor.report.a.a(ErrorCode.EVENT_TRANSFER_ERROR, "Boolean.parseBoolean() throw IllegalArgumentException", e);
            }
        }
        return z;
    }
}
