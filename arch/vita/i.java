package com.xunmeng.pinduoduo.arch.vita;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.arch.vita.client.VitaClient;
import com.xunmeng.pinduoduo.arch.vita.h;
import com.xunmeng.pinduoduo.arch.vita.k;

/* loaded from: classes.dex */
public abstract /* synthetic */ class i {
    public static e c(h hVar) {
        return new com.xunmeng.pinduoduo.arch.vita.d.e();
    }

    public static com.xunmeng.pinduoduo.arch.vita.n.b g(h hVar) {
        return new ae();
    }

    public static boolean n(h hVar) {
        return AbTest.isTrue("uninstall_comp_when_not_meet_app_ver", false);
    }

    public static String k(h hVar) {
        int i = h.AnonymousClass1.f8502a[com.xunmeng.pinduoduo.arch.vita.b.a.b().e().ordinal()];
        if (i != 1 && i != 2) {
            return "https://meta.pinduoduo.com";
        }
        return "https://apiv2.hutaojie.com";
    }

    public static void l(h hVar, k kVar) {
    }

    public static boolean a(h hVar) {
        return false;
    }

    public static VitaClient.Env b(h hVar) {
        return VitaClient.Env.ONLINE_PROD;
    }

    public static b d(h hVar) {
        return null;
    }

    public static k.a e(h hVar) {
        return null;
    }

    public static com.xunmeng.pinduoduo.arch.vita.n.a f(h hVar) {
        return null;
    }

    public static j h(h hVar) {
        return null;
    }

    public static com.xunmeng.pinduoduo.arch.vita.o.a i(h hVar) {
        return null;
    }

    public static String j(h hVar) {
        return "/api/app/v1/component/manual/query";
    }

    public static boolean m(h hVar) {
        return true;
    }

    public static boolean o(h hVar) {
        return false;
    }

    public static boolean p(h hVar) {
        return false;
    }
}
