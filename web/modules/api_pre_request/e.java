package com.xunmeng.pinduoduo.web.modules.api_pre_request;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.http.HttpCall;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.almighty.al.api.AlmightyClientService;
import com.xunmeng.almighty.container.ContainerCode;
import com.xunmeng.almighty.service.AlmightyService;
import com.xunmeng.almighty.service.container.AlmightyContainerService;
import com.xunmeng.basiccomponent.titan.api.TitanApiRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.web.modules.api_pre_request.j;
import com.xunmeng.pinduoduo.web.prerender.PreRenderUtil;
import com.xunmeng.router.RouteRequest;
import com.xunmeng.router.Router;
import java.lang.ref.WeakReference;
import java.security.InvalidParameterException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f26064a;
    private static volatile e m;
    private static final Map<String, Map<String, j>> o = new ConcurrentHashMap();
    private static final boolean q = com.xunmeng.pinduoduo.apollo.a.l().s("ab_fix_api_pre_req_template_5960", false);
    private Map<String, ApiPreReqPageConfig> n;
    private com.xunmeng.almighty.bean.c<ContainerCode> t;
    private List<Integer> p = null;
    private final String r = "uno_almighty_plugin";
    private boolean s = true;
    public boolean b = false;

    private HashMap<String, Object> A(Map<String, FetchConfig> map, String str, JSONObject jSONObject, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{map, str, jSONObject, new Integer(i)}, this, f26064a, false, 18772);
        if (c.f1422a) {
            return (HashMap) c.b;
        }
        HashMap<String, Object> hashMap = new HashMap<>();
        if (map != null) {
            for (String str2 : map.keySet()) {
                try {
                    Object C = C((FetchConfig) l.h(map, str2), jSONObject, str, i);
                    if (C == null) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000763y\u0005\u0007%s", "0", str2);
                    } else {
                        l.K(hashMap, str2, C);
                    }
                } catch (Exception e) {
                    Logger.i("Web.ApiPreReqManager", "getParams: invaild value, return null", e);
                    return null;
                }
            }
        }
        return hashMap;
    }

    private List<Integer> D() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f26064a, false, 18788);
        if (c.f1422a) {
            return (List) c.b;
        }
        List<Integer> list = this.p;
        if (list != null) {
            return list;
        }
        List<Integer> fromJson2List = JSONFormatUtils.fromJson2List(m.j().y("preload_allow_get_token_type", "[0,1,2]"), Integer.class);
        this.p = fromJson2List;
        return fromJson2List;
    }

    private void E(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f26064a, false, 18822).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(1);
        l.I(hashMap, "get_config_type", String.valueOf(i));
        ITracker.PMMReport().customReport(new c.a().q(91398L).l(hashMap).v());
    }

    private String F(Page page) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{page}, this, f26064a, false, 18832);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (page == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000766X", "0");
            return com.pushsdk.a.d;
        }
        String n = page.w().n("WEBVIEW_PAGE_ID", com.pushsdk.a.d);
        if (TextUtils.isEmpty(n)) {
            Activity n2 = page.n();
            if (n2 == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000767h", "0");
                return n;
            }
            Intent intent = n2.getIntent();
            if (intent == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000767i", "0");
                return n;
            }
            Bundle n3 = com.xunmeng.pinduoduo.aop_defensor.j.n(intent);
            if (n3 == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000767u", "0");
                return n;
            }
            return n3.getString("WEBVIEW_PAGE_ID");
        }
        return n;
    }

    private boolean H(Map<String, String> map, Map<String, String> map2, List<String> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{map, map2, list}, this, f26064a, false, 18847);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        HashMap hashMap = new HashMap(map);
        hashMap.putAll(map2);
        for (String str : hashMap.keySet()) {
            if (list.contains(str)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u0007695\u0005\u0007%s", "0", str);
            } else if (!map.containsKey(str) || !map2.containsKey(str) || !TextUtils.equals((CharSequence) l.h(map, str), (CharSequence) l.h(map2, str))) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000769m\u0005\u0007%s", "0", str);
                return false;
            }
        }
        return true;
    }

    private boolean J(List<Object> list, List<Object> list2, List<String> list3, String str) {
        boolean z;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, list2, list3, str}, this, f26064a, false, 18863);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (l.u(list) != l.u(list2)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076b6", "0");
            return false;
        } else if (l.u(list) == 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076b7", "0");
            return true;
        } else {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                Object next = V.next();
                Iterator V2 = l.V(list2);
                while (true) {
                    if (V2.hasNext()) {
                        if (K(next, V2.next(), list3, str)) {
                            z = true;
                            continue;
                            break;
                        }
                    } else {
                        z = false;
                        continue;
                        break;
                    }
                }
                if (!z) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00076bm\u0005\u0007%s", "0", next.toString());
                    return false;
                }
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076bn", "0");
            return true;
        }
    }

    private boolean K(Object obj, Object obj2, List<String> list, String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{obj, obj2, list, str}, this, f26064a, false, 18866);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if ((obj instanceof Map) && (obj2 instanceof Map) && !I((Map) obj, (Map) obj2, list, str)) {
            return false;
        }
        if (((obj instanceof List) && (obj2 instanceof List) && !J((List) obj, (List) obj2, list, str)) || obj.getClass() != obj2.getClass() || !TextUtils.equals(obj.toString(), obj2.toString())) {
            return false;
        }
        return true;
    }

    private void L(Map<String, Long> map, int i, String str, String str2, String str3, String str4, String str5) {
        if (com.android.efix.d.c(new Object[]{map, new Integer(i), str, str2, str3, str4, str5}, this, f26064a, false, 18875).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, Consts.ERRPR_CODE, i + com.pushsdk.a.d);
        l.I(hashMap, "error_desc", str);
        l.I(hashMap, "page_url", str4);
        l.I(hashMap, "request_url", str3);
        l.I(hashMap, "document_url", str2);
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "cache_hit", str5);
        String c = com.xunmeng.pinduoduo.meepo.core.g.b.c(str4);
        String c2 = com.xunmeng.pinduoduo.meepo.core.g.b.c(str3);
        String c3 = com.xunmeng.pinduoduo.meepo.core.g.b.c(str2);
        l.I(hashMap2, "page_url_path", c);
        l.I(hashMap2, "request_url_path", c2);
        l.I(hashMap2, "document_url_path", c3);
        com.aimi.android.common.cmt.a.a().E(10530L, hashMap2, hashMap, map);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076bR\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", map, hashMap, hashMap2);
    }

    private void u() {
        if (com.android.efix.d.c(new Object[0], this, f26064a, false, 18756).f1422a) {
            return;
        }
        if (!c.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Z8", "0");
            return;
        }
        d();
        com.xunmeng.pinduoduo.apollo.a.l().w("web.api_pre_req_config", new com.xunmeng.pinduoduo.apollo.g.f() { // from class: com.xunmeng.pinduoduo.web.modules.api_pre_request.e.1
            @Override // com.xunmeng.pinduoduo.apollo.g.f
            public void onConfigChanged(String str, String str2, String str3) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Z0\u0005\u0007%s", "0", str);
                e.this.d();
            }
        });
    }

    private Map<String, j> w(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f26064a, false, 18761);
        if (c.f1422a) {
            return (Map) c.b;
        }
        Map<String, Map<String, j>> map = o;
        Map<String, j> map2 = (Map) l.h(map, str);
        if (map2 == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000762c\u0005\u0007%s", "0", str);
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            l.I(map, str, concurrentHashMap);
            return concurrentHashMap;
        }
        return map2;
    }

    private String y(Map<String, FetchConfig> map, String str, JSONObject jSONObject, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{map, str, jSONObject, str2}, this, f26064a, false, 18766);
        if (c.f1422a) {
            return (String) c.b;
        }
        HashMap<String, Object> A = A(map, str, jSONObject, 2);
        if (A == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000762T", "0");
            return null;
        }
        for (String str3 : A.keySet()) {
            str2 = str2.replace("${" + str3 + "}", String.valueOf(l.L(A, str3)));
        }
        return str2;
    }

    private HashMap<String, String> z(List<String> list, Map<String, FetchConfig> map, String str, JSONObject jSONObject) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, map, str, jSONObject}, this, f26064a, false, 18769);
        if (c.f1422a) {
            return (HashMap) c.b;
        }
        HashMap<String, String> B = B(map, str, jSONObject, 0);
        if (B == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000763b", "0");
            return B;
        }
        if (list != null) {
            if (list.contains("Accept")) {
                l.K(B, "Accept", "application/json, text/plain, */*");
            }
            if (list.contains(TitanApiRequest.CONTENT_TYPE)) {
                l.K(B, TitanApiRequest.CONTENT_TYPE, "application/json");
            }
            if (list.contains("Referer")) {
                l.K(B, "Referer", str);
            }
            if (list.contains("p-mode")) {
                l.K(B, "p-mode", "1");
            }
        }
        return B;
    }

    public void d() {
        if (com.android.efix.d.c(new Object[0], this, f26064a, false, 18757).f1422a) {
            return;
        }
        ThreadPool.getInstance().newWorkerHandler(ThreadBiz.Uno).post("ApiPreReqManager#initApiConfig", new Runnable(this) { // from class: com.xunmeng.pinduoduo.web.modules.api_pre_request.f

            /* renamed from: a  reason: collision with root package name */
            private final e f26067a;

            @Override // java.lang.Runnable
            public void run() {
                this.f26067a.l();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26067a = this;
            }
        });
    }

    public void e(final ForwardProps forwardProps, final RouteRequest routeRequest, Bundle bundle) {
        final String string;
        final boolean z;
        Map<String, ApiPreReqPageConfig> map;
        if (com.android.efix.d.c(new Object[]{forwardProps, routeRequest, bundle}, this, f26064a, false, 18759).f1422a) {
            return;
        }
        if (!c.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Zm", "0");
            return;
        }
        if (bundle == null) {
            string = com.pushsdk.a.d;
        } else {
            string = bundle.getString("WEBVIEW_PAGE_ID");
        }
        if (TextUtils.isEmpty(string)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075ZE", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075ZF\u0005\u0007%s", "0", string);
        if (q && (map = this.n) != null && !map.isEmpty()) {
            Iterator<String> it = this.n.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                if (i.a(forwardProps.getUrl(), next)) {
                    ApiPreReqPageConfig apiPreReqPageConfig = (ApiPreReqPageConfig) l.h(this.n, next);
                    if (apiPreReqPageConfig != null && apiPreReqPageConfig.getIgnorePreRender() == 0 && !TextUtils.isEmpty(apiPreReqPageConfig.getPreRenderTemplate())) {
                        boolean r = com.xunmeng.pinduoduo.web.prerender.l.g().r(apiPreReqPageConfig.getPreRenderTemplate());
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00075ZT\u0005\u0007%b\u0005\u0007%s", "0", Boolean.valueOf(r), next);
                        z = r;
                    }
                }
            }
        }
        z = false;
        ThreadPool.getInstance().computeTask(ThreadBiz.Uno, "ApiPreReqManager#process", new Runnable(this, routeRequest, forwardProps, string, z) { // from class: com.xunmeng.pinduoduo.web.modules.api_pre_request.g

            /* renamed from: a  reason: collision with root package name */
            private final e f26068a;
            private final RouteRequest b;
            private final ForwardProps c;
            private final String d;
            private final boolean e;

            @Override // java.lang.Runnable
            public void run() {
                this.f26068a.k(this.b, this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26068a = this;
                this.b = routeRequest;
                this.c = forwardProps;
                this.d = string;
                this.e = z;
            }
        });
    }

    public void f(j jVar, String str, String str2, int i) {
        if (com.android.efix.d.c(new Object[]{jVar, str, str2, new Integer(i)}, this, f26064a, false, 18764).f1422a) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        jVar.g = currentTimeMillis;
        jVar.B().d = currentTimeMillis;
        jVar.b = str2;
        jVar.o = true;
        jVar.k = i;
        if (jVar.D() == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000762m", "0");
            return;
        }
        w(jVar.x()).remove(com.xunmeng.pinduoduo.web_url_handler.b.a.l(jVar.z()));
        Logger.logI(com.pushsdk.a.d, "\u0005\u000762n\u0005\u0007%s", "0", jVar.z());
        jVar.D().d(jVar);
    }

    public void h(Page page) {
        if (com.android.efix.d.c(new Object[]{page}, this, f26064a, false, 18829).f1422a) {
            return;
        }
        String F = F(page);
        if (TextUtils.isEmpty(F)) {
            return;
        }
        Map map = (Map) l.h(o, F);
        if (map != null && !map.isEmpty()) {
            for (String str : map.keySet()) {
                j jVar = (j) l.h(map, str);
                if (jVar != null) {
                    if (jVar.r() != null) {
                        i(5, "JSNetwork.request dismiss", page.o(), jVar.F(), jVar.C());
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000766V", "0");
                    } else {
                        i(4, "response dismiss", page.o(), jVar.F(), jVar.C());
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000766W", "0");
                    }
                    map.remove(str);
                    if (jVar.D() != null) {
                        jVar.D().d(null);
                    }
                }
            }
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000766U", "0");
    }

    public void i(int i, String str, String str2, String str3, String str4) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), str, str2, str3, str4}, this, f26064a, false, 18869).f1422a) {
            return;
        }
        L(null, i, str, str2, str3, str4, "0");
    }

    public void j(h hVar, String str, String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{hVar, str, str2, str3}, this, f26064a, false, 18871).f1422a) {
            return;
        }
        L(hVar.o(), 0, com.pushsdk.a.d, str, str2, str3, "1");
    }

    private HashMap<String, String> B(Map<String, FetchConfig> map, String str, JSONObject jSONObject, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{map, str, jSONObject, new Integer(i)}, this, f26064a, false, 18774);
        if (c.f1422a) {
            return (HashMap) c.b;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        if (map != null) {
            for (String str2 : map.keySet()) {
                try {
                    String valueOf = String.valueOf(C((FetchConfig) l.h(map, str2), jSONObject, str, i));
                    if (valueOf == null) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000763y\u0005\u0007%s", "0", str2);
                    } else {
                        l.K(hashMap, str2, valueOf);
                    }
                } catch (Exception unused) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000763N", "0");
                    return null;
                }
            }
        }
        return hashMap;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private Object C(FetchConfig fetchConfig, JSONObject jSONObject, String str, int i) throws InvalidParameterException, JSONException {
        boolean z;
        char c;
        Object optString;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{fetchConfig, jSONObject, str, new Integer(i)}, this, f26064a, false, 18777);
        if (c2.f1422a) {
            return c2.b;
        }
        Uri a2 = r.a(str);
        int required = fetchConfig.getRequired();
        if (required <= 1 && required >= 0) {
            if (required == 1) {
                z = true;
            } else {
                z = false;
            }
            Object defaultValue = fetchConfig.getDefaultValue();
            String fetchKey = fetchConfig.getFetchKey();
            String fetchType = fetchConfig.getFetchType();
            switch (l.i(fetchType)) {
                case -1364506514:
                    if (l.R(fetchType, "queryParams")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -991448151:
                    if (l.R(fetchType, "useConfig")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 106940784:
                    if (l.R(fetchType, BaseFragment.EXTRA_KEY_PROPS)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 1427896341:
                    if (l.R(fetchType, "callNative")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 1835746989:
                    if (l.R(fetchType, "almighty")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            if (c != 0) {
                if (c == 1) {
                    return defaultValue;
                }
                if (c != 2) {
                    if (c != 3) {
                        if (c == 4) {
                            String almightyServiceKey = fetchConfig.getAlmightyServiceKey();
                            if (TextUtils.isEmpty(almightyServiceKey)) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u000765G", "0");
                            } else {
                                AlmightyClientService almightyClientService = (AlmightyClientService) Router.build("module_service_almighty_client").getModuleService(AlmightyClientService.class);
                                if (almightyClientService != null) {
                                    if (!this.b) {
                                        if (this.s) {
                                            this.s = false;
                                            this.t = new com.xunmeng.almighty.bean.c<ContainerCode>() { // from class: com.xunmeng.pinduoduo.web.modules.api_pre_request.e.3
                                                @Override // com.xunmeng.almighty.bean.c
                                                public void a() {
                                                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075ZB", "0");
                                                }

                                                @Override // com.xunmeng.almighty.bean.AlmightyCallback
                                                /* renamed from: c */
                                                public void callback(ContainerCode containerCode) {
                                                    Logger.logI("Web.ApiPreReqManager", "parseFetchArgument: download almighty service containerCode is " + containerCode, "0");
                                                    if (containerCode == ContainerCode.SUCCESS) {
                                                        e.this.b = true;
                                                    }
                                                }
                                            };
                                            Logger.logI(com.pushsdk.a.d, "\u0005\u000765H", "0");
                                            almightyClientService.startOptionalPlugin("uno_almighty_plugin", new WeakReference<>(this.t));
                                        }
                                        Logger.logW(com.pushsdk.a.d, "\u0005\u000765Z", "0");
                                    } else {
                                        AlmightyService serviceOptional = almightyClientService.getServiceOptional(NewBaseApplication.getContext(), almightyServiceKey);
                                        if (serviceOptional instanceof AlmightyContainerService) {
                                            JSONObject jSONObject2 = new JSONObject();
                                            jSONObject2.put(BaseFragment.EXTRA_KEY_PROPS, jSONObject);
                                            jSONObject2.put("fetch_key", fetchKey);
                                            jSONObject2.put("queryParams", new JSONObject(com.xunmeng.pinduoduo.web_url_handler.b.a.t(str)));
                                            com.xunmeng.almighty.bean.g l = ((AlmightyContainerService) serviceOptional).l(NewBaseApplication.getContext(), "processDataSync", jSONObject2.toString());
                                            if (l.getData() == null) {
                                                Logger.logI(com.pushsdk.a.d, "\u0005\u0007660", "0");
                                            } else {
                                                JSONObject a3 = k.a(l.getData());
                                                if (!a3.has("result")) {
                                                    Logger.logI(com.pushsdk.a.d, "\u0005\u0007661", "0");
                                                } else {
                                                    optString = a3.opt("result");
                                                    Logger.logI(com.pushsdk.a.d, "\u0005\u0007662\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(l.getCode()), l.getData(), l.getMsg());
                                                }
                                            }
                                        }
                                    }
                                }
                                Logger.logW(com.pushsdk.a.d, "\u0005\u0007663", "0");
                            }
                            optString = null;
                        } else {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u0007664", "0");
                            throw new InvalidParameterException("invaild type");
                        }
                    } else if (!TextUtils.isEmpty(fetchKey)) {
                        optString = q.a(a2, fetchKey);
                    } else {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000764D", "0");
                        throw new InvalidParameterException("fetch_key is null");
                    }
                } else if (!TextUtils.isEmpty(fetchKey)) {
                    if (TextUtils.equals("pdduid", fetchKey)) {
                        optString = a.a();
                    } else if (TextUtils.equals("pddid", fetchKey)) {
                        optString = a.c();
                    } else if (TextUtils.equals("access_token", fetchKey)) {
                        List<Integer> D = D();
                        if (D == null) {
                            optString = a.b();
                        } else {
                            Logger.logI("Web.ApiPreReqManager", "list : " + l.u(D) + " , getConfigType : " + i, "0");
                            if (D().contains(Integer.valueOf(i))) {
                                optString = a.b();
                                if (i != 0) {
                                    E(i);
                                }
                            }
                            optString = null;
                        }
                    } else if (TextUtils.equals("list_id", fetchKey)) {
                        optString = a.d();
                    } else if (TextUtils.equals("timestamp", fetchKey)) {
                        optString = a.e();
                    } else {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u0007658", "0");
                        throw new InvalidParameterException("invaild fetch_key is null");
                    }
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000764D", "0");
                    throw new InvalidParameterException("fetch_key is null");
                }
            } else if (!TextUtils.isEmpty(fetchKey)) {
                optString = jSONObject.optString(fetchKey, null);
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000764D", "0");
                throw new InvalidParameterException("fetch_key is null");
            }
            if (optString != null) {
                defaultValue = optString;
            }
            if (z && defaultValue == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u0007665\u0005\u0007%s", "0", fetchConfig.toString());
                throw new InvalidParameterException("required param is null");
            }
            return defaultValue;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000764i", "0");
        throw new InvalidParameterException("invaild required");
    }

    private boolean G(String str, String str2, String str3, Map<String, String> map, Map<String, Object> map2, j jVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2, str3, map, map2, jVar}, this, f26064a, false, 18841);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!l.S(str3, jVar.y())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000767T\u0005\u0007%s", "0", com.aimi.android.hybrid.k.a.b(jVar.y()));
            i(2, "match method error", str, jVar.F(), jVar.C());
            com.xunmeng.pinduoduo.popup.j.J("无效预请求", com.xunmeng.pinduoduo.aop_defensor.h.h("HTTP Method 不匹配\n URL: %s \n\n 预请求method: \n%s\n\n 当前method: \n %s", str, jVar.y(), str3));
            return false;
        } else if (!H(map, jVar.s(), jVar.u())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007688\u0005\u0007%s\u0005\u0007%s", "0", com.aimi.android.hybrid.k.a.b(jVar.s().toString()), com.aimi.android.hybrid.k.a.b(map.toString()));
            i(2, "match header error", str, jVar.F(), jVar.C());
            com.xunmeng.pinduoduo.popup.j.J("无效预请求", com.xunmeng.pinduoduo.aop_defensor.h.h("HTTP Header 不匹配\n 当前URL: %s \n\n 预请求HEADER:\n %s \n\n 当前HEADER: \n %s", str, jVar.s().toString(), map.toString()));
            return false;
        } else if (l.S(str3, "post") && !I(map2, jVar.t(), jVar.v(), com.pushsdk.a.d)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000768t\u0005\u0007%s", "0", jVar.t());
            i(2, "match body error", str, jVar.F(), jVar.C());
            com.xunmeng.pinduoduo.popup.j.J("无效预请求", com.xunmeng.pinduoduo.aop_defensor.h.h("HTTP Body 不匹配\n 当前URL: %s \n\n 预请求BODY:\n %s \n\n 当前BODY: \n %s", str, jVar.t().toString(), map2.toString()));
            return false;
        } else if (com.xunmeng.pinduoduo.web_url_handler.b.a.r(str2, jVar.z(), new LinkedHashSet(jVar.v()))) {
            return true;
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000768K\u0005\u0007%s\u0005\u0007%s", "0", str2, jVar.z());
            i(2, "match query error", str, jVar.F(), jVar.C());
            com.xunmeng.pinduoduo.popup.j.J("无效预请求", com.xunmeng.pinduoduo.aop_defensor.h.h("HTTP url query 不匹配\n 当前URL: %s \n\n 预请求QUERY:\n %s \n\n 当前QUERY:\n %s", str, r.a(jVar.z()).getQuery(), r.a(str2).getQuery()));
            return false;
        }
    }

    private boolean I(Map<String, Object> map, Map<String, Object> map2, List<String> list, String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{map, map2, list, str}, this, f26064a, false, 18860);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        HashMap hashMap = new HashMap(map);
        hashMap.putAll(map2);
        for (String str2 : hashMap.keySet()) {
            if (list.contains(str + str2)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000769M\u0005\u0007%s", "0", str2);
            } else if (map.containsKey(str2) && map2.containsKey(str2)) {
                Object h = l.h(map, str2);
                Object h2 = l.h(map2, str2);
                if (!K(h, h2, list, str + str2 + ".")) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00076aq\u0005\u0007%s", "0", str + str2);
                    return false;
                }
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000769Y\u0005\u0007%s\u0005\u0007%b\u0005\u0007%b", "0", str + str2, Boolean.valueOf(map.containsKey(str2)), Boolean.valueOf(map2.containsKey(str2)));
                return false;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076aI", "0");
        return true;
    }

    public static synchronized e c() {
        synchronized (e.class) {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f26064a, true, 18754);
            if (c.f1422a) {
                return (e) c.b;
            }
            if (m == null) {
                synchronized (e.class) {
                    if (m == null) {
                        m = new e();
                    }
                }
            }
            return m;
        }
    }

    private void v(String str, String str2, JSONObject jSONObject, ApiPreReqPageConfig apiPreReqPageConfig, ApiPreReqCustomSetting apiPreReqCustomSetting, h hVar, Bundle bundle, ForwardProps forwardProps, boolean z) {
        e eVar = this;
        int i = 1;
        if (com.android.efix.d.c(new Object[]{str, str2, jSONObject, apiPreReqPageConfig, apiPreReqCustomSetting, hVar, bundle, forwardProps, new Byte(z ? (byte) 1 : (byte) 0)}, eVar, f26064a, false, 18760).f1422a) {
            return;
        }
        boolean s = com.xunmeng.pinduoduo.apollo.a.l().s(apiPreReqPageConfig.getDisabledABKey(), false);
        String str3 = "0";
        String str4 = com.pushsdk.a.d;
        if (!s) {
            if (com.xunmeng.pinduoduo.apollo.a.l().s(apiPreReqPageConfig.getAb(), false)) {
                if (apiPreReqPageConfig.getRequireLogin() == 1 && !com.aimi.android.common.auth.b.K()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000760y", "0");
                    return;
                } else if (apiPreReqCustomSetting != null && com.xunmeng.pinduoduo.apollo.a.l().s("ab_uno_pre_request_version_5610", true) && apiPreReqPageConfig.getVersion() < apiPreReqCustomSetting.getMinVersion()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000760Q\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(apiPreReqPageConfig.getVersion()), Integer.valueOf(apiPreReqCustomSetting.getMinVersion()));
                    com.xunmeng.pinduoduo.popup.j.J("预请求不匹配", com.xunmeng.pinduoduo.aop_defensor.h.h("预请求Key: %s \n预请求配置版本号: %s \n设置的最小版本号: %s", apiPreReqCustomSetting.getPreRequestKey(), Integer.valueOf(apiPreReqPageConfig.getVersion()), Integer.valueOf(apiPreReqCustomSetting.getMinVersion())));
                    return;
                } else {
                    if (apiPreReqPageConfig.getIgnorePreRender() == 0) {
                        if (TextUtils.isEmpty(apiPreReqPageConfig.getPreRenderTemplate())) {
                            if (!com.xunmeng.pinduoduo.web.prerender.l.g().l(PreRenderUtil.A(bundle), forwardProps)) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u000761s", "0");
                                return;
                            }
                        } else if (!com.xunmeng.pinduoduo.web.prerender.l.g().r(apiPreReqPageConfig.getPreRenderTemplate())) {
                            if (q && z) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u0007619", "0");
                            } else {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u000761a", "0");
                                return;
                            }
                        }
                    } else if (!apiPreReqPageConfig.getSchemes().contains(r.a(com.xunmeng.pinduoduo.web.j.c.a(str2)).getScheme())) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u000761t\u0005\u0007%s\u0005\u0007%s", "0", apiPreReqPageConfig.getSchemes().toString(), r.a(com.xunmeng.pinduoduo.web.j.c.a(str2)).getScheme());
                        return;
                    }
                    Map<String, j> w = w(str);
                    Iterator V = l.V(apiPreReqPageConfig.getPreReqeusts());
                    while (V.hasNext()) {
                        ApiReqConfig apiReqConfig = (ApiReqConfig) V.next();
                        long currentTimeMillis = System.currentTimeMillis();
                        String method = apiReqConfig.getMethod();
                        String url = apiReqConfig.getUrl();
                        int timeout = apiReqConfig.getTimeout();
                        boolean z2 = apiReqConfig.getForceAntiToken() == i;
                        List<String> defaultHeaders = apiReqConfig.getDefaultHeaders();
                        boolean z3 = z2;
                        Map<String, FetchConfig> customHeaders = apiReqConfig.getCustomHeaders();
                        Map<String, FetchConfig> params = apiReqConfig.getParams();
                        Map<String, j> map = w;
                        Map<String, FetchConfig> pathComponents = apiReqConfig.getPathComponents();
                        HashMap<String, String> z4 = eVar.z(defaultHeaders, customHeaders, str2, jSONObject);
                        HashMap<String, Object> A = eVar.A(params, str2, jSONObject, 1);
                        String y = eVar.y(pathComponents, str2, jSONObject, url);
                        if (z4 != null && A != null && y != null) {
                            if (l.S(method, "GET")) {
                                Logger.logI(str4, "\u0005\u000761I", str3);
                                y = com.xunmeng.pinduoduo.web_url_handler.b.a.s(y, A);
                                A = null;
                            }
                            hVar.i = System.currentTimeMillis() - currentTimeMillis;
                            List<String> negligibleHeaders = apiReqConfig.getNegligibleHeaders();
                            List<String> negligibleParams = apiReqConfig.getNegligibleParams();
                            int cacheTime = apiReqConfig.getCacheTime();
                            String str5 = str3;
                            hVar.c = System.currentTimeMillis();
                            j l = new j.a().a(cacheTime).b(z4).c(A).d(negligibleHeaders).e(negligibleParams).f(str).g(method).h(y).i(hVar).j(str2).k(url).l();
                            l.I(map, com.xunmeng.pinduoduo.web_url_handler.b.a.l(y), l);
                            x(str2, method, y, z4, A, timeout * 1000, z3, l);
                            str4 = str4;
                            w = map;
                            str3 = str5;
                            i = 1;
                            eVar = this;
                        } else {
                            Logger.logI(str4, "\u0005\u000761H", str3);
                            i(1, "parse header/body/path error", com.pushsdk.a.d, url, str2);
                            return;
                        }
                    }
                    return;
                }
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u000760j\u0005\u0007%s", "0", apiPreReqPageConfig.getAb());
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075ZU\u0005\u0007%s", "0", apiPreReqPageConfig.getAb());
    }

    public boolean g(Page page, String str, String str2, Map<String, String> map, Map<String, Object> map2, long j, d dVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{page, str, str2, map, map2, new Long(j), dVar}, this, f26064a, false, 18824);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        String F = F(page);
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007666\u0005\u0007%s\u0005\u0007%s", "0", F, str2);
        if (TextUtils.isEmpty(F)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000766z", "0");
            return false;
        }
        Map<String, Map<String, j>> map3 = o;
        Map map4 = (Map) l.h(map3, F);
        if (map4 != null && !map4.isEmpty()) {
            String l = com.xunmeng.pinduoduo.web_url_handler.b.a.l(str2);
            if (!map4.containsKey(l)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000766B", "0");
                return false;
            }
            j jVar = (j) l.h(map4, l);
            if (jVar == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000766C", "0");
                return false;
            } else if (jVar.w() != 0 && System.currentTimeMillis() - jVar.w() > jVar.q() * 1000) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000766D", "0");
                i(3, "timeout error", page.o(), jVar.F(), jVar.C());
                map4.remove(l);
                return false;
            } else if (!G(page.o(), str2, str, map, map2, jVar)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000766E", "0");
                return false;
            } else {
                h B = jVar.B();
                Logger.logI(com.pushsdk.a.d, "\u0005\u000766F\u0005\u0007%s", "0", str2);
                B.e = j;
                if (!jVar.E()) {
                    jVar.n = dVar;
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000766G", "0");
                    return true;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u000766T", "0");
                dVar.d(jVar);
                map4.remove(l);
                if (map4.isEmpty()) {
                    map3.remove(F);
                    return true;
                }
                return true;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000766A\u0005\u0007%s", "0", F);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(RouteRequest routeRequest, ForwardProps forwardProps, String str, boolean z) {
        JSONObject jSONObject;
        h hVar = new h();
        hVar.b = System.currentTimeMillis();
        long j = routeRequest.getExtras().getLong("router_time", 0L);
        if (j > 0) {
            hVar.f26069a = (System.currentTimeMillis() - SystemClock.elapsedRealtime()) + j;
        } else {
            hVar.f26069a = System.currentTimeMillis();
        }
        Map<String, ApiPreReqPageConfig> map = this.n;
        if (map == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076c4", "0");
            return;
        }
        String url = forwardProps.getUrl();
        try {
            jSONObject = new JSONObject(forwardProps.getProps());
        } catch (Exception unused) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076c5", "0");
            jSONObject = new JSONObject();
        }
        for (String str2 : map.keySet()) {
            if (i.a(url, str2)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076cq\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", url, str2, str);
                v(str, url, jSONObject, (ApiPreReqPageConfig) l.h(map, str2), ApiPreReqCustomSetting.get(str2), hVar, routeRequest.getExtras(), forwardProps, z);
                return;
            }
        }
    }

    private e() {
        u();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l() {
        HashMap hashMap;
        Map<String, ApiPreReqPageConfig> map;
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("web.api_pre_req_config", com.pushsdk.a.d);
        if (TextUtils.isEmpty(y)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076cr", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076cs\u0005\u0007%s", "0", y);
        try {
            map = (Map) JSONFormatUtils.getGson().fromJson(y, new TypeToken<Map<String, ApiPreReqPageConfig>>() { // from class: com.xunmeng.pinduoduo.web.modules.api_pre_request.ApiPreReqManager$2
            }.getType());
            this.n = map;
        } catch (Throwable th) {
            try {
                Logger.e("Web.ApiPreReqManager", "initApiConfig exception", th);
                this.n = null;
                if (0 == 0) {
                    hashMap = new HashMap();
                } else {
                    return;
                }
            } catch (Throwable th2) {
                if (this.n == null) {
                    this.n = new HashMap();
                }
                throw th2;
            }
        }
        if (map == null) {
            hashMap = new HashMap();
            this.n = hashMap;
        }
    }

    private void x(final String str, String str2, String str3, HashMap<String, String> hashMap, HashMap<String, Object> hashMap2, int i, boolean z, final j jVar) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3, hashMap, hashMap2, new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), jVar}, this, f26064a, false, 18762).f1422a) {
            return;
        }
        String str4 = com.pushsdk.a.d;
        Logger.logI(com.pushsdk.a.d, "\u0005\u000762d\u0005\u0007%s", "0", str3);
        if (hashMap2 != null) {
            str4 = new JSONObject(hashMap2).toString();
        }
        HttpCall.get().method(str2).url(str3).header(new HashMap<>(hashMap)).params(str4).requestTimeout(i).forceAntiToken(z).addExtension("apiPlatform", "android_h5").callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.web.modules.api_pre_request.e.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i2, String str5) {
                e.this.f(jVar, str, str5, i2);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Zs", "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i2, HttpError httpError, String str5) {
                e.this.f(jVar, str, str5, i2);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Zt\u0005\u0007%s", "0", str5);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                e.this.f(jVar, str, l.s(exc), -1);
                Logger.i("Web.ApiPreReqManager", "onFailure:", exc);
            }
        }).build().execute();
    }
}
