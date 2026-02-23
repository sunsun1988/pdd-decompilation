package com.xunmeng.pinduoduo.router.proxy;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.push.i;
import com.xunmeng.pinduoduo.router.preload.f;
import com.xunmeng.router.IRouter;
import com.xunmeng.router.RouteCallback;
import com.xunmeng.router.RouteResult;
import com.xunmeng.router.Router;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    public boolean a(com.xunmeng.pinduoduo.api_router.interfaces.d dVar) {
        if (dVar == null) {
            return false;
        }
        Context b = dVar.b();
        String a2 = dVar.a();
        if (b != null && !TextUtils.isEmpty(a2)) {
            Uri a3 = r.a(a2);
            String scheme = a3.getScheme();
            String f = f(a3.getPath());
            if (l.R("pddopen1", scheme) && l.R("1", q.a(a3, "_cs_page_type"))) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074HM", "0");
                Router.build("cs_loading").setData(a3).go(b);
                return true;
            } else if (com.xunmeng.pinduoduo.api_router.b.a.f(scheme)) {
                return h(b, a3);
            } else {
                if (com.xunmeng.pinduoduo.api_router.b.a.g(scheme)) {
                    e(f, a2, scheme);
                    return i(b, a3);
                } else if (l.R("float-check-permission-done", scheme)) {
                    return true;
                } else {
                    Uri a4 = r.a(com.xunmeng.pinduoduo.router.utils.b.a(a2));
                    String scheme2 = a4.getScheme();
                    if (c(b, a4)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Im", "0");
                        return true;
                    } else if (l.R("pinduoduo", scheme2) || g(scheme2)) {
                        d(dVar);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean g(String str) {
        if (!l.S("http", str) && !l.S("https", str)) {
            return false;
        }
        return true;
    }

    private boolean i(Context context, Uri uri) {
        ForwardProps url2ForwardProps;
        Map map;
        if (j(context, uri)) {
            Logger.logI("Router.SchemeJumper", "interceptSchemeJumpIfNeeded is intercepted , data is" + uri, "0");
            return false;
        } else if (!(context instanceof Activity)) {
            Logger.logE("Router.SchemeJumper", "parsePddScheme context not activity: " + context, "0");
            return false;
        } else {
            try {
                Intent intent = ((Activity) context).getIntent();
                if (uri != null) {
                    String uri2 = uri.toString();
                    int length = (uri.getScheme() + "://com.xunmeng.pinduoduo/").length();
                    if (length >= uri2.length()) {
                        return false;
                    }
                    String substring = uri2.substring(length);
                    String path = uri.getPath();
                    if (com.xunmeng.pinduoduo.router.utils.a.l() && uri.isHierarchical() && "1".equals(uri.getQueryParameter("pr_no_jump"))) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Jj", "0");
                        RouterService.getInstance().reportDeepLink(uri2, "scheme", m(context));
                        return false;
                    }
                    if (!TextUtils.isEmpty(path) && path.contains("native_forward") && uri.isHierarchical()) {
                        String queryParameter = uri.getQueryParameter("type");
                        url2ForwardProps = new ForwardProps(substring);
                        url2ForwardProps.setType(queryParameter);
                        JSONObject jSONObject = new JSONObject();
                        for (String str : uri.getQueryParameterNames()) {
                            jSONObject.put(str, uri.getQueryParameter(str));
                        }
                        url2ForwardProps.setProps(jSONObject.toString());
                        map = JSONFormatUtils.json2Map(jSONObject);
                    } else {
                        url2ForwardProps = RouterService.getInstance().url2ForwardProps(substring);
                        if (url2ForwardProps == null) {
                            return false;
                        }
                        if (!"web".equals(url2ForwardProps.getType())) {
                            map = com.xunmeng.pinduoduo.basekit.util.r.b(substring);
                        } else {
                            map = null;
                        }
                    }
                    Bundle extras = intent.getExtras();
                    if (extras == null) {
                        extras = new Bundle();
                    }
                    extras.putString("track_boot_url", uri.toString());
                    if (map != null && map.size() > 0) {
                        extras.putSerializable("pdd_extra_channel", (Serializable) map);
                    }
                    extras.putBoolean("from_splash", intent.getBooleanExtra("from_splash", false));
                    if (com.xunmeng.pinduoduo.router.utils.a.N() && intent.getBooleanExtra("cold_start", false)) {
                        extras.putBoolean("cold_start", true);
                    }
                    l(uri, extras);
                    i.h(extras, i.e(intent));
                    HashMap hashMap = new HashMap();
                    boolean equalsIgnoreCase = extras.getString("caller", com.pushsdk.a.d).equalsIgnoreCase("shortcut");
                    if (equalsIgnoreCase) {
                        hashMap.put("refer_page_sn", extras.getString("refer_page_sn", com.pushsdk.a.d));
                        hashMap.put("refer_page_el_sn", extras.getString("refer_page_el_sn", com.pushsdk.a.d));
                        if (com.xunmeng.pinduoduo.router.utils.a.P()) {
                            hashMap.put("android_id", com.xunmeng.pinduoduo.sensitive_api.j.c.p(context, "com.xunmeng.pinduoduo.router.proxy.SchemeJumper"));
                        }
                    }
                    com.xunmeng.pinduoduo.router.a.a(url2ForwardProps, "scheme");
                    RouterService.getInstance().reportDeepLink(uri2, "scheme", m(context));
                    if (!equalsIgnoreCase) {
                        hashMap = null;
                    }
                    com.xunmeng.pinduoduo.router.e.b(context, url2ForwardProps, hashMap, extras);
                    return true;
                }
                return false;
            } catch (Exception e) {
                Logger.e("Router.SchemeJumper", e);
                return false;
            }
        }
    }

    private static void l(Uri uri, Bundle bundle) {
        try {
            String queryParameter = uri.getQueryParameter("p_direct_return");
            if (queryParameter != null) {
                bundle.putInt("p_direct_return", com.xunmeng.pinduoduo.basekit.commonutil.b.e(queryParameter, 1));
            }
        } catch (Exception e) {
            Logger.e("Router.SchemeJumper", e);
        }
    }

    private String m(Context context) {
        if ((context instanceof com.xunmeng.pinduoduo.base.activity.b) && (context instanceof com.xunmeng.pinduoduo.base.activity.a)) {
            return ((com.xunmeng.pinduoduo.base.activity.b) context).getSourceApplication();
        }
        return com.pushsdk.a.d;
    }

    private boolean c(Context context, Uri uri) {
        String configuration;
        boolean z;
        if (uri.isHierarchical() && com.xunmeng.pinduoduo.router.utils.a.I()) {
            String a2 = q.a(uri, "pr_open_url");
            String host = uri.getHost();
            if (!TextUtils.isEmpty(a2) && host != null && (configuration = Configuration.getInstance().getConfiguration("router.open_url_host_list", com.pushsdk.a.d)) != null && l.m(configuration) > 0) {
                String[] k = l.k(configuration, ",");
                int length = k.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        String str = k[i];
                        if (str != null && l.m(str) > 0 && host.endsWith(str)) {
                            z = true;
                            break;
                        }
                        i++;
                    } else {
                        z = false;
                        break;
                    }
                }
                if (z) {
                    Intent intent = new Intent("android.intent.action.VIEW", r.a(a2));
                    if (!(context instanceof Activity)) {
                        intent.setFlags(268435456);
                    }
                    try {
                        com.xunmeng.pinduoduo.sa.aop.b.a(context, intent, "com.xunmeng.pinduoduo.router.proxy.d_2#a");
                        return true;
                    } catch (Throwable th) {
                        Logger.e("Router.SchemeJumper", th);
                    }
                }
            }
        }
        return false;
    }

    private void d(com.xunmeng.pinduoduo.api_router.interfaces.d dVar) {
        Fragment j;
        Map<String, String> c;
        ForwardProps forwardProps = RouterService.getInstance().getForwardProps(dVar.a(), dVar.h());
        if (forwardProps == null) {
            return;
        }
        if (dVar.p()) {
            forwardProps.setType("web");
        }
        if (dVar.o() && !com.aimi.android.common.auth.b.K()) {
            Context b = dVar.b();
            if (b != null) {
                Fragment d = dVar.d();
                if ((d instanceof com.aimi.android.common.interfaces.c) && com.xunmeng.pinduoduo.router.utils.a.t()) {
                    c = ((com.aimi.android.common.interfaces.c) d).getPageContext();
                    Map<String, String> c2 = dVar.c();
                    if (c2 != null) {
                        for (Map.Entry<String, String> entry : c2.entrySet()) {
                            if (!c.containsKey(entry.getKey())) {
                                l.I(c, entry.getKey(), entry.getValue());
                            }
                        }
                    }
                } else {
                    c = dVar.c();
                    if (c == null) {
                        c = new HashMap<>();
                    }
                }
                com.xunmeng.pinduoduo.api_login.b.a.a().b().j(b, forwardProps, c);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Io", "0");
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ip", "0");
            return;
        }
        String d2 = com.xunmeng.pinduoduo.api_router.interfaces.c.d(forwardProps);
        IRouter build = Router.build(d2);
        if (l.R("MainFrameActivity", d2)) {
            build.addFlags(603979776);
        }
        com.xunmeng.pinduoduo.router.a.e(forwardProps);
        Bundle bundle = new Bundle();
        bundle.putSerializable(BaseFragment.EXTRA_KEY_PROPS, forwardProps);
        Context b2 = dVar.b();
        if (b2 == null) {
            return;
        }
        Bundle q = dVar.q();
        if (com.xunmeng.pinduoduo.router.utils.a.Q() && q != null) {
            build.activityOptionsBundle(q);
        }
        Map<String, String> c3 = dVar.c();
        boolean z = b2 instanceof com.aimi.android.common.interfaces.c;
        if (z) {
            Map<String, String> map = null;
            Fragment d3 = dVar.d();
            if ((d3 instanceof com.aimi.android.common.interfaces.c) && com.xunmeng.pinduoduo.router.utils.a.t()) {
                map = ((com.aimi.android.common.interfaces.c) d3).getPageContext();
            }
            if (map == null) {
                map = new HashMap<>(((com.aimi.android.common.interfaces.c) b2).getPageContext());
            }
            Map<String, String> e = dVar.e();
            if (e != null) {
                for (Map.Entry<String, String> entry2 : e.entrySet()) {
                    if (entry2 != null) {
                        String key = entry2.getKey();
                        if (!TextUtils.isEmpty(key) && (com.xunmeng.pinduoduo.router.utils.a.y() || !map.containsKey(key))) {
                            if (!key.startsWith("refer_")) {
                                key = "refer_" + key;
                            }
                            l.I(map, key, entry2.getValue());
                        }
                    }
                }
            } else if (c3 != null) {
                for (Map.Entry<String, String> entry3 : c3.entrySet()) {
                    if (!map.containsKey(entry3.getKey())) {
                        l.I(map, entry3.getKey(), entry3.getValue());
                    }
                }
            }
            c3 = map;
        }
        bundle.putSerializable(BaseFragment.EXTRA_KEY_REFERER, (Serializable) c3);
        if (z) {
            HashMap hashMap = new HashMap(4);
            Map<String, String> passThroughContext = ((com.aimi.android.common.interfaces.c) b2).getPassThroughContext();
            if (passThroughContext != null) {
                hashMap.putAll(passThroughContext);
            }
            Map<String, String> f = dVar.f();
            if (f != null) {
                hashMap.putAll(f);
            }
            if (!hashMap.isEmpty()) {
                bundle.putSerializable("_x_", hashMap);
            }
        }
        f.a().b(bundle);
        build.with(bundle);
        int k = dVar.k();
        if (k != 0) {
            build.addFlags(k);
        }
        int l = dVar.l();
        int m = dVar.m();
        if (l >= 0 && m >= 0) {
            build.anim(l, m);
        }
        Bundle i = dVar.i();
        if (i != null) {
            build.with(i);
        }
        final RouterService.b n = dVar.n();
        if (n != null) {
            build.callback(new RouteCallback() { // from class: com.xunmeng.pinduoduo.router.proxy.SchemeJumper$1
                @Override // com.xunmeng.router.RouteCallback
                public void callback(RouteResult routeResult, Uri uri, String str) {
                    Logger.logI("Router.SchemeJumper", "router callback " + str, "0");
                    RouterService.b bVar = n;
                    if (routeResult == null) {
                        routeResult = RouteResult.FAILED;
                    }
                    bVar.c(routeResult);
                }
            });
        }
        RouterService.a z2 = dVar.z();
        if (z2 != null) {
            build.requestCode(0);
            j = HolderFragment.a(b2, z2);
        } else {
            build.requestCode(dVar.g());
            j = dVar.j();
        }
        if (j != null) {
            build.go(j);
        } else {
            build.go(b2);
        }
    }

    private static void e(String str, String str2, String str3) {
        if (AbTest.instance().isFlowControl("ab_router_jump_path_track_5890", false) && str != null) {
            Logger.logE("Router.SchemeJumper", "path inValid: " + str + str2, "0");
            HashMap hashMap = new HashMap();
            l.K(hashMap, "last_page", com.xunmeng.pinduoduo.api_router.a.a.j());
            l.K(hashMap, "commit_id", com.aimi.android.common.build.a.o);
            l.K(hashMap, BaseFragment.EXTRA_KEY_PUSH_URL, str2);
            l.K(hashMap, "invalid_name", str);
            l.K(hashMap, "source_app", RouterService.getInstance().getSourceApplication());
            l.K(hashMap, "scheme", str3);
            ITracker.error().e(30509).d(3).f("path invalid").g(hashMap).l();
        }
    }

    private static String f(String str) {
        if (AbTest.instance().isFlowControl("ab_router_jump_path_valid_5930", false)) {
            return null;
        }
        if (str != null && l.m(str) != 0) {
            if (str.startsWith("/")) {
                str = com.xunmeng.pinduoduo.aop_defensor.i.a(str, 1);
            }
            if (!str.endsWith(".html") && !str.contains("native_forward")) {
                return "path not end with .html: ";
            }
            if (str.startsWith("http://") || str.startsWith("https://") || !str.contains(":")) {
                return null;
            }
            return "path has colon: ";
        }
        return "path empty: ";
    }

    private boolean h(Context context, Uri uri) {
        if (j(context, uri)) {
            Logger.logI("Router.SchemeJumper", "interceptSchemeJumpIfNeeded is intercepted, data is " + uri, "0");
            return false;
        } else if (!(context instanceof Activity)) {
            Logger.logE("Router.SchemeJumper", "context not activity: " + context, "0");
            return false;
        } else if (uri != null && uri.isHierarchical()) {
            Intent intent = ((Activity) context).getIntent();
            String a2 = q.a(uri, "h5Url");
            if (TextUtils.isEmpty(a2)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074IW", "0");
                return false;
            }
            String f = f(r.a(a2).getPath());
            if (!TextUtils.isEmpty(f)) {
                Logger.logE("Router.SchemeJumper", "#handlePddOpen: param path inValid: " + a2, "0");
                e(f, uri.toString(), uri.getScheme());
            }
            ForwardProps url2ForwardProps = RouterService.getInstance().url2ForwardProps(a2);
            Bundle bundle = new Bundle();
            bundle.putString("track_boot_url", uri.toString());
            bundle.putBoolean("from_splash", j.a(intent, "from_splash", false));
            if (com.xunmeng.pinduoduo.router.utils.a.N() && j.a(intent, "cold_start", false)) {
                bundle.putBoolean("cold_start", true);
            }
            i.h(bundle, i.e(intent));
            com.xunmeng.pinduoduo.router.a.a(url2ForwardProps, "scheme");
            RouterService.getInstance().reportDeepLink(a2, "scheme", m(context));
            com.xunmeng.pinduoduo.router.e.b(context, url2ForwardProps, null, bundle);
            com.xunmeng.pinduoduo.router.k.b.m(uri, ((BaseActivity) context).getSourceApplication());
            return true;
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074IU", "0");
            return false;
        }
    }

    private boolean j(Context context, Uri uri) {
        boolean z = false;
        if (!com.xunmeng.pinduoduo.router.utils.a.Y()) {
            return false;
        }
        if (!k()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Jp", "0");
            return false;
        }
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (!queryParameterNames.contains("_p_launch_to_mrkpopup") && !queryParameterNames.contains("launch_to_mrkpopup")) {
            if (queryParameterNames.contains("h5Url")) {
                Set<String> queryParameterNames2 = r.a(q.a(uri, "h5Url")).getQueryParameterNames();
                z = (queryParameterNames2.contains("_p_launch_to_mrkpopup") || queryParameterNames2.contains("launch_to_mrkpopup")) ? true : true;
                if (z) {
                    RouterService.getInstance().setLastDeeplinkInterceptId();
                }
            }
            return z;
        }
        RouterService.getInstance().setLastDeeplinkInterceptId();
        return true;
    }

    private boolean k() {
        List<PageStack> b = com.xunmeng.pinduoduo.api_router.a.a.b();
        if (com.xunmeng.pinduoduo.fastjs.utils.b.a(b)) {
            return true;
        }
        PageStack pageStack = null;
        if (TextUtils.isEmpty(((PageStack) l.y(b, l.u(b) - 1)).getPageSn())) {
            if (l.u(b) - 2 >= 0) {
                pageStack = (PageStack) l.y(b, l.u(b) - 2);
            }
        } else {
            pageStack = (PageStack) l.y(b, l.u(b) - 1);
        }
        if (pageStack == null) {
            return false;
        }
        return l.R("10002", pageStack.getPageSn());
    }

    public boolean b(Context context, String str, Map<String, String> map) {
        return RouterService.getInstance().builder(context, str).t(map).r();
    }
}
