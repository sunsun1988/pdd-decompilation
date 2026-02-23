package com.xunmeng.pinduoduo.lego.log;

/* loaded from: classes4.dex */
public abstract /* synthetic */ class a {
    public static void b(ILegoLog iLegoLog, String str, String str2, String str3, Object... objArr) {
        iLegoLog.e(str2, str3, objArr);
    }

    public static void c(ILegoLog iLegoLog, String str, String str2, String str3, Throwable th) {
        iLegoLog.e(str2, str3, th);
    }

    public static void e(ILegoLog iLegoLog, String str, String str2, String str3, Object... objArr) {
        iLegoLog.w(str2, str3, objArr);
    }

    public static void f(ILegoLog iLegoLog, String str, String str2, String str3, Throwable th) {
        iLegoLog.w(str2, str3, th);
    }

    public static void h(ILegoLog iLegoLog, String str, String str2, String str3, Object... objArr) {
        iLegoLog.i(str2, str3, objArr);
    }

    public static void i(ILegoLog iLegoLog, String str, String str2, String str3, Throwable th) {
        iLegoLog.i(str2, str3, th);
    }

    public static void k(ILegoLog iLegoLog, String str, String str2, String str3, Object... objArr) {
        iLegoLog.d(str2, str3, objArr);
    }

    public static void l(ILegoLog iLegoLog, String str, String str2, String str3, Throwable th) {
        iLegoLog.d(str2, str3, th);
    }

    public static void m(ILegoLog iLegoLog, String str) {
    }

    public static void a(ILegoLog iLegoLog, String str, String str2, String str3) {
        iLegoLog.e(str2, str3);
    }

    public static void d(ILegoLog iLegoLog, String str, String str2, String str3) {
        iLegoLog.w(str2, str3);
    }

    public static void g(ILegoLog iLegoLog, String str, String str2, String str3) {
        iLegoLog.i(str2, str3);
    }

    public static void j(ILegoLog iLegoLog, String str, String str2, String str3) {
        iLegoLog.d(str2, str3);
    }
}
