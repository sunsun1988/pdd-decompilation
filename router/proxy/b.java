package com.xunmeng.pinduoduo.router.proxy;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.aimi.android.common.entity.ForwardProps;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.commonutil.VersionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.router.ForwardMapping;
import com.xunmeng.pinduoduo.router.utils.LegoRouterHelper;
import com.xunmeng.router.AptHub;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private final List<ForwardMapping> c = new CopyOnWriteArrayList();

    private void e(List<ForwardMapping> list) {
        this.c.clear();
        if (list != null && l.u(list) > 0) {
            this.c.addAll(list);
        }
    }

    private Uri h(Uri uri, String str, String str2, ForwardProps forwardProps) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str3 : uri.getQueryParameterNames()) {
            l.I(linkedHashMap, str3, q.a(uri, str3));
        }
        Uri a2 = r.a(com.xunmeng.pinduoduo.router.utils.b.a(str));
        for (String str4 : a2.getQueryParameterNames()) {
            l.I(linkedHashMap, str4, q.a(a2, str4));
        }
        Uri.Builder path = new Uri.Builder().path(str2);
        for (String str5 : linkedHashMap.keySet()) {
            path.appendQueryParameter(str5, (String) l.h(linkedHashMap, str5));
        }
        Uri build = path.build();
        forwardProps.setUrl(build.toString());
        forwardProps.setProps(l(build).toString());
        return build;
    }

    private String k(Uri uri, String str, String str2, ForwardProps forwardProps) {
        String a2 = q.a(uri, "lego_minversion");
        if (!TextUtils.isEmpty(a2) && !VersionUtils.needUpgrade(NewBaseApplication.getContext(), a2)) {
            String a3 = LegoRouterHelper.a(str2, q.a(uri, "lego_type"), uri.getQuery());
            if (l.R("pdd_spike", a3) || l.R("lego_container", a3) || l.R("pdd_lego_v3_container", a3) || l.R("lego_template_popup", a3)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074If", "0");
                HashMap hashMap = new HashMap();
                l.K(hashMap, "forward", forwardProps.toString());
                l.K(hashMap, "type", a3);
                l.K(hashMap, "is_lite", String.valueOf(com.aimi.android.common.build.a.q));
                l.K(hashMap, "commit_id", com.aimi.android.common.build.a.o);
                l.K(hashMap, "last_page", com.xunmeng.pinduoduo.api_router.a.a.a().o());
                l.K(hashMap, "stack_trace", Log.getStackTraceString(new Throwable()));
                ITracker.error().e(30509).b(true).d(56400).f("lego type delete error").g(hashMap).l();
                forwardProps.setUrl("index.html");
                forwardProps.setProps("{\"url\":\"index.html\"}");
                a3 = "home";
            }
            String str3 = a3;
            Logger.logI("Router.ForwardService", forwardProps.getUrl() + " hit lego " + str3, "0");
            return str3;
        }
        return str;
    }

    private static JSONObject l(Uri uri) {
        Set<String> queryParameterNames;
        JSONObject jSONObject = new JSONObject();
        if (uri != null && (queryParameterNames = uri.getQueryParameterNames()) != null && queryParameterNames.size() > 0) {
            try {
                for (String str : queryParameterNames) {
                    jSONObject.put(str, q.a(uri, str));
                }
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        if (NewAppConfig.debuggable() && jSONObject.keys().hasNext()) {
            try {
                Logger.logD("Router.ForwardService", jSONObject.toString(4), "0");
            } catch (JSONException e2) {
                ThrowableExtension.printStackTrace(e2);
            }
        }
        return jSONObject;
    }

    public ForwardProps b(String str) {
        ForwardProps forwardProps;
        String str2;
        boolean z;
        boolean z2;
        String ab;
        if (!TextUtils.isEmpty(str)) {
            Pair<String, String> d = com.xunmeng.pinduoduo.router.f.a.b.b().d(str);
            String str3 = (String) d.first;
            String str4 = (String) d.second;
            if (str4 == null) {
                str2 = "web";
            } else {
                str2 = str4;
            }
            Uri a2 = r.a(com.xunmeng.pinduoduo.router.utils.b.a(str3));
            if ((com.xunmeng.pinduoduo.api_router.interfaces.c.a(str3, "http://") || com.xunmeng.pinduoduo.api_router.interfaces.c.a(str3, "https://") || str3.startsWith("amcomponent")) && !g(a2)) {
                forwardProps = new ForwardProps(str3);
                forwardProps.setType(str2);
            } else {
                ForwardProps forwardProps2 = new ForwardProps(str3);
                forwardProps2.setType(str2);
                try {
                    if (!TextUtils.isEmpty(a2.getQuery())) {
                        z2 = true;
                        if (!"1".equals(a2.getQueryParameter("pr_remote")) && !"1".equals(a2.getQueryParameter("force_use_web_bundle"))) {
                            if ("1".equals(a2.getQueryParameter("pr_skip_native"))) {
                                z = true;
                            } else {
                                z = false;
                            }
                            z2 = false;
                            Logger.logI("Router.ForwardService", str3 + " forceWeb " + z2 + " skipNative " + z, "0");
                            forwardProps2.setProps(l(a2).toString());
                        }
                        z = false;
                        Logger.logI("Router.ForwardService", str3 + " forceWeb " + z2 + " skipNative " + z, "0");
                        forwardProps2.setProps(l(a2).toString());
                    } else {
                        z = false;
                        z2 = false;
                    }
                    String j = j(a2);
                    if (!z2 && !TextUtils.isEmpty(j)) {
                        if (!z && str4 == null) {
                            String i = i(str2, j);
                            if ("web".equals(i)) {
                                List<ForwardMapping> d2 = d();
                                if (d2.size() > 0) {
                                    for (ForwardMapping forwardMapping : d2) {
                                        if (j.startsWith(forwardMapping.getUrl()) && ((ab = forwardMapping.getAb()) == null || AbTest.instance().isFlowControl(ab, false))) {
                                            Logger.logI("Router.ForwardService", "进入 base.forward_mapping 配置反查 path: " + j, "0");
                                            String replaceUrl = forwardMapping.getReplaceUrl();
                                            if (!TextUtils.isEmpty(replaceUrl)) {
                                                a2 = h(a2, replaceUrl, j, forwardProps2);
                                                if (!TextUtils.isEmpty(forwardMapping.getType())) {
                                                    i = forwardMapping.getType();
                                                }
                                            } else {
                                                i = forwardMapping.getType();
                                            }
                                            Logger.logI("Router.ForwardService", j + " hit ForwardMapping " + i, "0");
                                        }
                                    }
                                }
                            }
                            str2 = i;
                        }
                        if ("web".equals(str2)) {
                            str2 = k(a2, str2, j, forwardProps2);
                        }
                    }
                    forwardProps2.setType(str2);
                } catch (Exception e) {
                    Logger.logE("Router.ForwardService", forwardProps2.getUrl() + l.s(e), "0");
                }
                forwardProps = forwardProps2;
            }
        } else {
            forwardProps = null;
        }
        Logger.logI("Router.ForwardService", "props: " + forwardProps, "0");
        return forwardProps;
    }

    public b() {
        a(Configuration.getInstance().getConfiguration("base.forward_mapping", "[{\"type\":\"login\",\"url\":\"native_login.html\",\"minVersion\":\"5.23.0\"}]"));
        Configuration.getInstance().registerListener("base.forward_mapping", new com.xunmeng.core.config.d() { // from class: com.xunmeng.pinduoduo.router.proxy.b.1
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                b.this.a(str3);
                Logger.logI("Router.ForwardService", "forward_mapping config changed " + str3, "0");
            }
        });
    }

    private static boolean f(String str) {
        String versionName = VersionUtils.getVersionName(NewBaseApplication.getContext());
        if (!TextUtils.isEmpty(str) && !l.R(str, versionName) && !VersionUtils.versionCompare(str, versionName)) {
            return false;
        }
        return true;
    }

    private boolean g(Uri uri) {
        boolean z;
        if (uri.isHierarchical() && l.R("1", q.a(uri, "pr_force_native"))) {
            z = true;
        } else {
            z = false;
        }
        String host = uri.getHost();
        if (z && !TextUtils.isEmpty(host)) {
            Iterator V = l.V(com.xunmeng.pinduoduo.web_url_handler.a.a().h());
            while (V.hasNext()) {
                String str = (String) V.next();
                if (!TextUtils.isEmpty(str) && host.endsWith(str)) {
                    return true;
                }
            }
            Logger.logI("Router.ForwardService", host + " not contains in SyncCookieDomainList", "0");
        }
        return false;
    }

    private String i(String str, String str2) {
        String routerType = AptHub.getRouterType(str2);
        if (!TextUtils.isEmpty(routerType)) {
            Logger.logI("Router.ForwardService", str2 + " hit getRouterType " + routerType, "0");
            return routerType;
        }
        Logger.logI("Router.ForwardService", str2 + " not hit NativeType", "0");
        return str;
    }

    private String j(Uri uri) {
        String path = uri.getPath();
        if (!TextUtils.isEmpty(path) && path.startsWith("/")) {
            return i.a(path, 1);
        }
        return path;
    }

    public void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            List<ForwardMapping> fromJson2List = JSONFormatUtils.fromJson2List(str, ForwardMapping.class);
            if (l.u(fromJson2List) > 0) {
                Iterator V = l.V(fromJson2List);
                while (V.hasNext()) {
                    ForwardMapping forwardMapping = (ForwardMapping) V.next();
                    if (forwardMapping == null) {
                        V.remove();
                    } else if (!forwardMapping.valid()) {
                        V.remove();
                    } else if (!f(forwardMapping.getMinVersion())) {
                        V.remove();
                    }
                }
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074HS\u0005\u0007%s", "0", str);
            e(fromJson2List);
        }
    }

    private List<ForwardMapping> d() {
        return this.c;
    }
}
