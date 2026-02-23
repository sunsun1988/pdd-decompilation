package com.xunmeng.pinduoduo.web.d;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.arch.config.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f25949a;

    private static boolean e(String str) {
        if (str.indexOf("PDDAccessToken=") != com.xunmeng.pinduoduo.aop_defensor.l.o(str, "PDDAccessToken=")) {
            return true;
        }
        return false;
    }

    private static void f(String str) {
        List<String> g = g(new d().f());
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Rs\u0005\u0007%d", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(g)));
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(g);
        while (V.hasNext()) {
            e.a().f(str, (String) V.next(), "CookieUtil#removeUserInfoCookie");
        }
    }

    private static List<String> g(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            String g = d.g((String) V.next());
            arrayList.add(g + ";expires=Thu, 01 Jan 1970 00:00:00 GMT");
        }
        return arrayList;
    }

    private static void h(String str) {
        List<String> f = new d().f();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075S2\u0005\u0007%d", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(f)));
        String host = r.a(str).getHost();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(f);
        while (V.hasNext()) {
            e.a().f(host, (String) V.next(), "CookieUtil#resetUserInfoCookie");
        }
    }

    private static String i(String str) {
        String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(str, "; ");
        int length = k.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            String[] k2 = com.xunmeng.pinduoduo.aop_defensor.l.k(k[i], "=");
            if (TextUtils.equals(k2[0], "pdd_user_id")) {
                if (k2.length == 2) {
                    return k2[1];
                }
            } else {
                i++;
            }
        }
        return com.pushsdk.a.d;
    }

    static {
        boolean z;
        if (!com.xunmeng.pinduoduo.bridge.a.k() && !com.xunmeng.pinduoduo.operation.a.a.f18618a && !com.xunmeng.pinduoduo.aop_defensor.h.g(m.j().y("enable_http_only", "false"))) {
            z = false;
        } else {
            z = true;
        }
        f25949a = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075P7", "0");
        } else if (!com.xunmeng.pinduoduo.meepo.core.g.b.d(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075PS", "0");
        } else {
            String host = r.a(str).getHost();
            List<String> h = com.xunmeng.pinduoduo.web_url_handler.a.a().h();
            if (!TextUtils.isEmpty(host) && h != null && h.contains(host)) {
                String e = e.a().e(str, "CookieUtil#checkErrorCookie");
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075PY\u0005\u0007%s\u0005\u0007%s", "0", str, com.aimi.android.hybrid.k.a.b(e));
                if (!TextUtils.isEmpty(e) && e.contains("PDDAccessToken=") && e(e)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075QF", "0");
                    f(str);
                    h(str);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075QG\u0005\u0007%s", "0", e.a().e(str, "CookieUtil#checkErrorCookie"));
                    return;
                }
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075PT", "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(String str, String str2) {
        String host = r.a(str).getHost();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075QK\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        g.a().b(host, str2, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean d() {
        String e = e.a().e("m.pinduoduo.net", "CookieCheckUtil#checkNeedRemoveCookie");
        if (TextUtils.isEmpty(e)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Rm", "0");
            return false;
        } else if (!TextUtils.equals(com.aimi.android.common.auth.b.g(), i(e))) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Rn", "0");
            return true;
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ro", "0");
            return false;
        }
    }
}
