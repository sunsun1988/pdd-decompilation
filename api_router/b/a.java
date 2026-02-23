package com.xunmeng.pinduoduo.api_router.b;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.commonutil.b;
import com.xunmeng.pinduoduo.e.e;
import java.util.Arrays;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static final List<String> h = Arrays.asList("4pn.cn", "y4n.cn", "3p4.cn", "u7x.cn", "4a9.cn", "social.pinduoduo.com", "u.pinduoduo.com");
    private static final List<String> i = Arrays.asList("pinduoduo", "weixinn", "httpssn", "alipaycallback", "pinmarket");

    public static boolean c(Intent intent) {
        Uri data;
        String host;
        String[] k;
        if (intent == null || (data = intent.getData()) == null || !data.isHierarchical()) {
            return false;
        }
        String scheme = data.getScheme();
        if ((l.R("https", scheme) || l.R("http", scheme)) && (host = data.getHost()) != null) {
            for (String str : l.k(".srgnmsrg.com", ",")) {
                if (str != null && host.endsWith(str)) {
                    Logger.logI("Router.BridgeHelper", "hostNoJump: " + host, "0");
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static boolean d(Activity activity) {
        try {
            Uri data = activity.getIntent().getData();
            if (data != null && data.isHierarchical()) {
                return "hw_fuyiping".equalsIgnoreCase(data.getQueryParameter("p_source")) && b.e(data.getQueryParameter("p_splash"), 0) == 1;
            }
        } catch (Exception e) {
            Logger.e("Router.BridgeHelper", e);
        }
        return false;
    }

    public static boolean f(String str) {
        if (!l.R("qngaccv79cv29i", str) && !l.R("pddopen", str) && !l.R("pddopen1", str)) {
            return false;
        }
        return true;
    }

    public static boolean g(String str) {
        return i.contains(str);
    }

    public static boolean a(Activity activity) {
        Intent intent = activity.getIntent();
        if (intent == null) {
            return false;
        }
        String scheme = intent.getScheme();
        if (!f(scheme) && !g(scheme) && !l.R("float-check-permission-done", scheme)) {
            return false;
        }
        return true;
    }

    public static boolean b(Activity activity, boolean z, boolean z2) {
        Intent intent = activity.getIntent();
        if (intent != null) {
            String scheme = intent.getScheme();
            Uri data = intent.getData();
            if (data != null) {
                String uri = data.toString();
                RouterService.getInstance().setLastDeeplink(uri);
                Logger.logI("Router.BridgeHelper", "scheme : " + scheme + " contentUri : " + uri, "0");
                if (c(intent)) {
                    return false;
                }
                if (z2 && e.c("ab_router_bridge_helper_6370", true)) {
                    intent.putExtra("cold_start", true);
                }
                intent.putExtra("from_splash", z);
                return RouterService.getInstance().go(activity, uri, null);
            }
        }
        return false;
    }

    public static Uri e(Activity activity) {
        Intent intent = activity.getIntent();
        if (intent != null) {
            String scheme = intent.getScheme();
            Uri data = intent.getData();
            if (scheme != null && !l.R(scheme, com.pushsdk.a.d) && ((l.S("http", scheme) || l.S("https", scheme)) && data != null && data.getHost() != null && h.contains(data.getHost().toLowerCase()))) {
                return data;
            }
        }
        return null;
    }
}
