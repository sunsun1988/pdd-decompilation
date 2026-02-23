package com.xunmeng.pinduoduo.fastjs.utils;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    public static String f14942a = "";
    public static String b;
    private static boolean g;
    private static HashSet<String> h = new HashSet<>();

    public static void d(String str) {
        h.add(str);
    }

    public static void e() {
        if (b == null) {
            String y = com.xunmeng.pinduoduo.arch.config.m.j().y("ab_webview_kernel_5570", com.pushsdk.a.d);
            b = y;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073ry\u0005\u0007%s", "0", y);
        }
    }

    public static String f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Matcher matcher = Pattern.compile("Chrome/([\\d]+)\\.([\\d]+)\\.([\\d]+)\\.([\\d]+)").matcher(str);
        if (!matcher.find()) {
            return null;
        }
        return com.xunmeng.pinduoduo.aop_defensor.i.b(str, matcher.start(), matcher.end());
    }

    public static void c(String str) {
        f14942a = str;
    }
}
