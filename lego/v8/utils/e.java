package com.xunmeng.pinduoduo.lego.v8.utils;

/* loaded from: classes4.dex */
public abstract /* synthetic */ class e {
    public static void a(d dVar, String str, int i, String str2) {
        dVar.e(str, "[e%d], %s", Integer.valueOf(i), str2);
    }

    public static void c(d dVar, String str, int i, String str2) {
        dVar.i(str, "[i%d], %s", Integer.valueOf(i), str2);
    }

    public static void b(d dVar, String str, int i, String str2, Throwable th) {
        dVar.e(str, "[e" + i + "], " + str2, th);
    }

    public static void d(d dVar, String str, int i, String str2, Object... objArr) {
        dVar.i(str, "[i" + i + "], " + str2, objArr);
    }
}
