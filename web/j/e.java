package com.xunmeng.pinduoduo.web.j;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.google.gson.Gson;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.base.b;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e extends com.xunmeng.pinduoduo.web.base.a {
    public static boolean d;
    private static int o = com.xunmeng.pinduoduo.aop_defensor.h.c(com.xunmeng.pinduoduo.arch.config.m.j().y("mc_loading_delay_show_time_ms_6340", "350"));
    private static e p;
    private Map<String, List<com.xunmeng.pinduoduo.meepo.core.base.b>> q = new ConcurrentHashMap();

    private synchronized void r(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> keys = jSONObject.keys();
                this.q.clear();
                while (keys.hasNext()) {
                    String next = keys.next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    String optString = jSONObject2.optString("ab");
                    if (!TextUtils.isEmpty(optString) && !com.xunmeng.pinduoduo.apollo.a.l().s(optString, false)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00075SL\u0005\u0007%s", "0", next);
                    } else {
                        com.xunmeng.pinduoduo.meepo.core.base.b bVar = new com.xunmeng.pinduoduo.meepo.core.base.b();
                        bVar.b = next;
                        bVar.f18124a = jSONObject2.optString("background_color");
                        bVar.c = jSONObject2.optJSONObject("immerse");
                        bVar.d = jSONObject2.optJSONObject("rolling");
                        bVar.o(l(jSONObject2));
                        JSONObject optJSONObject = jSONObject2.optJSONObject("loading");
                        if (optJSONObject != null) {
                            bVar.e = optJSONObject.optInt("start_time", o);
                            bVar.f = optJSONObject.optInt("delay_time", 0);
                        } else {
                            bVar.e = o;
                        }
                        JSONObject optJSONObject2 = jSONObject2.optJSONObject("navigation_bar");
                        if (optJSONObject2 != null) {
                            bVar.g = optJSONObject2.optInt("start_time", 0);
                        }
                        String path = Uri.parse(next).getPath();
                        if (path != null) {
                            if (!path.startsWith("/")) {
                                path = "/" + path;
                            }
                            if (!this.q.containsKey(path)) {
                                this.q.put(path, new ArrayList());
                            }
                            List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.q, path);
                            list.getClass();
                            list.add(bVar);
                        }
                    }
                }
            }
        } catch (Exception e) {
            Logger.w("Web.WebCustomPageConfigHelper", "parse config error", e);
        }
    }

    public static List<b.a> l(JSONObject jSONObject) {
        JSONObject jSONObject2;
        b.a aVar;
        Object obj;
        JSONArray optJSONArray = jSONObject.optJSONArray("unoConfig");
        if (optJSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = optJSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                obj = optJSONArray.get(i);
            } catch (Exception unused) {
            }
            if (obj instanceof JSONObject) {
                jSONObject2 = (JSONObject) obj;
                if (jSONObject2 != null && (aVar = (b.a) new Gson().fromJson(jSONObject2.toString(), (Class<Object>) b.a.class)) != null) {
                    arrayList.add(aVar);
                }
            }
            jSONObject2 = null;
            if (jSONObject2 != null) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    private com.xunmeng.pinduoduo.meepo.core.base.b s() {
        com.xunmeng.pinduoduo.meepo.core.base.b bVar = new com.xunmeng.pinduoduo.meepo.core.base.b();
        bVar.e = o;
        return bVar;
    }

    private com.xunmeng.pinduoduo.meepo.core.base.b t(String str) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            if (h() && !TextUtils.isEmpty(str)) {
                if (d) {
                    return s.a().b(str);
                }
                String path = com.xunmeng.pinduoduo.aop_defensor.r.a(str).getPath();
                if (path != null) {
                    if (!path.startsWith("/")) {
                        path = "/" + path;
                    }
                    List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(this.q, path);
                    if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
                        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                        while (V.hasNext()) {
                            com.xunmeng.pinduoduo.meepo.core.base.b bVar = (com.xunmeng.pinduoduo.meepo.core.base.b) V.next();
                            if (bVar.q(str)) {
                                v.b(bVar.h());
                                return bVar;
                            }
                        }
                    }
                    Logger.logD(com.pushsdk.a.d, "\u0005\u00075Tr", "0");
                }
            }
            return null;
        } finally {
            v.d(com.xunmeng.pinduoduo.web_url_handler.b.a.k(str), SystemClock.elapsedRealtime() - elapsedRealtime, str);
        }
    }

    private com.xunmeng.pinduoduo.meepo.core.base.b u(com.xunmeng.pinduoduo.meepo.core.base.b bVar) {
        if (bVar == null) {
            return null;
        }
        com.xunmeng.pinduoduo.meepo.core.base.b bVar2 = new com.xunmeng.pinduoduo.meepo.core.base.b();
        bVar2.o(bVar.p());
        bVar2.f18124a = bVar.n();
        bVar2.b = bVar.h();
        bVar2.c = bVar.i();
        bVar2.d = bVar.j();
        bVar2.e = bVar.k();
        bVar2.f = bVar.l();
        bVar2.g = bVar.m();
        return bVar2;
    }

    @Override // com.xunmeng.pinduoduo.web.base.a
    public void b(ForwardProps forwardProps) {
        if (!h()) {
            return;
        }
        if (TextUtils.equals(forwardProps.getType(), "web")) {
            String url = forwardProps.getUrl();
            if (!TextUtils.isEmpty(url)) {
                forwardProps.setUrl(f(url));
            }
            if (!TextUtils.isEmpty(forwardProps.getProps())) {
                try {
                    JSONObject jSONObject = new JSONObject(forwardProps.getProps());
                    if (!TextUtils.isEmpty(jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL))) {
                        String optString = jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
                        if (TextUtils.equals(url, optString)) {
                            jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, forwardProps.getUrl());
                        } else {
                            jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, f(optString));
                        }
                        forwardProps.setProps(jSONObject.toString());
                    }
                } catch (Exception e) {
                    Logger.w("Web.WebCustomPageConfigHelper", "process error", e);
                }
            }
        }
        super.b(forwardProps);
    }

    public void j(Page page) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075TZ", "0");
        com.xunmeng.pinduoduo.meepo.core.base.b u = page.u().u();
        if (u == null) {
            return;
        }
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(u.r(), "LoadingFlag");
        if (h instanceof Runnable) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Uo\u0005\u0007%s", "0", h);
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).removeCallbacks((Runnable) h);
            u.r().remove("LoadingFlag");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(String str, String str2, String str3) {
        if (TextUtils.equals(str, "web.h5_page_style_config")) {
            r(str3);
        }
    }

    static {
        String str;
        com.xunmeng.pinduoduo.arch.config.m j = com.xunmeng.pinduoduo.arch.config.m.j();
        if (com.xunmeng.pinduoduo.operation.a.a.f18618a) {
            str = "true";
        } else {
            str = "false";
        }
        d = com.xunmeng.pinduoduo.aop_defensor.h.g(j.y("mc_page_config_anr_optimize_6430", str));
        p = new e();
    }

    private e() {
        if (!h()) {
            return;
        }
        if (d) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075S7", "0");
            s.a();
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075SG", "0");
        com.xunmeng.pinduoduo.apollo.a.l().w("web.h5_page_style_config", new com.xunmeng.pinduoduo.apollo.g.f(this) { // from class: com.xunmeng.pinduoduo.web.j.f

            /* renamed from: a  reason: collision with root package name */
            private final e f25985a;

            @Override // com.xunmeng.pinduoduo.apollo.g.f
            public void onConfigChanged(String str, String str2, String str3) {
                this.f25985a.n(str, str2, str3);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25985a = this;
            }
        });
        r(com.xunmeng.pinduoduo.apollo.a.l().y("web.h5_page_style_config", null));
    }

    public static boolean h() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_pdd_page_config_5060", true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void m(Page page) {
        if (page.l() != null && page.l().isAdded()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Us", "0");
            page.u().k(com.pushsdk.a.d);
        }
    }

    public String f(String str) {
        com.xunmeng.pinduoduo.meepo.core.base.b t = t(str);
        if (t != null && t.i() != null && t.i().length() != 0) {
            return com.xunmeng.pinduoduo.web_url_handler.b.a.h(str, t.i());
        }
        return str;
    }

    public void g(Page page, String str) {
        com.xunmeng.pinduoduo.meepo.core.base.b t = t(str);
        if (t != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Tm", "0");
            page.u().t(u(t));
        } else if (!com.xunmeng.pinduoduo.apollo.a.l().s("ab_disable_set_default_page_config_5180", false)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Tn", "0");
            page.u().t(s());
        }
    }

    public void i(final Page page) {
        com.xunmeng.pinduoduo.meepo.core.base.b u = page.u().u();
        if (u != null) {
            int k = u.k();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075TU\u0005\u0007%s", "0", Integer.valueOf(k));
            j(page);
            Runnable runnable = new Runnable(page) { // from class: com.xunmeng.pinduoduo.web.j.g

                /* renamed from: a  reason: collision with root package name */
                private final Page f25986a;

                @Override // java.lang.Runnable
                public void run() {
                    e.m(this.f25986a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25986a = page;
                }
            };
            com.xunmeng.pinduoduo.aop_defensor.l.I(u.r(), "LoadingFlag", runnable);
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).postDelayed("WebCustomPageConfigHelper#setLoadingRunnable", runnable, k);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075TV", "0");
        page.u().k(com.pushsdk.a.d);
    }

    public void k(Page page) {
        com.xunmeng.pinduoduo.meepo.core.base.b u = page.u().u();
        if (u == null) {
            return;
        }
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(u.r(), "NavBarFlag");
        if (h instanceof Runnable) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Uno).removeCallbacks((Runnable) h);
            u.r().remove("NavBarFlag");
        }
    }

    public static e e() {
        return p;
    }
}
