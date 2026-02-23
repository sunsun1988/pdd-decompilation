package com.xunmeng.pinduoduo.clipboard;

import android.content.ClipData;
import com.xunmeng.pinduoduo.clipboard.manager.i;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f {
    public static c a(b bVar, d dVar, String str) {
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("16", "readCMEnV2", str);
        h.b(dVar);
        return com.xunmeng.pinduoduo.clipboard.c.b.c().h().y(bVar, dVar);
    }

    public static c b(b bVar, d dVar, String str) {
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("16", "readCMEn5", str);
        h.a(dVar);
        return com.xunmeng.pinduoduo.clipboard.c.b.c().h().y(bVar, dVar);
    }

    public static c c(b bVar, d dVar, String str) {
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("16", "readCMEnPair", str);
        h.c(dVar);
        return com.xunmeng.pinduoduo.clipboard.c.b.c().h().y(bVar, dVar);
    }

    public static void d(b bVar, com.xunmeng.pinduoduo.clipboard.manager.d dVar, d dVar2, String str) {
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("16", "readCMEnAsyncV2", str);
        h.b(dVar2);
        com.xunmeng.pinduoduo.clipboard.c.b.c().h().z(bVar, dVar, dVar2);
    }

    public static void e(b bVar, com.xunmeng.pinduoduo.clipboard.manager.d dVar, d dVar2, String str) {
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("16", "readCMEnAsyncPair", str);
        h.c(dVar2);
        com.xunmeng.pinduoduo.clipboard.c.b.c().h().z(bVar, dVar, dVar2);
    }

    public static void f(String str) {
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("16", "clearCM", str);
        com.xunmeng.pinduoduo.clipboard.c.b.c().h().i();
    }

    public static void g(String str, String str2) {
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("16", "setCMData", str2);
        com.xunmeng.pinduoduo.clipboard.c.b.c().h().j(str);
    }

    public static boolean h(String str, String str2) {
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("16", "setCMDataWithResult", str2);
        return com.xunmeng.pinduoduo.clipboard.c.b.c().h().j(str);
    }

    public static void i(ClipData clipData, String str) {
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("16", "setCMData", str);
        com.xunmeng.pinduoduo.clipboard.c.b.c().h().k(clipData);
    }

    public static void j(i iVar, d dVar, String str) {
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("16", "addCMDataChangedListeners", str);
        h.a(dVar);
        com.xunmeng.pinduoduo.clipboard.c.b.c().h().B(iVar, dVar);
    }

    public static void k(i iVar, String str) {
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("16", "removeCMDataChangedListener", str);
        com.xunmeng.pinduoduo.clipboard.c.b.c().h().C(iVar);
    }

    public static b o() {
        return new b(true, true, 86400000L);
    }

    public static c p(b bVar, String str) {
        com.xunmeng.pinduoduo.sensitive_api.h.a.a("16", "readCMOrigin", str);
        return com.xunmeng.pinduoduo.clipboard.c.b.c().h().g(bVar);
    }

    public static boolean l() {
        return com.xunmeng.pinduoduo.clipboard.c.b.c().e();
    }

    public static void m(com.xunmeng.pinduoduo.clipboard.c.a aVar) {
        com.xunmeng.pinduoduo.clipboard.c.b.c().f(aVar);
    }

    public static void n(com.xunmeng.pinduoduo.clipboard.c.a aVar) {
        com.xunmeng.pinduoduo.clipboard.c.b.c().g(aVar);
    }
}
