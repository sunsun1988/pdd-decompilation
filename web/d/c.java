package com.xunmeng.pinduoduo.web.d;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;
import com.xunmeng.pinduoduo.fastjs.main.FastJS;
import java.util.HashMap;
import java.util.Map;
import meco.logger.MecoShell;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {
    private static final boolean d = com.xunmeng.pinduoduo.aop_defensor.h.g(m.j().y("mc_more_cookie_verify", "false"));

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(String str, String str2) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "timing", String.valueOf(1));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "core_type", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "event", String.valueOf(1));
        k(hashMap, null, null, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(FastJsWebView fastJsWebView, String str, String str2) {
        if (fastJsWebView == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075PK", "0");
        } else if (!FastJS.isFinishInit()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075PL", "0");
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            e(str, fastJsWebView.getWebViewName(), e.a().e(str, "RequestCookieMonitor#verifyCookie"), str2, currentTimeMillis);
        }
    }

    private static void f(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Rz", "0");
        a.c(str, "RequestCookieMonitor#correctCookie");
        g(str);
    }

    private static String h(String str) {
        for (String str2 : com.xunmeng.pinduoduo.aop_defensor.l.k(str, "; ")) {
            String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(str2, "=");
            if (TextUtils.equals(k[0], "PDDAccessToken")) {
                if (k.length == 2) {
                    return k[1];
                }
                return com.pushsdk.a.d;
            }
        }
        return null;
    }

    private static void j(String str, int i, String str2, String str3, long j) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "core_type", str);
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("MECO", str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "meco_version", MecoShell.getInstance().getMecoCoreVersion());
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "timing", String.valueOf(2));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "event", String.valueOf(i));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "request_biz", str3);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_url_path", com.xunmeng.pinduoduo.web_url_handler.b.a.m(str2));
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, BaseFragment.EXTRA_KEY_PUSH_URL, str2);
        HashMap hashMap3 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "time_cost", Long.valueOf(SystemClock.elapsedRealtime() - j));
        k(hashMap, hashMap2, hashMap3, str2);
    }

    private static void k(Map<String, String> map, Map<String, String> map2, Map<String, Long> map3, String str) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "cookie_module", "refactor");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Sf\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", map, map2, map3);
        ITracker.PMMReport().customReport(new c.a().q(90513L).l(map).t(com.xunmeng.pinduoduo.web_url_handler.b.a.u(str)).s(com.xunmeng.pinduoduo.web_url_handler.b.a.k(str)).n(map2).o(map3).v());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(String str, String str2) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        e(str, FastJS.getWebViewKernelTypeName(), e.a().e(str, "RequestCookieMonitor#verifyCookie"), str2, elapsedRealtime);
    }

    private static void e(String str, String str2, String str3, String str4, long j) {
        boolean i = i(str);
        int i2 = 1;
        String str5 = com.pushsdk.a.d;
        if (!i) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Q4\u0005\u0007%s", "0", str);
            return;
        }
        String f = com.aimi.android.common.auth.b.f();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Q5\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str2, str, com.aimi.android.common.util.b.e(f), com.aimi.android.hybrid.k.a.b(str3), str4);
        if (TextUtils.isEmpty(str3)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Qx", "0");
            str5 = "fail_type";
        } else {
            if (com.aimi.android.common.auth.b.K()) {
                String h = h(str3);
                if (h == null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Qy", "0");
                    str5 = "fail_type";
                    i2 = 2;
                } else if (TextUtils.equals(h, com.pushsdk.a.d)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075QP", "0");
                    str5 = "fail_type";
                    i2 = 3;
                } else if (!TextUtils.equals(h, f)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Rg", "0");
                    str5 = "fail_type";
                    i2 = 4;
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Rh", "0");
                    str5 = "success_type";
                }
            }
            i2 = 0;
        }
        if (TextUtils.equals(str5, "fail_type")) {
            f(str);
            j(str2, i2, str, str4, j);
        }
    }

    private static void g(String str) {
        String f = com.aimi.android.common.auth.b.f();
        String e = e.a().e(str, "RequestCookieMonitor#compareAndReportCookieAndNative");
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(f) && !TextUtils.isEmpty(e) && e.contains(f)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "correct_type", "correct_success_type");
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "correct_type", "correct_fail_type");
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_url_path", com.xunmeng.pinduoduo.web_url_handler.b.a.m(str));
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, BaseFragment.EXTRA_KEY_PUSH_URL, str);
        k(hashMap, hashMap2, null, str);
    }

    private static boolean i(String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075RW", "0");
            return false;
        }
        String host = r.a(str).getHost();
        if (d && (com.xunmeng.pinduoduo.web_url_handler.c.d(host) || (com.xunmeng.pinduoduo.web_url_handler.a.b.a() && com.xunmeng.pinduoduo.web_url_handler.a.a.a().b(host)))) {
            return true;
        }
        if (TextUtils.isEmpty(host) || !com.xunmeng.pinduoduo.web_url_handler.a.a().h().contains(host)) {
            return false;
        }
        return true;
    }
}
