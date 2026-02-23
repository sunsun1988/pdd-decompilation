package com.xunmeng.pinduoduo.lego.v8.e;

import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    private static int g = 100;

    public static float b(long j, long j2) {
        return ((float) (j - j2)) / 1000.0f;
    }

    public static String a() {
        String str = "29503." + g;
        g++;
        return str;
    }

    public static void c(int i, String str, String str2, long j, float f, String str3) {
        a.b().g(i, str, str2, j, f, str3);
    }

    public static void d(String str, long j, float f, String str2) {
        a.b().h(str, j, f, str2);
    }

    public static void e(String str, long j, float f, Map<String, String> map, String str2) {
        a.b().i(str, j, f, map, str2);
    }

    public static void f(String str, long j, float f, String str2, String str3) {
        a.b().j(str, j, f, str2, str3);
    }
}
