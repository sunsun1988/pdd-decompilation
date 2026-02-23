package com.xunmeng.pinduoduo.lego.log;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static ILegoLog f16751a;

    public static void b(String str, String str2) {
        f16751a.e(str, str2);
    }

    public static void c(String str, String str2, Object... objArr) {
        f16751a.e(str, str2, objArr);
    }

    public static void d(String str, String str2, Throwable th) {
        f16751a.e(str, str2, th);
    }

    public static void e(String str, String str2) {
        f16751a.w(str, str2);
    }

    public static void f(String str, String str2) {
        f16751a.i(str, str2);
    }

    public static void g(String str, String str2, Object... objArr) {
        f16751a.i(str, str2, objArr);
    }

    public static void h(String str, String str2) {
        f16751a.d(str, str2);
    }

    public static void i(String str, String str2, Object... objArr) {
        f16751a.d(str, str2, objArr);
    }

    public static void j(String str, String str2, Throwable th) {
        f16751a.d(str, str2, th);
    }

    static {
        ILegoLog a2;
        if (com.xunmeng.pinduoduo.lego.dependency.a.g().e()) {
            a2 = b.b();
        } else {
            a2 = f.a();
        }
        f16751a = a2;
    }
}
