package com.xunmeng.pinduoduo.fastjs.precreate;

import android.text.TextUtils;
import com.android.efix.e;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f14933a;
    public static final boolean b = com.xunmeng.pinduoduo.apollo.a.l().s("ab_enable_meco_pre_create_5580", true);
    public static final boolean c = com.xunmeng.pinduoduo.apollo.a.l().s("ab_enable_pre_create_web_view_6340", false);
    public static WebViewPreCreateConfig d;
    private static volatile c h;

    public static c e() {
        e c2 = com.android.efix.d.c(new Object[0], null, f14933a, true, 6139);
        if (c2.f1422a) {
            return (c) c2.b;
        }
        if (h == null) {
            synchronized (c.class) {
                if (h == null) {
                    h = new c();
                }
            }
        }
        return h;
    }

    public void f() {
        if (com.android.efix.d.c(new Object[0], this, f14933a, false, 6143).f1422a) {
            return;
        }
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("web.web_view_pre_create_config", null);
        if (y == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073qV", "0");
            return;
        }
        g((WebViewPreCreateConfig) JSONFormatUtils.fromJson(y, WebViewPreCreateConfig.class));
        com.xunmeng.pinduoduo.apollo.a.l().v("web.web_view_pre_create_config", true, new com.xunmeng.pinduoduo.arch.config.e() { // from class: com.xunmeng.pinduoduo.fastjs.precreate.c.1
            @Override // com.xunmeng.pinduoduo.arch.config.e
            public void a(String str, String str2, String str3) {
                if (TextUtils.equals("web.web_view_pre_create_config", str)) {
                    Logger.logI("FastJs.refactor.WebViewPreCreateConfigManager", "key : " + str + ", pre : " + str2 + " cur : " + str3, "0");
                    c.this.g((WebViewPreCreateConfig) JSONFormatUtils.fromJson(str3, WebViewPreCreateConfig.class));
                }
            }
        });
    }

    public void g(WebViewPreCreateConfig webViewPreCreateConfig) {
        if (com.android.efix.d.c(new Object[]{webViewPreCreateConfig}, this, f14933a, false, 6148).f1422a) {
            return;
        }
        Logger.logI("FastJs.refactor.WebViewPreCreateConfigManager", "PreCreateWebViewRefactor setPreCreateConfig : " + webViewPreCreateConfig, "0");
        WebViewPreCreateConfig webViewPreCreateConfig2 = d;
        if (webViewPreCreateConfig2 != null && webViewPreCreateConfig2.enable && (webViewPreCreateConfig == null || !webViewPreCreateConfig.enable)) {
            a.d();
        }
        d = webViewPreCreateConfig;
    }
}
