package com.xunmeng.pinduoduo.web.prerender.config;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.d;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.arch.foundation.b.e;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.web.prerender.PreRenderBean;
import com.xunmeng.pinduoduo.web.prerender.PreRenderUtil;
import com.xunmeng.pinduoduo.web.prerender.config.PreRenderConfigCenter;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PreRenderConfigCenter {
    private static volatile PreRenderConfigCenter q;
    private volatile JSONObject r;
    private volatile GlobalConfig s;
    private volatile JSONObject t;
    private volatile boolean u = false;
    private final Map<String, String> v = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.mmkv.a f26092a = com.xunmeng.pinduoduo.ag.a.f("WEB_PRE_RENDER_MODULE", "Web");

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    class a implements d {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(String str, String str2) {
            PLog.logI("Web.PreRenderConfigCenter", "onConfigStatChange checkUpdate: " + str + " ,updateResult: " + str2, "0");
            if (TextUtils.equals(str2, "update_success")) {
                String b = PreRenderConfigCenter.this.f26092a.b("MMKV_PR_CONFIG_KEY_AS_STRING");
                String H = com.xunmeng.pinduoduo.apollo.a.l().H();
                PLog.logI("Web.PreRenderConfigCenter", "onConfigStatChange saveVersion : " + b + " ,configCenterVersion : " + H, "0");
                if (!e.c(H, b)) {
                    PreRenderConfigCenter.this.f26092a.putString("MMKV_PR_CONFIG_KEY_AS_STRING", H);
                    PreRenderConfigCenter.this.f26092a.putBoolean("MMKV_REFRESH_TEMPLATE", false);
                }
                PreRenderConfigCenter.this.o();
            }
        }

        @Override // com.xunmeng.pinduoduo.arch.config.d
        public void b(final String str, final String str2) {
            ThreadPool.getInstance().newMainHandler(ThreadBiz.Uno).post("PreRenderConfigCenter#onConfigStatChange", new Runnable(this, str, str2) { // from class: com.xunmeng.pinduoduo.web.prerender.config.b

                /* renamed from: a  reason: collision with root package name */
                private final PreRenderConfigCenter.a f26096a;
                private final String b;
                private final String c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f26096a.c(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f26096a = this;
                    this.b = str;
                    this.c = str2;
                }
            });
        }
    }

    private synchronized void w(String str) {
        if (TextUtils.isEmpty(str)) {
            x();
            PLog.logI(com.pushsdk.a.d, "\u0005\u000761h", "0");
            return;
        }
        JSONObject jSONObject = new JSONObject(str);
        this.r = jSONObject.optJSONObject("templates");
        this.s = (GlobalConfig) JSONFormatUtils.fromJson(jSONObject.optJSONObject("globalConfig"), GlobalConfig.class);
        this.t = jSONObject.optJSONObject("rules");
        if (this.t == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000761n", "0");
            return;
        }
        Iterator<String> keys = this.t.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            PreRenderPageConfig preRenderPageConfig = (PreRenderPageConfig) JSONFormatUtils.fromJson(this.t.getJSONObject(next), PreRenderPageConfig.class);
            if (preRenderPageConfig != null) {
                preRenderPageConfig.preRenderUrl = next;
                preRenderPageConfig.refreshTemplate = false;
                PreRenderPageConfig preRenderPageConfig2 = (PreRenderPageConfig) JSONFormatUtils.fromJson(this.f26092a.b(next), PreRenderPageConfig.class);
                if (preRenderPageConfig2 != null && preRenderPageConfig2.version < preRenderPageConfig.version) {
                    preRenderPageConfig.refreshTemplate = true;
                }
                for (String str2 : preRenderPageConfig.supportUrls) {
                    this.v.put(str2, next);
                }
                PLog.logI("Web.PreRenderConfigCenter", String.format("pageConfig: %s ,savedPageConfig: %s", preRenderPageConfig, preRenderPageConfig2), "0");
                this.f26092a.putString(next, JSONFormatUtils.toJson(preRenderPageConfig));
            }
        }
        PLog.logD(com.pushsdk.a.d, "\u0005\u000761T\u0005\u0007%s", "0", this.v);
    }

    private synchronized void x() {
        this.r = null;
        this.s = null;
        this.f26092a.clear();
    }

    public synchronized void b() {
        if (this.u) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000761g", "0");
        this.u = true;
        String b = this.f26092a.b("MMKV_PR_CONFIG_KEY_AS_STRING");
        String H = com.xunmeng.pinduoduo.apollo.a.l().H();
        PLog.logI("Web.PreRenderConfigCenter", "saveVersion : " + b + " ,configCenterVersion : " + H, "0");
        if (!e.c(b, H)) {
            this.f26092a.putString("MMKV_PR_CONFIG_KEY_AS_STRING", H);
            this.f26092a.putBoolean("MMKV_REFRESH_TEMPLATE", false);
        }
        w(com.xunmeng.pinduoduo.apollo.a.l().y("pre_render.pre_render_config_4620", null));
    }

    public synchronized void f() {
        this.v.clear();
        if (!PreRenderUtil.u()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000762E", "0");
            return;
        }
        if (this.t != null && this.t.length() != 0) {
            Iterator<String> keys = this.t.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                PreRenderPageConfig preRenderPageConfig = (PreRenderPageConfig) JSONFormatUtils.fromJson(this.f26092a.b(next), PreRenderPageConfig.class);
                if (preRenderPageConfig != null) {
                    preRenderPageConfig.refreshTemplate = true;
                    for (String str : preRenderPageConfig.supportUrls) {
                        l.I(this.v, str, next);
                    }
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u000763i\u0005\u0007%s", "0", preRenderPageConfig);
                this.f26092a.putString(next, JSONFormatUtils.toJson(preRenderPageConfig));
            }
            PLog.logD(com.pushsdk.a.d, "\u0005\u000763j\u0005\u0007%s", "0", this.v);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000762F", "0");
    }

    public static synchronized PreRenderConfigCenter d() {
        PreRenderConfigCenter preRenderConfigCenter;
        synchronized (PreRenderConfigCenter.class) {
            if (q == null) {
                synchronized (PreRenderConfigCenter.class) {
                    if (q == null) {
                        q = new PreRenderConfigCenter();
                    }
                }
            }
            preRenderConfigCenter = q;
        }
        return preRenderConfigCenter;
    }

    public Map<String, String> c() {
        if (this.v.isEmpty()) {
            b();
        }
        return this.v;
    }

    public String i(String str) {
        if (this.t != null && this.t.length() != 0) {
            Iterator<String> keys = this.t.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (PreRenderUtil.x(str, next)) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000763s\u0005\u0007%s\u0005\u0007%s", "0", str, next);
                    return next;
                }
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u000763T", "0");
            return null;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000763r", "0");
        return null;
    }

    public boolean j(long j) {
        long millis;
        long j2 = 15;
        if (this.s == null) {
            millis = TimeUnit.MINUTES.toMillis(15L);
        } else {
            TimeUnit timeUnit = TimeUnit.MINUTES;
            if (this.s.expireTime != 0) {
                j2 = this.s.expireTime;
            }
            millis = timeUnit.toMillis(j2);
        }
        if (System.currentTimeMillis() > j + millis) {
            return true;
        }
        return false;
    }

    public long l() {
        int i = 10;
        if (this.s == null) {
            return TimeUnit.MINUTES.toMillis(10);
        }
        TimeUnit timeUnit = TimeUnit.MINUTES;
        if (this.s.expireTime != 0) {
            i = this.s.expireTime;
        }
        return timeUnit.toMillis(i);
    }

    public boolean m(PreRenderPageConfig preRenderPageConfig) {
        if (this.s != null && preRenderPageConfig != null) {
            if (!PreRenderUtil.u()) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000763V", "0");
                return false;
            } else if (this.f26092a.getBoolean("MMKV_REFRESH_TEMPLATE", false)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000763W", "0");
                return true;
            } else if (!preRenderPageConfig.refreshTemplate) {
                return false;
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000763X", "0");
                return true;
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000763U", "0");
        return false;
    }

    public void n(PreRenderPageConfig preRenderPageConfig) {
        if (preRenderPageConfig == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000763Y", "0");
            return;
        }
        preRenderPageConfig.refreshTemplate = false;
        PLog.logI("Web.PreRenderConfigCenter", "updatePreRenderPageConfig : " + preRenderPageConfig, "0");
        this.f26092a.putString(preRenderPageConfig.preRenderUrl, JSONFormatUtils.toJson(preRenderPageConfig));
    }

    private PreRenderConfigCenter() {
        com.xunmeng.pinduoduo.apollo.a.l().z(new a());
    }

    public static boolean e(String str) {
        JSONObject optJSONObject;
        boolean z;
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("pre_render.pre_render_config_4620", null);
        if (TextUtils.isEmpty(y)) {
            return false;
        }
        try {
            optJSONObject = new JSONObject(y).optJSONObject("rules");
        } catch (Throwable th) {
            PLog.e("Web.PreRenderConfigCenter", "isOpportunityTempByTempConfig", th);
        }
        if (optJSONObject == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007625", "0");
            return false;
        }
        Iterator<String> keys = optJSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (PreRenderUtil.x(str, next)) {
                PreRenderPageConfig preRenderPageConfig = (PreRenderPageConfig) JSONFormatUtils.fromJson(optJSONObject.getJSONObject(next), PreRenderPageConfig.class);
                if (preRenderPageConfig == null) {
                    return false;
                }
                if (!com.xunmeng.pinduoduo.apollo.a.l().s(preRenderPageConfig.ab, false) && !Boolean.parseBoolean(m.j().y(preRenderPageConfig.monica, "false"))) {
                    z = false;
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000762u\u0005\u0007%s\u0005\u0007%b", "0", str, Boolean.valueOf(z));
                    return z;
                }
                z = true;
                PLog.logI(com.pushsdk.a.d, "\u0005\u000762u\u0005\u0007%s\u0005\u0007%b", "0", str, Boolean.valueOf(z));
                return z;
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000762v\u0005\u0007%s", "0", str);
        return false;
    }

    public PreRenderPageConfig g(String str) {
        String d = PreRenderTemplateControl.a().d(str);
        if (!TextUtils.isEmpty(d)) {
            return h(d);
        }
        if (this.r != null && this.r.has(str)) {
            return h(this.r.optString(str));
        }
        PLog.logD("Web.PreRenderConfigCenter", "templates not contain pageSn : " + str, "0");
        return null;
    }

    public PreRenderPageConfig h(String str) {
        if (!TextUtils.isEmpty(str) && this.f26092a.contains(str)) {
            return (PreRenderPageConfig) JSONFormatUtils.fromJson(this.f26092a.b(str), PreRenderPageConfig.class);
        }
        PLog.logD("Web.PreRenderConfigCenter", "rules not contain templateUrl : " + str, "0");
        return null;
    }

    public boolean k(PreRenderBean preRenderBean) {
        long millis;
        boolean z = false;
        if (TextUtils.equals(preRenderBean.getRenderStatus(), "pre_render_finish")) {
            return false;
        }
        long j = 1;
        if (this.s == null) {
            millis = TimeUnit.MINUTES.toMillis(1L);
        } else {
            TimeUnit timeUnit = TimeUnit.MINUTES;
            if (this.s.waitRenderFinishTime != 0) {
                j = this.s.waitRenderFinishTime;
            }
            millis = timeUnit.toMillis(j);
        }
        if (System.currentTimeMillis() > preRenderBean.getRenderTime() + millis) {
            z = true;
        }
        if (z) {
            PreRenderUtil.g(preRenderBean, 7);
        }
        return z;
    }

    public void o() {
        ThreadPool.getInstance().computeTask(ThreadBiz.Uno, "PreRenderConfigCenter#parseConfigAsync", new Runnable(this) { // from class: com.xunmeng.pinduoduo.web.prerender.config.a

            /* renamed from: a  reason: collision with root package name */
            private final PreRenderConfigCenter f26095a;

            @Override // java.lang.Runnable
            public void run() {
                this.f26095a.p();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26095a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p() {
        w(com.xunmeng.pinduoduo.apollo.a.l().y("pre_render.pre_render_config_4620", null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class GlobalConfig implements Serializable {
        public int expireTime;
        public String logEndTime;
        public int navigateDelayTime;
        public int waitRenderFinishTime;

        private GlobalConfig() {
        }
    }
}
