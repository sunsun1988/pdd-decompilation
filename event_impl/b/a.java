package com.xunmeng.pinduoduo.event_impl.b;

import android.text.TextUtils;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddlivescene.model.GestureAction;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.event.config.EventDomainConfig;
import com.xunmeng.pinduoduo.event.config.EventGeneralConfig;
import com.xunmeng.pinduoduo.event.entity.Event;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private volatile JSONObject g;
    private volatile C0625a h;
    private volatile C0625a i;
    private volatile C0625a j;
    private int k;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.event_impl.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public class C0625a {
        private JSONObject e;
        private long f;
        private long g;

        private C0625a(JSONObject jSONObject, long j, long j2) {
            this.e = jSONObject;
            this.f = j;
            this.g = j2;
        }

        public boolean b() {
            if (this.f == 0 && this.g == 0) {
                return true;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis >= this.f && currentTimeMillis < this.g) {
                return true;
            }
            return false;
        }

        public JSONArray c(String str) {
            JSONObject jSONObject = this.e;
            if (jSONObject == null) {
                return null;
            }
            return jSONObject.optJSONArray(str);
        }

        public JSONObject d(String str) {
            JSONObject jSONObject = this.e;
            if (jSONObject == null) {
                return null;
            }
            return jSONObject.optJSONObject(str);
        }

        public String toString() {
            return "EventConfigModel{config=" + this.e + ", begin=" + this.f + ", end=" + this.g + '}';
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private class b implements com.xunmeng.core.config.d {
        private b() {
        }

        @Override // com.xunmeng.core.config.d
        public void onConfigChanged(final String str, String str2, String str3) {
            ThreadPool.getInstance().ioTask(ThreadBiz.CS, "EventConfigUpdate", new Runnable(str) { // from class: com.xunmeng.pinduoduo.event_impl.b.b

                /* renamed from: a  reason: collision with root package name */
                private final String f14660a;

                @Override // java.lang.Runnable
                public void run() {
                    a.a().f(this.f14660a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14660a = str;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public static final a f14659a = new a();
    }

    private boolean l(JSONArray jSONArray, String str) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            if (l.R(str, jSONArray.optString(i))) {
                return true;
            }
        }
        return false;
    }

    private boolean m(JSONObject jSONObject, Event event) {
        if (jSONObject != null && com.xunmeng.pinduoduo.event_impl.k.a.c(jSONObject.optJSONArray("bucket"))) {
            Iterator<String> keys = jSONObject.keys();
            Map<String, String> a2 = event.a();
            while (keys.hasNext()) {
                String next = keys.next();
                if (!l.R("bucket", next) && !l.R("output", next) && !l(jSONObject.optJSONArray(next), (String) l.h(a2, next))) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public EventDomainConfig b(String str) {
        C0625a c0625a = this.h;
        if (c0625a == null) {
            return null;
        }
        if (!c0625a.b()) {
            c0625a = n();
        }
        JSONObject d = c0625a.d(str);
        if (d == null) {
            return null;
        }
        return com.xunmeng.pinduoduo.event_impl.b.c.a(d);
    }

    public EventGeneralConfig c() {
        return com.xunmeng.pinduoduo.event_impl.b.c.b(this.g);
    }

    public int d(String str, Event event) {
        C0625a c0625a = this.j;
        if (c0625a == null) {
            return 0;
        }
        if (!c0625a.b()) {
            c0625a = r();
        }
        JSONArray c2 = c0625a.c(str);
        if (c2 != null && c2.length() != 0) {
            int length = c2.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = c2.optJSONObject(i);
                if (m(optJSONObject, event) && optJSONObject != null) {
                    if (optJSONObject.has("_sr")) {
                        int optInt = optJSONObject.optInt("_sr");
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073jz\u0005\u0007%d", "0", Integer.valueOf(optInt));
                        Map<String, String> a2 = event.a();
                        l.I(a2, "_sr", optInt + com.pushsdk.a.d);
                    }
                    return optJSONObject.optInt("output", 0);
                }
            }
        }
        return 0;
    }

    public d e(String str, Event event) {
        d dVar = new d(str, 100);
        C0625a c0625a = this.i;
        if (c0625a == null) {
            return dVar;
        }
        if (!c0625a.b()) {
            c0625a = q();
        }
        if (!this.h.b()) {
            com.xunmeng.pinduoduo.event.config.a.a().d();
        }
        JSONArray c2 = c0625a.c(str);
        if (c2 != null && c2.length() != 0) {
            int length = c2.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = c2.optJSONObject(i);
                if (m(optJSONObject, event) && optJSONObject != null) {
                    dVar.d(optJSONObject.optInt("_sr", 100));
                    dVar.b(optJSONObject.optString("output", str));
                    return dVar;
                }
            }
        }
        return dVar;
    }

    public void f(String str) {
        Logger.logI("Event.Impl.EventConfigHelper", "onConfigChanged key=" + str, "0");
        if (l.R("event_tracker.event_domain_config", str)) {
            n();
            com.xunmeng.pinduoduo.event.config.a.a().d();
        } else if (l.R("event_tracker.event_general_config", str)) {
            p();
            com.xunmeng.pinduoduo.event.config.a.a().d();
        } else if (l.R("event_tracker.event_url_rewrite_config", str)) {
            q();
        } else if (l.R("event_tracker.event_priority_config", str)) {
            r();
        }
    }

    private a() {
        this.k = 0;
        this.k = com.xunmeng.pinduoduo.event_impl.k.a.a();
        Logger.logI("Event.Impl.EventConfigHelper", "bucket=" + this.k, "0");
        n();
        Configuration.getInstance().registerListener("event_tracker.event_domain_config", new b());
        p();
        Configuration.getInstance().registerListener("event_tracker.event_general_config", new b());
        q();
        Configuration.getInstance().registerListener("event_tracker.event_url_rewrite_config", new b());
        r();
        Configuration.getInstance().registerListener("event_tracker.event_priority_config", new b());
    }

    private C0625a n() {
        String configuration = Configuration.getInstance().getConfiguration("event_tracker.event_domain_config", null);
        Logger.logI("Event.Impl.EventConfigHelper", "initDomainConfig:" + configuration, "0");
        C0625a o = o("event_tracker.event_domain_config", configuration);
        this.h = o;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073jU\u0005\u0007%s", "0", o);
        return o;
    }

    private C0625a o(String str, String str2) {
        long j;
        long j2;
        long j3;
        long j4;
        JSONObject jSONObject;
        long j5;
        JSONObject jSONObject2;
        long j6;
        if (TextUtils.isEmpty(str2)) {
            return new C0625a(null, 0L, 0L);
        }
        long j7 = Long.MAX_VALUE;
        JSONObject jSONObject3 = null;
        try {
            JSONArray c2 = k.c(str2);
            if (c2 != null && c2.length() > 0) {
                long currentTimeMillis = System.currentTimeMillis();
                int length = c2.length();
                JSONObject jSONObject4 = null;
                long j8 = 0;
                j2 = 0;
                j6 = 0;
                for (int i = 0; i < length; i++) {
                    try {
                        JSONObject optJSONObject = c2.optJSONObject(i);
                        if (optJSONObject != null) {
                            long optLong = optJSONObject.optLong("begin") * 1000;
                            long optLong2 = optJSONObject.optLong(GestureAction.ACTION_END) * 1000;
                            if (optLong == 0 && optLong2 == 0) {
                                jSONObject3 = optJSONObject.optJSONObject("config");
                            } else if (currentTimeMillis >= optLong && currentTimeMillis < optLong2) {
                                jSONObject4 = optJSONObject.optJSONObject("config");
                                j8 = optLong;
                                j2 = optLong2;
                            }
                            if (optLong2 < currentTimeMillis && optLong2 > j6) {
                                j6 = optLong2;
                            }
                            if (optLong > currentTimeMillis && optLong < j7) {
                                j7 = optLong;
                            }
                        }
                    } catch (JSONException e) {
                        e = e;
                        jSONObject3 = jSONObject4;
                        j = j8;
                        Logger.e("Event.Impl.EventConfigHelper", e);
                        jSONObject = jSONObject3;
                        j4 = j;
                        j3 = j2;
                        return new C0625a(jSONObject, j4, j3);
                    }
                }
                jSONObject2 = jSONObject3;
                jSONObject3 = jSONObject4;
                j5 = j8;
            } else {
                j5 = 0;
                jSONObject2 = null;
                j2 = 0;
                j6 = 0;
            }
            if (jSONObject3 == null) {
                jSONObject3 = jSONObject2;
            } else {
                j7 = j2;
                j6 = j5;
            }
            j3 = j7;
            jSONObject = jSONObject3;
            j4 = j6;
        } catch (JSONException e2) {
            e = e2;
            j = 0;
            j2 = 0;
        }
        return new C0625a(jSONObject, j4, j3);
    }

    private void p() {
        String configuration = Configuration.getInstance().getConfiguration("event_tracker.event_general_config", null);
        Logger.logI("Event.Impl.EventConfigHelper", "initGeneralConfig:" + configuration, "0");
        if (TextUtils.isEmpty(configuration)) {
            this.g = null;
            return;
        }
        this.g = com.xunmeng.pinduoduo.event_impl.l.b.a(configuration);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073k5\u0005\u0007%s", "0", this.g);
    }

    private C0625a q() {
        String configuration = Configuration.getInstance().getConfiguration("event_tracker.event_url_rewrite_config", null);
        Logger.logI("Event.Impl.EventConfigHelper", "initUrlRewriteConfig:" + configuration, "0");
        C0625a o = o("event_tracker.event_url_rewrite_config", configuration);
        this.i = o;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073k6\u0005\u0007%s", "0", o);
        return o;
    }

    private C0625a r() {
        String configuration = Configuration.getInstance().getConfiguration("event_tracker.event_priority_config", null);
        Logger.logI("Event.Impl.EventConfigHelper", "initPriorityConfig:" + configuration, "0");
        C0625a o = o("event_tracker.event_priority_config", configuration);
        this.j = o;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073k7\u0005\u0007%s", "0", o);
        return o;
    }

    public static a a() {
        return c.f14659a;
    }
}
