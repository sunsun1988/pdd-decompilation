package com.xunmeng.pinduoduo.web.resource;

import android.net.Uri;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.g.b;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private static a c;
    private ResourceSwitchConfig d;
    private Map<String, String> e = new ConcurrentHashMap();

    public static synchronized a a() {
        a aVar;
        synchronized (a.class) {
            if (c == null) {
                c = new a();
            }
            aVar = c;
        }
        return aVar;
    }

    private String g(String str) {
        Map<String, List<String>> hostSwitchMap = this.d.getHostSwitchMap();
        if (hostSwitchMap == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000763F", "0");
            return null;
        } else if (this.e.containsKey(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000763G\u0005\u0007%s\u0005\u0007%s", "0", str, l.h(this.e, str));
            return (String) l.h(this.e, str);
        } else {
            for (String str2 : hostSwitchMap.keySet()) {
                List list = (List) l.h(hostSwitchMap, str2);
                if (list == null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000763I", "0");
                } else {
                    Iterator V = l.V(list);
                    while (V.hasNext()) {
                        String str3 = (String) V.next();
                        l.I(this.e, str3, str2);
                        if (TextUtils.equals(str3, str)) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u000763G\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
                            return str2;
                        }
                    }
                    continue;
                }
            }
            return null;
        }
    }

    private boolean i(String str) {
        List<String> pageList = this.d.getPageList();
        if (pageList == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000764o", "0");
            return false;
        } else if (pageList.contains(".*")) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000764p", "0");
            return true;
        } else {
            Iterator V = l.V(pageList);
            while (V.hasNext()) {
                String str2 = (String) V.next();
                if (b.a(str2, str)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000764q\u0005\u0007%s", "0", str2);
                    return true;
                }
            }
            return false;
        }
    }

    public Uri b(Uri uri, Page page) {
        if (this.d == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000764r", "0");
            h();
        }
        String o = page.o();
        if (TextUtils.isEmpty(o)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000764s", "0");
            return uri;
        }
        if (!page.w().k("IS_NEED_RESOURCE_SWITCH", false)) {
            if (!i(o)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000764t", "0");
                return uri;
            }
            page.w().a("IS_NEED_RESOURCE_SWITCH", true);
        }
        String g = g(uri.getHost());
        if (TextUtils.isEmpty(g)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000764u\u0005\u0007%s", "0", uri.getHost());
            return uri;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000764v\u0005\u0007%s\u0005\u0007%s", "0", uri.toString(), g);
        return com.xunmeng.pinduoduo.web_url_handler.b.a.p(uri, g);
    }

    private a() {
        f();
    }

    private void h() {
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("uno.res_bundle_reuse_domains", com.pushsdk.a.d);
        if (TextUtils.isEmpty(y)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000764m", "0");
            this.d = new ResourceSwitchConfig();
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000764n\u0005\u0007%s", "0", y);
        try {
            this.d = (ResourceSwitchConfig) JSONFormatUtils.fromJson(new JSONObject(y), ResourceSwitchConfig.class);
        } catch (Throwable th) {
            Logger.e("Uno.ResourceSwitchManager", "initSwitchConfig exception", th);
            this.d = new ResourceSwitchConfig();
        }
    }

    private void f() {
        h();
    }
}
