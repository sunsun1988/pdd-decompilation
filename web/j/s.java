package com.xunmeng.pinduoduo.web.j;

import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class s {
    private static int e = com.xunmeng.pinduoduo.aop_defensor.h.c(com.xunmeng.pinduoduo.arch.config.m.j().y("mc_loading_delay_show_time_ms_6340", "350"));
    private static boolean f;
    private static s g;
    private Map<String, ConcurrentLinkedQueue<com.xunmeng.pinduoduo.meepo.core.base.b>> h = new ConcurrentHashMap();
    private AtomicBoolean i = new AtomicBoolean(false);
    private AtomicBoolean j = new AtomicBoolean(false);
    private AtomicBoolean k = new AtomicBoolean(false);
    private Map<String, ConcurrentHashMap<String, JSONObject>> l = new ConcurrentHashMap();
    private AtomicBoolean m = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(String str) {
        o(str, true);
    }

    private void n(final String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075TE", "0");
        ThreadPool.getInstance().computeTask(ThreadBiz.Uno, "WebCustomPageConfigHelperOptimize#parseConfigAsync", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.web.j.u

            /* renamed from: a  reason: collision with root package name */
            private final s f25995a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f25995a.c(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25995a = this;
                this.b = str;
            }
        });
    }

    private void p(String str, String str2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Vv", "0");
        long t = t();
        boolean z = false;
        if (this.m.get()) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) com.xunmeng.pinduoduo.aop_defensor.l.h(this.l, str);
            if (concurrentHashMap != null && concurrentHashMap.size() != 0) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075WM\u0005\u0007%s", "0", str);
                for (String str3 : concurrentHashMap.keySet()) {
                    r((JSONObject) com.xunmeng.pinduoduo.aop_defensor.l.g(concurrentHashMap, str3), str3);
                }
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075W4\u0005\u0007%s", "0", str);
                return;
            }
        }
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("web.h5_page_style_config", null);
        try {
            if (!this.m.get() && !TextUtils.isEmpty(y)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Xw", "0");
                JSONObject jSONObject = new JSONObject(y);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    String s = s(next);
                    if (!TextUtils.isEmpty(s)) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                        if (!this.l.containsKey(s)) {
                            this.l.put(s, new ConcurrentHashMap<>());
                        }
                        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) com.xunmeng.pinduoduo.aop_defensor.l.h(this.l, s);
                        concurrentHashMap2.getClass();
                        concurrentHashMap2.put(next, jSONObject2);
                        if (TextUtils.equals(s, str)) {
                            r(jSONObject2, next);
                            z = true;
                        }
                    }
                }
                this.m.set(true);
            }
            long u = u(t, t());
            if (u > 500) {
                v.a(str, u, z, str2);
            }
        } catch (Exception e2) {
            Logger.w("Web.WebCustomPageConfigHelperOptimize", "parseConfigOnDemandNew: parse config error", e2);
        }
    }

    private void q(String str, String str2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Y6", "0");
        long t = t();
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("web.h5_page_style_config", null);
        try {
            boolean z = false;
            if (!TextUtils.isEmpty(y)) {
                JSONObject jSONObject = new JSONObject(y);
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    String s = s(next);
                    if (!TextUtils.isEmpty(s) && TextUtils.equals(s, str)) {
                        z = true;
                        r(jSONObject.getJSONObject(next), next);
                    }
                }
            }
            long u = u(t, t());
            if (u > 500) {
                v.a(str, u, z, str2);
            }
        } catch (Exception e2) {
            Logger.w("Web.WebCustomPageConfigHelperOptimize", "parseConfigOnDemand: parse config error", e2);
        }
    }

    private void r(JSONObject jSONObject, String str) {
        try {
            String optString = jSONObject.optString("ab");
            if (!TextUtils.isEmpty(optString) && !com.xunmeng.pinduoduo.apollo.a.l().s(optString, false)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075YI\u0005\u0007%s", "0", str);
                return;
            }
            com.xunmeng.pinduoduo.meepo.core.base.b bVar = new com.xunmeng.pinduoduo.meepo.core.base.b();
            bVar.b = str;
            bVar.f18124a = jSONObject.optString("background_color");
            bVar.c = jSONObject.optJSONObject("immerse");
            bVar.d = jSONObject.optJSONObject("rolling");
            bVar.o(e.l(jSONObject));
            JSONObject optJSONObject = jSONObject.optJSONObject("loading");
            if (optJSONObject != null) {
                bVar.e = optJSONObject.optInt("start_time", e);
                bVar.f = optJSONObject.optInt("delay_time", 0);
            } else {
                bVar.e = e;
            }
            JSONObject optJSONObject2 = jSONObject.optJSONObject("navigation_bar");
            if (optJSONObject2 != null) {
                bVar.g = optJSONObject2.optInt("start_time", 0);
            }
            String s = s(str);
            if (TextUtils.isEmpty(s)) {
                return;
            }
            if (!this.h.containsKey(s)) {
                this.h.put(s, new ConcurrentLinkedQueue<>());
            }
            ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) com.xunmeng.pinduoduo.aop_defensor.l.h(this.h, s);
            concurrentLinkedQueue.getClass();
            concurrentLinkedQueue.add(bVar);
        } catch (Exception e2) {
            Logger.w("Web.WebCustomPageConfigHelperOptimize", "parse config error", e2);
        }
    }

    private static long t() {
        if (Build.VERSION.SDK_INT >= 17) {
            return SystemClock.elapsedRealtimeNanos() / 1000;
        }
        return -1L;
    }

    private static long u(long j, long j2) {
        if (j2 <= 0 || j <= 0) {
            return 0L;
        }
        return j2 - j;
    }

    private boolean v() {
        if (this.k.get()) {
            if (!this.j.get()) {
                return true;
            }
            return false;
        }
        return !this.i.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(String str, String str2, String str3) {
        if (TextUtils.equals(str, "web.h5_page_style_config")) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007610", "0");
            if (f) {
                this.k.set(true);
                this.j.set(false);
                this.m.set(false);
            }
            o(str3, false);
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
        f = com.xunmeng.pinduoduo.aop_defensor.h.g(j.y("mc_get_config_optimize_6470", str));
        g = new s();
    }

    private s() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075T3", "0");
        com.xunmeng.pinduoduo.apollo.a.l().w("web.h5_page_style_config", new com.xunmeng.pinduoduo.apollo.g.f(this) { // from class: com.xunmeng.pinduoduo.web.j.t

            /* renamed from: a  reason: collision with root package name */
            private final s f25994a;

            @Override // com.xunmeng.pinduoduo.apollo.g.f
            public void onConfigChanged(String str, String str2, String str3) {
                this.f25994a.d(str, str2, str3);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25994a = this;
            }
        });
        n(com.xunmeng.pinduoduo.apollo.a.l().y("web.h5_page_style_config", null));
    }

    private void o(String str, boolean z) {
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> keys = jSONObject.keys();
                this.h.clear();
                while (keys.hasNext()) {
                    String next = keys.next();
                    r(jSONObject.getJSONObject(next), next);
                }
                if (z) {
                    this.i.set(true);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ud", "0");
                    return;
                }
                this.j.set(true);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075UL", "0");
            }
        } catch (Exception e2) {
            Logger.w("Web.WebCustomPageConfigHelperOptimize", "parse config error", e2);
        }
    }

    private String s(String str) {
        String path = com.xunmeng.pinduoduo.aop_defensor.r.a(str).getPath();
        if (path == null) {
            return com.pushsdk.a.d;
        }
        if (!path.startsWith("/")) {
            return "/" + path;
        }
        return path;
    }

    public com.xunmeng.pinduoduo.meepo.core.base.b b(String str) {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String s = s(str);
        if (TextUtils.isEmpty(s)) {
            return null;
        }
        if (f) {
            if (v()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Zg", "0");
                p(s, str);
            }
            concurrentLinkedQueue = (ConcurrentLinkedQueue) com.xunmeng.pinduoduo.aop_defensor.l.h(this.h, s);
        } else {
            concurrentLinkedQueue = (ConcurrentLinkedQueue) com.xunmeng.pinduoduo.aop_defensor.l.h(this.h, s);
            if (concurrentLinkedQueue == null || concurrentLinkedQueue.size() == 0) {
                q(s, str);
                concurrentLinkedQueue = (ConcurrentLinkedQueue) com.xunmeng.pinduoduo.aop_defensor.l.h(this.h, s);
            }
        }
        if (concurrentLinkedQueue != null && concurrentLinkedQueue.size() != 0) {
            Iterator it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                com.xunmeng.pinduoduo.meepo.core.base.b bVar = (com.xunmeng.pinduoduo.meepo.core.base.b) it.next();
                if (bVar.q(str)) {
                    v.b(bVar.h());
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000760s\u0005\u0007%s", "0", s);
                    return bVar;
                }
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u000760t\u0005\u0007%s", "0", str);
            return null;
        }
        Logger.logD(com.pushsdk.a.d, "\u0005\u00075ZM", "0");
        return null;
    }

    public static s a() {
        return g;
    }
}
