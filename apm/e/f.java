package com.xunmeng.pinduoduo.apm.e;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    static boolean f6608a;

    public static void b(boolean z) {
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.LogUtil", "setEnableLog:" + z);
        f6608a = z;
    }

    public static void c(String str, String str2) {
        if (f6608a) {
            com.xunmeng.pinduoduo.apm.common.b.d(str, str2);
        }
    }

    public static void d(String str, String str2, Object... objArr) {
        if (f6608a) {
            com.xunmeng.pinduoduo.apm.common.b.f(str, str2, objArr);
        }
    }
}
