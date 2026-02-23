package com.xunmeng.pinduoduo.social.common.util;

import android.support.v4.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class as {
    public static String a(String str, int i) {
        return b(str, i, true);
    }

    public static void j(View view, Set<Integer> set, boolean z) {
        if (z) {
            if (set != null && set.contains(Integer.valueOf(view.getId()))) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                j(viewGroup.getChildAt(i), set, true);
            }
        }
    }

    public static void k(View view) {
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                k(viewGroup.getChildAt(i));
            }
        }
    }

    public static String b(String str, int i, boolean z) {
        if (str != null && com.xunmeng.pinduoduo.aop_defensor.l.m(str) != 0 && com.xunmeng.pinduoduo.aop_defensor.l.m(str) > i) {
            if (z) {
                return com.xunmeng.pinduoduo.amui.b.e.a(str, 0, i) + "...";
            }
            return com.xunmeng.pinduoduo.amui.b.e.a(str, 0, i);
        }
        return str;
    }

    public static Pair<Integer, Integer> e(int i, int i2, double d) {
        PLog.logD("ViewUtils", "calculateWidthAndHeightFixedSize：originWidth=" + i + ",originHeight=" + i2 + ",maxValue=" + d, "0");
        double d2 = (3.0d * d) / 4.0d;
        if (i2 > 0 && i > 0) {
            if (i <= i2) {
                d = d2;
                d2 = d;
            }
            PLog.logD("ViewUtils", "calculateWidthAndHeightFixedSize：currentWidth=" + d + ",currentHeight=" + d2, "0");
            return new Pair<>(Integer.valueOf((int) d), Integer.valueOf((int) d2));
        }
        return new Pair<>(Integer.valueOf((int) d2), Integer.valueOf((int) d));
    }

    public static Pair<Integer, Integer> i(int i, int i2, float f, float f2) {
        int displayWidth = ScreenUtil.getDisplayWidth();
        PLog.logD(com.pushsdk.a.d, "\u0005\u000750t\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(displayWidth), Integer.valueOf(ScreenUtil.getDisplayHeight()));
        PLog.logD(com.pushsdk.a.d, "\u0005\u000750u\u0005\u0007%s\u0005\u0007%s", "0", Float.valueOf(f), Float.valueOf(f2));
        float f3 = displayWidth;
        double d = f3 * f;
        double d2 = f3 * f2;
        if (i2 > 0 && i > 0) {
            if (i2 > i) {
                double d3 = i2;
                Double.isNaN(d);
                Double.isNaN(d3);
                double d4 = i;
                Double.isNaN(d4);
                double d5 = (d / d3) * d4;
                if (d5 <= d2) {
                    d = d2;
                    d2 = d;
                } else {
                    if (d5 < d) {
                        d2 = d;
                        d = d5;
                    }
                    d2 = d;
                }
            } else {
                if (i2 < i) {
                    double d6 = i;
                    Double.isNaN(d);
                    Double.isNaN(d6);
                    double d7 = i2;
                    Double.isNaN(d7);
                    double d8 = (d / d6) * d7;
                    if (d8 > d2) {
                        if (d8 < d) {
                            d2 = d8;
                        }
                    }
                }
                d2 = d;
            }
            PLog.logD(com.pushsdk.a.d, "\u0005\u000750G\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(i2), Double.valueOf(d), Double.valueOf(d2));
            return new Pair<>(Integer.valueOf((int) d), Integer.valueOf((int) d2));
        }
        Double.isNaN(d);
        return new Pair<>(Integer.valueOf((int) (0.75d * d)), Integer.valueOf((int) d));
    }

    public static Pair<Integer, Integer> c(int i, int i2) {
        return e(i, i2, ScreenUtil.getDisplayWidth() * 0.69f);
    }

    public static Pair<Integer, Integer> d(int i, int i2, float f) {
        return e(i, i2, ScreenUtil.getDisplayWidth() * f);
    }

    public static Pair<Integer, Integer> f(int i, int i2) {
        return i(i, i2, 0.69f, 0.38f);
    }

    public static Pair<Integer, Integer> g(int i, int i2, float f) {
        return i(i, i2, f, 0.38f);
    }

    public static Pair<Integer, Integer> h(int i, int i2) {
        return i(i, i2, 0.565f, 0.448f);
    }

    public static void l(TextView textView) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(textView).f(at.b);
    }
}
