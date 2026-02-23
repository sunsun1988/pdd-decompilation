package com.xunmeng.pinduoduo.event_impl.m;

import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.config.d;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddlivescene.model.GestureAction;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public volatile C0627a f14678a;
    private boolean d;
    private volatile long e;
    private final Map<String, c> f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.event_impl.m.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0627a {
        private final Map<String, List<C0628a>> b;
        private final long c;
        private final long d;

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.event_impl.m.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static class C0628a {
            private JSONArray b;
            private c c;

            public c a() {
                if (com.xunmeng.pinduoduo.event_impl.k.a.c(this.b)) {
                    return this.c;
                }
                return null;
            }

            public C0628a(JSONArray jSONArray, String str, String str2) {
                this.b = jSONArray;
                this.c = new c(str, str2);
            }
        }

        public c a(String str) {
            List list;
            if (str == null || this.c >= this.d || this.b.isEmpty() || (list = (List) l.h(this.b, str)) == null) {
                return null;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis >= this.c && currentTimeMillis < this.d) {
                Iterator V = l.V(list);
                while (V.hasNext()) {
                    c a2 = ((C0628a) V.next()).a();
                    if (a2 != null) {
                        return a2;
                    }
                }
            }
            return null;
        }

        private void e(JSONObject jSONObject, boolean z) {
            if (jSONObject == null) {
                return;
            }
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object opt = jSONObject.opt(next);
                List<C0628a> list = (List) l.h(this.b, next);
                if (list == null || z) {
                    list = new ArrayList<>();
                    l.I(this.b, next, list);
                }
                if (opt instanceof JSONObject) {
                    f(list, (JSONObject) opt);
                } else if (opt instanceof JSONArray) {
                    int i = 0;
                    while (true) {
                        JSONArray jSONArray = (JSONArray) opt;
                        if (i < jSONArray.length()) {
                            f(list, jSONArray.optJSONObject(i));
                            i++;
                        }
                    }
                }
            }
        }

        private void f(List<C0628a> list, JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            JSONArray optJSONArray = jSONObject.optJSONArray("bucket");
            String optString = jSONObject.optString("result");
            String optString2 = jSONObject.optString("suffix");
            if (TextUtils.isEmpty(optString)) {
                return;
            }
            list.add(new C0628a(optJSONArray, optString, optString2));
        }

        private C0627a(String str) {
            this.b = new HashMap();
            JSONObject a2 = com.xunmeng.pinduoduo.event_impl.l.b.a(str);
            this.c = a2.optLong("begin") * 1000;
            this.d = a2.optLong(GestureAction.ACTION_END) * 1000;
            e(a2.optJSONObject("config"), false);
            e(a2.optJSONObject("config_v2"), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final a f14680a = new a();
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public String f14681a;
        public String b;

        public String c() {
            return "_ck_id" + this.b;
        }

        public String d() {
            return "_ck_rid" + this.b;
        }

        public c(String str, String str2) {
            this.f14681a = str;
            if (TextUtils.isEmpty(str2)) {
                this.b = com.pushsdk.a.d;
            } else {
                this.b = str2;
            }
        }
    }

    private void i(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            Object opt = jSONObject.opt(next);
            if (opt instanceof String) {
                l.I(this.f, next, new c((String) opt, null));
            } else if (opt instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) opt;
                JSONObject optJSONObject = jSONArray.optJSONObject(new Random().nextInt(jSONArray.length()));
                if (optJSONObject != null) {
                    String optString = optJSONObject.optString("result");
                    String optString2 = optJSONObject.optString("suffix");
                    if (!TextUtils.isEmpty(optString)) {
                        l.I(this.f, next, new c(optString, optString2));
                    }
                }
            }
        }
    }

    public c c(String str) {
        if (this.e > 0 && l.M(this.f) > 0) {
            c cVar = (c) l.h(this.f, str);
            if (System.currentTimeMillis() > this.e) {
                this.e = 0L;
            } else if (cVar != null) {
                return cVar;
            }
        }
        if (!this.d) {
            return null;
        }
        return this.f14678a.a(str);
    }

    private a() {
        this.e = 0L;
        this.f = new HashMap();
        h();
        g();
    }

    private void g() {
        boolean isFlowControl = AbTest.instance().isFlowControl("stat_validator_6130", false);
        this.d = isFlowControl;
        if (!isFlowControl) {
            return;
        }
        String configuration = Configuration.getInstance().getConfiguration("event_tracker.validator_config", null);
        Logger.logI("Event.Impl.EventDataChecker", "initCheckerConfig:" + configuration, "0");
        this.f14678a = new C0627a(configuration);
        Configuration.getInstance().registerListener("event_tracker.validator_config", new d() { // from class: com.xunmeng.pinduoduo.event_impl.m.a.1
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                a.this.f14678a = new C0627a(str3);
            }
        });
    }

    private void h() {
        JSONObject a2;
        int optInt;
        if (AbTest.instance().isFlowControl("stat_normal_validator_6130", false) && (optInt = (a2 = com.xunmeng.pinduoduo.event_impl.l.b.a(Configuration.getInstance().getConfiguration("event_tracker.normal_validator", null))).optInt("ratio")) > 0 && new Random().nextInt(optInt) == 0) {
            this.e = System.currentTimeMillis() + (a2.optLong(Consts.DURATION) * 1000);
            i(a2.optJSONObject("config"));
            i(a2.optJSONObject("config_v2"));
        }
    }

    public static a b() {
        return b.f14680a;
    }
}
