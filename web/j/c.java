package com.xunmeng.pinduoduo.web.j;

import android.os.Build;
import android.text.TextUtils;
import android.webkit.URLUtil;
import android.webkit.WebResourceRequest;
import com.aimi.android.common.http.downgrade.NetworkDowngradeManager;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.commonutil.VersionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private static final Map<String, Pattern> k = new HashMap();

    public static String a(String str) {
        String str2;
        String str3;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075Se\u0005\u0007%s", "0", str);
        n(str);
        if (TextUtils.isEmpty(str)) {
            str = "index.html";
        } else if (!URLUtil.isHttpUrl(str) && !URLUtil.isHttpsUrl(str) && !str.startsWith("file:///android_asset")) {
            if (!str.contains("pr_remote=1") && !str.contains("pr_skip_comp=1")) {
                if (str.startsWith("amcomponent")) {
                    if (e(str)) {
                        com.xunmeng.pinduoduo.web_util.i.e("Hit force_remote_config: " + str);
                        str = b(f(str));
                    }
                } else if (e(str)) {
                    str = b(f(str));
                } else {
                    if (NewAppConfig.debuggable()) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("amcomponent://");
                        if (com.xunmeng.pinduoduo.bridge.a.k()) {
                            str3 = "com.xunmeng.hutaojie";
                        } else {
                            str3 = "com.xunmeng.pinduoduo";
                        }
                        sb.append(str3);
                        str2 = sb.toString();
                    } else {
                        str2 = "amcomponent://com.xunmeng.pinduoduo";
                    }
                    String uri = com.xunmeng.pinduoduo.aop_defensor.r.a(str2).buildUpon().encodedPath(str).build().toString();
                    String r = r(uri);
                    PLog.logI("Web.UrlHelper", "processUrl  subParamsUrl " + r, "0");
                    if (!l(r) && !m(r)) {
                        str = b(c(str));
                        PLog.logI("Web.UrlHelper", "processUrl and use remote address:  " + str, "0");
                    } else {
                        PLog.logI("Web.UrlHelper", "processUrl webUrlInner " + uri, "0");
                        str = uri;
                    }
                }
            } else {
                str = b(c(str));
            }
        } else {
            str = b(str);
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075SB\u0005\u0007%s", "0", str);
        String o = o(str);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075SC\u0005\u0007%s", "0", o);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075SQ\u0005\u0007%s", "0", o);
        String e = com.xunmeng.pinduoduo.web_url_handler.a.a().e(o);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075Ti\u0005\u0007%s", "0", e);
        return e;
    }

    public static String c(String str) {
        int indexOf;
        if (str.startsWith("/")) {
            str = com.xunmeng.pinduoduo.aop_defensor.i.a(str, 1);
        }
        if (str.startsWith("amcomponent://") && (indexOf = str.indexOf("/", com.xunmeng.pinduoduo.aop_defensor.l.m("amcomponent://")) + 1) > 0) {
            str = com.xunmeng.pinduoduo.aop_defensor.i.a(str, indexOf);
        }
        String p = p(str, "pr_domain");
        if (!TextUtils.isEmpty(p)) {
            if (p.endsWith("/")) {
                return p + str;
            }
            return p + "/" + str;
        }
        return d() + str;
    }

    public static String d() {
        return com.xunmeng.pinduoduo.web_url_handler.a.a().g() + '/';
    }

    public static boolean i(WebResourceRequest webResourceRequest, String str) {
        if (Build.VERSION.SDK_INT >= 24) {
            return webResourceRequest.isRedirect();
        }
        return TextUtils.equals(webResourceRequest.getUrl().toString(), str);
    }

    private static String r(String str) {
        int indexOf = str.indexOf("?");
        int indexOf2 = str.indexOf("#");
        int indexOf3 = str.indexOf("!");
        if (indexOf > 0) {
            return com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, indexOf);
        }
        if (indexOf2 > 0) {
            return com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, indexOf2);
        }
        if (indexOf3 > 0) {
            return com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, indexOf3);
        }
        return str;
    }

    public static String b(String str) {
        if (!NewAppConfig.c() && !TextUtils.isEmpty(str) && com.aimi.android.common.http.policy.a.b().g()) {
            if (com.xunmeng.pinduoduo.aop_defensor.p.g(com.xunmeng.pinduoduo.bridge.a.x("network_test.force_all_http"))) {
                return str;
            }
            if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_web_allow_http_5180", false)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075TQ", "0");
                return str;
            } else if (!URLUtil.isHttpUrl(str)) {
                return str;
            } else {
                String y = com.xunmeng.pinduoduo.apollo.a.l().y("test.https_host_regex", com.pushsdk.a.d);
                boolean z = true;
                if (!TextUtils.isEmpty(y)) {
                    Map<String, Pattern> map = k;
                    Pattern pattern = (Pattern) com.xunmeng.pinduoduo.aop_defensor.l.h(map, y);
                    if (pattern == null) {
                        pattern = Pattern.compile(y);
                        com.xunmeng.pinduoduo.aop_defensor.l.I(map, y, pattern);
                    }
                    z = pattern.matcher(str).matches();
                }
                if (z) {
                    return str.replace("http:", "https:");
                }
                return str;
            }
        }
        return str;
    }

    public static boolean e(String str) {
        String path = com.xunmeng.pinduoduo.aop_defensor.r.a(str).getPath();
        if (!TextUtils.isEmpty(path) && path.startsWith("/")) {
            path = com.xunmeng.pinduoduo.aop_defensor.i.a(path, 1);
        }
        PLog.logI("Web.UrlHelper", "path " + path, "0");
        return q(path);
    }

    public static String f(String str) {
        StringBuilder sb;
        if (!TextUtils.isEmpty(str)) {
            String d = d();
            if (str.startsWith("amcomponent")) {
                String g = com.xunmeng.pinduoduo.fastjs.api.a.b(str).g();
                if (!TextUtils.isEmpty(g) && g.startsWith("/")) {
                    g = com.xunmeng.pinduoduo.aop_defensor.i.a(g, 1);
                }
                return d + g;
            } else if (!URLUtil.isHttpUrl(str) && !URLUtil.isHttpsUrl(str)) {
                if (str.startsWith("/")) {
                    sb = new StringBuilder();
                    sb.append(d);
                    str = com.xunmeng.pinduoduo.aop_defensor.i.a(str, 1);
                } else {
                    sb = new StringBuilder();
                    sb.append(d);
                }
                sb.append(str);
                return sb.toString();
            } else {
                return str;
            }
        }
        return str;
    }

    public static boolean g(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!URLUtil.isHttpUrl(str) && !URLUtil.isHttpsUrl(str)) {
            return false;
        }
        return true;
    }

    public static boolean h(String str) {
        if (!URLUtil.isValidUrl(str) && (TextUtils.isEmpty(str) || !str.startsWith("amcomponent://"))) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean j(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            String scheme = com.xunmeng.pinduoduo.aop_defensor.r.a(str).getScheme();
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(scheme)) {
                sb.append(scheme);
                sb.append("://");
            }
            while (str2.startsWith("/")) {
                str2 = str2.replaceFirst("/", com.pushsdk.a.d);
            }
            com.xunmeng.pinduoduo.r.b.c cVar = com.xunmeng.pinduoduo.r.b.c.f19687a;
            sb.append(str2);
            String r = cVar.r(sb.toString());
            if (TextUtils.isEmpty(r)) {
                r = com.xunmeng.pinduoduo.r.b.c.f19687a.n(str2);
            }
            boolean z = !TextUtils.isEmpty(r);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075U2\u0005\u0007%s\u0005\u0007%s", "0", str2, Boolean.valueOf(z));
            if (!z && str.startsWith("amcomponent://")) {
                com.xunmeng.pinduoduo.web_util.i.e("CheckingDowngrade, AM url not in comp: " + str);
            }
            return z;
        }
        if (str.startsWith("amcomponent://")) {
            com.xunmeng.pinduoduo.web_util.i.e("CheckingDowngrade, AM path is empty: " + str);
        }
        return false;
    }

    private static boolean l(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.contains("/../")) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075Tj\u0005\u0007%s", "0", str);
            return false;
        }
        String b = com.aimi.android.a.a.b(com.xunmeng.pinduoduo.aop_defensor.r.a(str));
        boolean o = com.xunmeng.pinduoduo.r.b.c.f19687a.o(b);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075Tu\u0005\u0007%b\u0005\u0007%s", "0", Boolean.valueOf(o), b);
        return o;
    }

    private static boolean m(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.contains("/../")) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075Tv\u0005\u0007%s", "0", str);
            return false;
        }
        return !TextUtils.isEmpty(com.aimi.android.a.a.f(str));
    }

    private static void n(String str) {
        if (!TextUtils.isEmpty(str) && str.startsWith("//") && com.xunmeng.pinduoduo.web.aa.a()) {
            com.xunmeng.pinduoduo.common.track.a.a().c(NewBaseApplication.getContext()).i(str).e(30100).d(15).l();
        }
    }

    private static String o(final String str) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_uno_url_downgrade_4830", true)) {
            String s = NetworkDowngradeManager.e().s(str, new com.aimi.android.common.http.downgrade.b(str) { // from class: com.xunmeng.pinduoduo.web.j.d
                private final String b;

                @Override // com.aimi.android.common.http.downgrade.b
                public boolean a(String str2) {
                    return c.j(this.b, str2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = str;
                }
            });
            if (!TextUtils.isEmpty(s)) {
                return s;
            }
        }
        return str;
    }

    private static String p(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return (String) com.xunmeng.pinduoduo.aop_defensor.l.h(com.xunmeng.pinduoduo.basekit.util.r.b(str), str2);
        }
        return com.pushsdk.a.d;
    }

    private static boolean q(String str) {
        List fromJson2List;
        if (TextUtils.isEmpty(str) || (fromJson2List = JSONFormatUtils.fromJson2List(com.xunmeng.pinduoduo.apollo.a.l().y("web.force_remote_config", com.pushsdk.a.d), com.xunmeng.pinduoduo.web_entity.b.class)) == null || com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List) <= 0) {
            return false;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(fromJson2List);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.web_entity.b bVar = (com.xunmeng.pinduoduo.web_entity.b) V.next();
            if (bVar != null && com.xunmeng.pinduoduo.aop_defensor.l.R(str, bVar.d())) {
                if (VersionUtils.getVersionCode(NewBaseApplication.getContext()) < bVar.f()) {
                    return false;
                }
                String e = bVar.e();
                if (!TextUtils.isEmpty(e) && !com.xunmeng.pinduoduo.apollo.a.l().s(e, false)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }
}
