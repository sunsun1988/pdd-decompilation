package com.xunmeng.pinduoduo.web_util;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.apm.crash.data.ExceptionBean;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;
import com.xunmeng.pinduoduo.fastjs.main.FastJS;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.web.meepo.extension.WebViewVisibleSubscriber;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import meco.logger.MecoShell;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f26169a = com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("mc_web_enable_leak_caton_register_earlier_callback_6430", "false"));
    public static final boolean b = com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("mc_get_web_core_type_api_change_6460", "false"));

    public static com.xunmeng.pinduoduo.apm.leak.a.a e(final Context context) {
        if (!f26169a) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076bd", "0");
            return null;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076bh", "0");
        return new com.xunmeng.pinduoduo.apm.leak.a.a() { // from class: com.xunmeng.pinduoduo.web_util.c.3
            @Override // com.xunmeng.pinduoduo.apm.leak.a.a
            public Map<String, String> b() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076bk", "0");
                return c.g(context);
            }

            @Override // com.xunmeng.pinduoduo.apm.leak.a.a
            public void c(Set<String> set, String str) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076ba", "0");
            }
        };
    }

    public static com.xunmeng.pinduoduo.apm.caton.a.a f(final Context context) {
        if (!f26169a) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076bU", "0");
            return null;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076bY", "0");
        return new com.xunmeng.pinduoduo.apm.caton.a.a() { // from class: com.xunmeng.pinduoduo.web_util.c.4
            @Override // com.xunmeng.pinduoduo.apm.common.b.c
            public Map<String, String> b() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076bD", "0");
                return c.g(context);
            }

            @Override // com.xunmeng.pinduoduo.apm.caton.a.a
            public void c(com.xunmeng.pinduoduo.apm.caton.a aVar) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076bC", "0");
            }

            @Override // com.xunmeng.pinduoduo.apm.common.b.c
            public Map d(Throwable th) {
                return com.xunmeng.pinduoduo.apm.common.b.d.b(this, th);
            }
        };
    }

    public static Map<String, String> g(Context context) {
        HashMap hashMap = new HashMap();
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_forbid_upload_core_not_init_65100", com.xunmeng.pinduoduo.operation.a.a.f18618a) && !FastJS.isFinishInit()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076cy", "0");
            return hashMap;
        }
        if (b) {
            if (TextUtils.equals(FastJS.getWebViewKernelTypeName(), FastJS.WebViewKernelType.MECO.name)) {
                i(hashMap);
            }
        } else if (TextUtils.equals(com.xunmeng.pinduoduo.fastjs.utils.m.f14942a, "MECO")) {
            i(hashMap);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mecoCompInfo", j());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mecoCrashInfo", MecoShell.getInstance().getMecoCrashInfo());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "aliveWebViewCount", String.valueOf(FastJsWebView.e.get()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "webMemReleaseCount", String.valueOf(com.xunmeng.pinduoduo.web.e.b.b().c()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "webMemRecoverCount", String.valueOf(com.xunmeng.pinduoduo.web.e.b.b().d()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "webMemVssValue", String.valueOf(com.xunmeng.pinduoduo.web.e.b.b().e()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "canWriteAppWebViewDir", String.valueOf(com.android.meco.base.utils.d.v(context)));
        hashMap.putAll(FastJS.getCrashReasonMap());
        String lastVisibleH5PageUrl = WebViewVisibleSubscriber.getLastVisibleH5PageUrl();
        if (TextUtils.isEmpty(lastVisibleH5PageUrl)) {
            lastVisibleH5PageUrl = com.xunmeng.pinduoduo.fastjs.utils.f.f14939a;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "lastH5PageUrl", com.xunmeng.pinduoduo.web_url_handler.b.a.l(lastVisibleH5PageUrl));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076cA\u0005\u0007%s", "0", hashMap);
        return hashMap;
    }

    public static Map<String, String> h(Context context) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "browserType", "MECO");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "browserCoreVersion", mecox.c.a.h());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "browserSDKVersion", String.valueOf(mecox.c.a.i()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mecoCompInfo", j());
        String b2 = MMKVCompat.m(MMKVModuleSource.Web, "lastH5PageUrl", true).b("lastVisibleH5PageUrl");
        if (TextUtils.isEmpty(b2)) {
            b2 = MMKVCompat.m(MMKVModuleSource.Web, "lastH5PageUrl", true).b("lastUrl");
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "lastH5PageUrl", com.xunmeng.pinduoduo.web_url_handler.b.a.l(b2));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076d7\u0005\u0007%s", "0", hashMap);
        return hashMap;
    }

    public static com.xunmeng.pinduoduo.apm.b.c c(final Context context) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_web_disable_crash_callback_5290", false)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076aC", "0");
            return null;
        }
        return new com.xunmeng.pinduoduo.apm.b.c() { // from class: com.xunmeng.pinduoduo.web_util.c.1
            @Override // com.xunmeng.pinduoduo.apm.b.c
            public void a(ExceptionBean exceptionBean) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00076aB\u0005\u0007%s", "0", exceptionBean.getExceptionName());
            }

            @Override // com.xunmeng.pinduoduo.apm.common.b.c
            public Map<String, String> b() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076be", "0");
                if (mecox.c.a.k(context)) {
                    return c.h(context);
                }
                return c.g(context);
            }

            @Override // com.xunmeng.pinduoduo.apm.common.b.c
            public Map d(Throwable th) {
                return com.xunmeng.pinduoduo.apm.common.b.d.b(this, th);
            }

            @Override // com.xunmeng.pinduoduo.apm.b.c
            public void c() {
                com.xunmeng.pinduoduo.apm.b.d.a(this);
            }
        };
    }

    public static com.xunmeng.pinduoduo.apm.b.a d(final Context context) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_web_disable_crash_callback_5290", false)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076aC", "0");
            return null;
        }
        return new com.xunmeng.pinduoduo.apm.b.a() { // from class: com.xunmeng.pinduoduo.web_util.c.2
            @Override // com.xunmeng.pinduoduo.apm.common.b.c
            public Map<String, String> b() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076bc", "0");
                return c.g(context);
            }

            @Override // com.xunmeng.pinduoduo.apm.b.a
            public void c(com.xunmeng.pinduoduo.apm.anr.a aVar) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00076bb", "0");
            }

            @Override // com.xunmeng.pinduoduo.apm.common.b.c
            public Map d(Throwable th) {
                return com.xunmeng.pinduoduo.apm.common.b.d.b(this, th);
            }

            @Override // com.xunmeng.pinduoduo.apm.b.a
            public void e() {
                com.xunmeng.pinduoduo.apm.b.b.b(this);
            }
        };
    }

    private static void i(Map<String, String> map) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "browserCoreVersion", MecoShell.getInstance().getMecoCoreVersion());
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "browserSDKVersion", String.valueOf(MecoShell.getInstance().getMecoSDKVersion()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "mecoChromiumVersion", String.valueOf(MecoShell.getInstance().getChromiumVersion()));
    }

    private static String j() {
        Map<String, String> j = mecox.c.a.j();
        if (j != null && j.containsKey("compId") && j.containsKey("vitaVersion")) {
            return com.xunmeng.pinduoduo.aop_defensor.h.h("{\"%s\":\"%s\"}", (String) com.xunmeng.pinduoduo.aop_defensor.l.h(j, "compId"), (String) com.xunmeng.pinduoduo.aop_defensor.l.h(j, "vitaVersion"));
        }
        return com.pushsdk.a.d;
    }
}
