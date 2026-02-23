package com.xunmeng.pinduoduo.web.d;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.ab.api.IAbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;
import com.xunmeng.pinduoduo.fastjs.main.FastJS;
import java.util.List;
import okhttp3.HttpUrl;
import okhttp3.m;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f25957a;

    public static void b(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075PW\u0005\u0007%s", "0", str);
        g.a();
    }

    public static void c(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075PX\u0005\u0007%s", "0", str);
        g.a().c("doSyncCookieInProcess");
    }

    public static void d(com.xunmeng.pinduoduo.web_entity.a aVar, String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075QH\u0005\u0007%s", "0", str);
        g.a().d(aVar.e(), aVar.f(), str, aVar.g());
    }

    public static void e(String str, String str2, String str3) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075QJ\u0005\u0007%s", "0", str3);
        e.a().f(str, str2, str3);
    }

    public static String f(String str, String str2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Rp\u0005\u0007%s", "0", str2);
        return e.a().e(str, str2);
    }

    public static void g(String str, String str2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Rr\u0005\u0007%s", "0", str2);
        c.b(str, str2);
    }

    public static void h(FastJsWebView fastJsWebView, String str, String str2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Rr\u0005\u0007%s", "0", str2);
        c.c(fastJsWebView, str, str2);
    }

    public static void i(String str, String str2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075S3\u0005\u0007%s", "0", str2);
        g.a().f(r.a(str).getHost(), str2, str);
    }

    public static String j(String str, String str2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075S5\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        return b.a().c(str, str2);
    }

    public static boolean k(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075S6\u0005\u0007%s", "0", str);
        return b.b();
    }

    public static boolean l() {
        try {
            if (FastJS.isFinishInit()) {
                return e.a().b();
            }
            return false;
        } catch (Exception e) {
            Logger.e("UnoCookie.UnoCookieManager", "isModuleUsable: error is ", e);
            return false;
        }
    }

    public static void m(HttpUrl httpUrl, List<m> list, String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075SH\u0005\u0007%s\u0005\u0007%s", "0", httpUrl.toString(), str);
        g.a().e(httpUrl, list);
    }

    static {
        String str;
        IAbTest instance = AbTest.instance();
        if (com.xunmeng.pinduoduo.operation.a.a.f18618a) {
            str = "true";
        } else {
            str = "false";
        }
        f25957a = com.xunmeng.pinduoduo.aop_defensor.h.g(instance.getExpValue("ab_cookie_use_double_6590", str));
    }
}
