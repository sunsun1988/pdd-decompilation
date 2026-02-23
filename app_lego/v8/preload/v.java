package com.xunmeng.pinduoduo.app_lego.v8.preload;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadFSM;
import com.xunmeng.pinduoduo.app_lego.v8.preload.i;
import com.xunmeng.pinduoduo.app_lego.v8.preload.v;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.lego.v8.utils.promise.LePromise;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class v extends q {
    private final String ap;
    private boolean aq;
    private android.support.v4.util.c<bg> ar;
    private int as;
    private boolean at;
    private String au;
    private boolean av;
    private String aw;
    private JSONArray ax;
    private Boolean ay;

    public static LePromise G(final String str, JSONObject jSONObject, boolean z, String str2, String str3, final com.xunmeng.pinduoduo.lego.v8.core.ao aoVar, final boolean z2, String str4, final com.xunmeng.pinduoduo.lego.v8.utils.d dVar) {
        JSONObject jSONObject2;
        final HashMap hashMap = new HashMap(jSONObject.length());
        if (LegoLDSApolloInstance.isOn("lego_delete_lego_model_5750", true)) {
            jSONObject2 = new JSONObject();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object opt = jSONObject.opt(next);
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(BaseFragment.EXTRA_KEY_PUSH_URL, next)) {
                    opt = jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL).replaceAll("&?_lego_data_model=[^&]*", com.pushsdk.a.d);
                }
                if (opt != null && !com.xunmeng.pinduoduo.aop_defensor.l.R("_lego_data_model", next)) {
                    try {
                        jSONObject2.put(next, opt);
                    } catch (JSONException e) {
                        ThrowableExtension.printStackTrace(e);
                    }
                }
            }
        } else {
            jSONObject2 = jSONObject;
        }
        if (LegoLDSApolloInstance.isOn("lego_opt_lds_request_5750", false)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, BaseFragment.EXTRA_KEY_PUSH_URL, jSONObject2.optString(BaseFragment.EXTRA_KEY_PUSH_URL));
        } else {
            Iterator<String> keys2 = jSONObject2.keys();
            while (keys2.hasNext()) {
                String next2 = keys2.next();
                Object opt2 = jSONObject2.opt(next2);
                if (opt2 != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, next2, opt2.toString());
                }
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "cached_version", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "bundle_hash", str3);
        }
        if (z) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "disable_ssr", "1");
        }
        hashMap.remove("lego_index_data");
        String optString = com.xunmeng.pinduoduo.lego.dependency.a.g().e() ? jSONObject2.optString("lego_ssr_local") : null;
        if (!TextUtils.isEmpty(optString)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "lego_ssr_local", optString);
        }
        aoVar.b = System.currentTimeMillis();
        dVar.i("LegoV8LDSHolder", "LegoV8LDSHolder requestGetConfig: " + str + ", " + str2 + ", " + str3);
        final String a2 = com.xunmeng.pinduoduo.lego.v8.e.c.a();
        if (com.xunmeng.pinduoduo.lego.v8.e.a.b().e()) {
            com.xunmeng.pinduoduo.lego.v8.e.c.d(str, System.currentTimeMillis(), 0.0f, a2);
        }
        if (!TextUtils.isEmpty(str4)) {
            aoVar.R = 1.0f;
            dVar.i("lego_load_process", "hasCsPreloadKey:" + str4);
            if (i.a.d(str4)) {
                dVar.i("lego_load_process", "hit cs preload, start readFile, key:" + str4);
                return LePromise.r(aF(str4, aoVar, dVar));
            }
        }
        return LePromise.r(new com.xunmeng.pinduoduo.lego.v8.utils.promise.p(str, hashMap, z2, dVar, aoVar, a2) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.bd

            /* renamed from: a  reason: collision with root package name */
            private final String f7542a;
            private final Map b;
            private final boolean d;
            private final com.xunmeng.pinduoduo.lego.v8.utils.d e;
            private final com.xunmeng.pinduoduo.lego.v8.core.ao f;
            private final String g;

            @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.p
            public void c(LePromise lePromise) {
                com.xunmeng.pinduoduo.lego.dependency.a.g().S(r0, this.b, this.d, new com.xunmeng.pinduoduo.lego.dependency.a.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.v.2
                    @Override // com.xunmeng.pinduoduo.lego.dependency.a.a
                    public void f(int i, String str5, String str6) {
                        com.xunmeng.pinduoduo.lego.v8.utils.d dVar2 = r2;
                        dVar2.e("LegoV8LDSHolder", "LegoV8LDSHolder requestGetConfig onResponseError: " + r3 + ", code=" + i + ", " + str5);
                        LePromise.this.h(Integer.valueOf(i));
                        if (com.xunmeng.pinduoduo.lego.v8.e.a.b().e()) {
                            com.xunmeng.pinduoduo.lego.v8.e.c.f(r3, System.currentTimeMillis(), ((float) (System.currentTimeMillis() - r4.b)) / 1000.0f, r5, str5);
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.lego.dependency.a.a
                    public void g(Exception exc) {
                        String str5;
                        com.xunmeng.pinduoduo.lego.v8.utils.d dVar2 = r2;
                        dVar2.e("LegoV8LDSHolder", "LegoV8LDSHolder requestGetConfig onFailure: " + r3, exc);
                        LePromise.this.h(null);
                        if (com.xunmeng.pinduoduo.lego.v8.e.a.b().e()) {
                            String str6 = r3;
                            long currentTimeMillis = System.currentTimeMillis();
                            float currentTimeMillis2 = ((float) (System.currentTimeMillis() - r4.b)) / 1000.0f;
                            String str7 = r5;
                            if (exc != null) {
                                str5 = com.xunmeng.pinduoduo.aop_defensor.l.s(exc);
                            } else {
                                str5 = com.pushsdk.a.d;
                            }
                            com.xunmeng.pinduoduo.lego.v8.e.c.f(str6, currentTimeMillis, currentTimeMillis2, str7, str5);
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.lego.dependency.a.a
                    /* renamed from: j */
                    public void h(int i, JSONObject jSONObject3) {
                        LePromise.this.g(jSONObject3);
                    }

                    @Override // com.xunmeng.pinduoduo.lego.dependency.a.a
                    /* renamed from: k */
                    public void i(int i, JSONObject jSONObject3, Map<String, String> map, Map<String, Long> map2) {
                        if (com.xunmeng.pinduoduo.lego.v8.e.a.b().e()) {
                            com.xunmeng.pinduoduo.lego.v8.e.c.e(r3, System.currentTimeMillis(), ((float) (System.currentTimeMillis() - r4.b)) / 1000.0f, map, r5);
                        }
                    }
                }, this.f);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7542a = str;
                this.b = hashMap;
                this.d = z2;
                this.e = dVar;
                this.f = aoVar;
                this.g = a2;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.q, com.xunmeng.pinduoduo.app_lego.v8.preload.bq
    public void A() {
        this.at = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        String f7580a;
        String b;
        String c;
        long d;
        g e;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(g gVar, String str, String str2, String str3, long j) {
            this.f7580a = null;
            this.b = null;
            this.c = null;
            this.d = 0L;
            this.e = gVar;
            this.f7580a = str;
            this.b = str3;
            this.c = str2;
            this.d = j;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void I(String str, com.xunmeng.pinduoduo.lego.v8.utils.d dVar, final com.xunmeng.pinduoduo.lego.v8.core.ao aoVar, final LePromise lePromise) {
        String str2 = (String) i.a.b(str, com.pushsdk.a.d).first;
        if (i.a.d(str)) {
            dVar.i("lego_load_process", "delete cs preload file");
            i.a.c(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            try {
                final JSONObject jSONObject = new JSONObject(str2);
                dVar.i("lego_load_process", "read cs preload file success");
                com.xunmeng.pinduoduo.lego.dependency.a.g().af("LegoV8LDSHolder#postFile", new Runnable(aoVar, lePromise, jSONObject) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.y

                    /* renamed from: a  reason: collision with root package name */
                    private final com.xunmeng.pinduoduo.lego.v8.core.ao f7581a;
                    private final LePromise b;
                    private final JSONObject c;

                    @Override // java.lang.Runnable
                    public void run() {
                        v.L(this.f7581a, this.b, this.c);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7581a = aoVar;
                        this.b = lePromise;
                        this.c = jSONObject;
                    }
                });
                return;
            } catch (Exception unused) {
                dVar.i("lego_load_process", "cs preload file is not a json");
                com.xunmeng.pinduoduo.lego.dependency.a.g().af("LegoV8LDSHolder#postFile", new Runnable(lePromise) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.z

                    /* renamed from: a  reason: collision with root package name */
                    private final LePromise f7582a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f7582a.h(new Pair(Long.valueOf(System.currentTimeMillis()), "csReadError"));
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7582a = lePromise;
                    }
                });
                return;
            }
        }
        com.xunmeng.pinduoduo.lego.dependency.a.g().af("LegoV8LDSHolder#postFile", new Runnable(lePromise) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.aa

            /* renamed from: a  reason: collision with root package name */
            private final LePromise f7535a;

            @Override // java.lang.Runnable
            public void run() {
                this.f7535a.h(new Pair(Long.valueOf(System.currentTimeMillis()), "csReadError"));
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7535a = lePromise;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void L(com.xunmeng.pinduoduo.lego.v8.core.ao aoVar, LePromise lePromise, JSONObject jSONObject) {
        aoVar.S = 1.0f;
        lePromise.g(jSONObject);
    }

    private String aC() {
        if (TextUtils.isEmpty(this.aw)) {
            this.aw = com.xunmeng.pinduoduo.lego.dependency.a.g().v("lego_faasdowngrade_cdn_domain", "static-cross.pddpic.com");
            PLog.logI("LegoV8LDSHolder", "lego_faasdowngrade_cdn_domain = " + this.aw, "0");
        }
        return this.aw;
    }

    private JSONArray aD() {
        if (this.ax == null) {
            try {
                String v = com.xunmeng.pinduoduo.lego.dependency.a.g().v("lego_faasdowngrade_codes", "[]");
                PLog.logI("LegoV8LDSHolder", "lego_faasdowngrade_codes = " + v, "0");
                this.ax = new JSONArray(v);
            } catch (Exception e) {
                PLog.e("LegoV8LDSHolder", "lego_faasdowngrade_codes 反序列化失败", e);
            }
        }
        return this.ax;
    }

    private static List<LePromise> aE(List<String> list, JSONObject jSONObject, final com.xunmeng.pinduoduo.lego.v8.utils.d dVar) {
        final HashMap hashMap = new HashMap(jSONObject.length());
        if (LegoLDSApolloInstance.isOn("lego_delete_lego_model_5750", true)) {
            JSONObject jSONObject2 = new JSONObject();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object opt = jSONObject.opt(next);
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(BaseFragment.EXTRA_KEY_PUSH_URL, next)) {
                    opt = jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL).replaceAll("&?_lego_data_model=[^&]*", com.pushsdk.a.d);
                }
                if (opt != null && !com.xunmeng.pinduoduo.aop_defensor.l.R("_lego_data_model", next)) {
                    try {
                        jSONObject2.put(next, opt);
                    } catch (JSONException e) {
                        ThrowableExtension.printStackTrace(e);
                    }
                }
            }
            jSONObject = jSONObject2;
        }
        if (LegoLDSApolloInstance.isOn("lego_opt_lds_request_5750", false)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, BaseFragment.EXTRA_KEY_PUSH_URL, jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL));
        } else {
            Iterator<String> keys2 = jSONObject.keys();
            while (keys2.hasNext()) {
                String next2 = keys2.next();
                Object opt2 = jSONObject.opt(next2);
                if (opt2 != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, next2, opt2.toString());
                }
            }
        }
        hashMap.remove("lego_ssr_local");
        hashMap.remove("lego_index_data");
        ArrayList arrayList = new ArrayList(com.xunmeng.pinduoduo.aop_defensor.l.u(list));
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            final String str = (String) V.next();
            dVar.i("LegoV8LDSHolder", "LegoV8LDSHolder requestGetData: " + str);
            final JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.putOpt("api", str);
            } catch (Exception e2) {
                ThrowableExtension.printStackTrace(e2);
            }
            arrayList.add(LePromise.r(new com.xunmeng.pinduoduo.lego.v8.utils.promise.p(str, hashMap, dVar, jSONObject3) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.bc

                /* renamed from: a  reason: collision with root package name */
                private final String f7541a;
                private final Map b;
                private final com.xunmeng.pinduoduo.lego.v8.utils.d d;
                private final JSONObject e;

                @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.p
                public void c(LePromise lePromise) {
                    com.xunmeng.pinduoduo.lego.dependency.a.g().S(r0, this.b, true, new com.xunmeng.pinduoduo.lego.dependency.a.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.v.1
                        @Override // com.xunmeng.pinduoduo.lego.dependency.a.a
                        /* renamed from: e */
                        public void h(int i, JSONObject jSONObject4) {
                            com.xunmeng.pinduoduo.lego.v8.utils.d dVar2 = com.xunmeng.pinduoduo.lego.v8.utils.d.this;
                            dVar2.i("LegoV8LDSHolder", "LegoV8LDSHolder requestGetData onResponseSuccess: " + r2 + ", code=" + i);
                            try {
                                r3.putOpt(Consts.ERRPR_CODE, Integer.valueOf(i));
                                r3.putOpt(Consts.ERROR_MSG, null);
                            } catch (Exception e3) {
                                ThrowableExtension.printStackTrace(e3);
                            }
                            lePromise.g(new Pair(jSONObject4, r3));
                        }

                        @Override // com.xunmeng.pinduoduo.lego.dependency.a.a
                        public void f(int i, String str2, String str3) {
                            com.xunmeng.pinduoduo.lego.v8.utils.d dVar2 = com.xunmeng.pinduoduo.lego.v8.utils.d.this;
                            dVar2.e("LegoV8LDSHolder", "LegoV8LDSHolder requestGetData onResponseError: " + r2 + ", code=" + i + ", " + str2);
                            try {
                                r3.putOpt(Consts.ERRPR_CODE, Integer.valueOf(i));
                                r3.putOpt(Consts.ERROR_MSG, str2);
                            } catch (Exception e3) {
                                ThrowableExtension.printStackTrace(e3);
                            }
                            lePromise.g(new Pair(null, r3));
                        }

                        @Override // com.xunmeng.pinduoduo.lego.dependency.a.a
                        public void g(Exception exc) {
                            String str2;
                            com.xunmeng.pinduoduo.lego.v8.utils.d dVar2 = com.xunmeng.pinduoduo.lego.v8.utils.d.this;
                            dVar2.e("LegoV8LDSHolder", "LegoV8LDSHolder requestGetData onFailure: " + r2, exc);
                            try {
                                JSONObject jSONObject4 = r3;
                                if (exc != null) {
                                    str2 = exc.getMessage();
                                } else {
                                    str2 = "request failed";
                                }
                                jSONObject4.putOpt(Consts.ERROR_MSG, str2);
                            } catch (Exception e3) {
                                ThrowableExtension.printStackTrace(e3);
                            }
                            lePromise.g(new Pair(null, r3));
                        }

                        @Override // com.xunmeng.pinduoduo.lego.dependency.a.a
                        public void i(int i, JSONObject jSONObject4, Map map, Map map2) {
                            com.xunmeng.pinduoduo.lego.dependency.a.b.a(this, i, jSONObject4, map, map2);
                        }
                    }, null);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7541a = str;
                    this.b = hashMap;
                    this.d = dVar;
                    this.e = jSONObject3;
                }
            }));
        }
        return arrayList;
    }

    private static com.xunmeng.pinduoduo.lego.v8.utils.promise.p aF(final String str, final com.xunmeng.pinduoduo.lego.v8.core.ao aoVar, final com.xunmeng.pinduoduo.lego.v8.utils.d dVar) {
        return new com.xunmeng.pinduoduo.lego.v8.utils.promise.p(str, dVar, aoVar) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.be

            /* renamed from: a  reason: collision with root package name */
            private final String f7543a;
            private final com.xunmeng.pinduoduo.lego.v8.utils.d b;
            private final com.xunmeng.pinduoduo.lego.v8.core.ao d;

            @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.p
            public void c(LePromise lePromise) {
                com.xunmeng.pinduoduo.lego.dependency.a.g().r("LegoV8LDSHolder#getFile", new Runnable(this.f7543a, this.b, this.d, lePromise) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.bf

                    /* renamed from: a  reason: collision with root package name */
                    private final String f7544a;
                    private final com.xunmeng.pinduoduo.lego.v8.utils.d b;
                    private final com.xunmeng.pinduoduo.lego.v8.core.ao c;
                    private final LePromise d;

                    @Override // java.lang.Runnable
                    public void run() {
                        v.I(this.f7544a, this.b, this.c, this.d);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7544a = r1;
                        this.b = r2;
                        this.c = r3;
                        this.d = lePromise;
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7543a = str;
                this.b = dVar;
                this.d = aoVar;
            }
        };
    }

    private a aG(boolean z, int i, com.xunmeng.pinduoduo.lego.v8.core.ao aoVar, com.xunmeng.pinduoduo.lego.v8.utils.d dVar) {
        Pair<Long, g> k = i.l().k(this.ap, z, i, aoVar, this.i, dVar);
        g gVar = (g) k.second;
        if (gVar != null) {
            return new a((g) k.second, gVar.f, gVar.g, gVar.h, com.xunmeng.pinduoduo.aop_defensor.p.c((Long) k.first));
        }
        return new a(null, null, null, null, com.xunmeng.pinduoduo.aop_defensor.p.c((Long) k.first));
    }

    private boolean az() {
        if (this.ay == null) {
            this.ay = Boolean.valueOf(com.xunmeng.pinduoduo.lego.v8.utils.k.d("ab_lego_android_use_faas_downgrade_6690", false));
            PLog.logI("LegoV8LDSHolder", "ab_lego_android_use_faas_downgrade_6690 = " + this.ay, "0");
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(this.ay);
    }

    protected void B(String str, boolean z) {
        android.support.v4.util.c<bg> cVar;
        this.d.e = str;
        this.d.i = true;
        if (z) {
            this.d.d = str;
        }
        com.xunmeng.pinduoduo.lego.v8.core.ao aoVar = this.h;
        bg bgVar = this.d;
        long currentTimeMillis = System.currentTimeMillis();
        bgVar.j = currentTimeMillis;
        aoVar.c = currentTimeMillis;
        k();
        if (this.aq && (cVar = this.ar) != null) {
            cVar.accept(this.d);
        }
        com.xunmeng.pinduoduo.lego.v8.utils.d dVar = this.g;
        dVar.i("LegoV8LDSHolder", "onSSRVersion: " + str + ", reset=" + z);
    }

    public void C(boolean z, android.support.v4.util.c<bg> cVar) {
        this.aq = z;
        this.ar = cVar;
    }

    public void D(String str) {
        PLog.logI("LegoV8LDSHolder", "set csPreloadKey:" + str, "0");
        this.au = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x032b A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0235 A[Catch: Exception -> 0x02e6, TryCatch #0 {Exception -> 0x02e6, blocks: (B:43:0x01da, B:45:0x01de, B:47:0x01e2, B:49:0x01ed, B:51:0x0203, B:53:0x020b, B:55:0x0211, B:62:0x021d, B:64:0x0221, B:66:0x0225, B:68:0x0229, B:72:0x0231, B:74:0x0235, B:81:0x0249, B:84:0x0251, B:75:0x023a, B:79:0x0242), top: B:110:0x01da }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x023a A[Catch: Exception -> 0x02e6, TryCatch #0 {Exception -> 0x02e6, blocks: (B:43:0x01da, B:45:0x01de, B:47:0x01e2, B:49:0x01ed, B:51:0x0203, B:53:0x020b, B:55:0x0211, B:62:0x021d, B:64:0x0221, B:66:0x0225, B:68:0x0229, B:72:0x0231, B:74:0x0235, B:81:0x0249, B:84:0x0251, B:75:0x023a, B:79:0x0242), top: B:110:0x01da }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0249 A[Catch: Exception -> 0x02e6, TRY_LEAVE, TryCatch #0 {Exception -> 0x02e6, blocks: (B:43:0x01da, B:45:0x01de, B:47:0x01e2, B:49:0x01ed, B:51:0x0203, B:53:0x020b, B:55:0x0211, B:62:0x021d, B:64:0x0221, B:66:0x0225, B:68:0x0229, B:72:0x0231, B:74:0x0235, B:81:0x0249, B:84:0x0251, B:75:0x023a, B:79:0x0242), top: B:110:0x01da }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02c8  */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.xunmeng.pinduoduo.lego.v8.utils.d] */
    /* JADX WARN: Type inference failed for: r15v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.bq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean E(org.json.JSONObject r24) {
        /*
            Method dump skipped, instructions count: 813
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_lego.v8.preload.v.E(org.json.JSONObject):boolean");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ bh O(long j, a aVar, g gVar) {
        try {
            return q(gVar, this.b, this.ap, j, aVar.d, this.c, this.g, this.h, true);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void P(int i, Object obj) {
        this.d.l = 4;
        this.g.i("LegoV8LDSHolder", "本地缓存直起，lib准备失败");
        if (i != this.as) {
            this.g.i("LegoV8LDSHolder", "异步lib ready，但是发生了force reset");
        } else {
            this.e.a(LegoV8LoadFSM.LoadEvent.BUNDLE_FAIL, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Q(int i, g gVar, JSONObject jSONObject, final long j, final a aVar, Object obj) {
        int i2;
        this.g.i("LegoV8LDSHolder", "本地缓存直起，lib准备成功");
        if (i != this.as) {
            this.g.i("LegoV8LDSHolder", "异步lib ready，但是发生了force reset");
            return;
        }
        bg bgVar = this.d;
        if (gVar.y.j()) {
            i2 = 1;
        } else {
            i2 = 4;
        }
        bgVar.l = i2;
        if (this.e.a(LegoV8LoadFSM.LoadEvent.BUNDLE_READY_EVENT, new LegoV8LoadFSM.b(gVar, jSONObject, new LegoV8LoadFSM.c(this, j, aVar) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.ab
            private final v b;
            private final long c;
            private final v.a d;

            @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadFSM.c
            public bh a(g gVar2) {
                return this.b.R(this.c, this.d, gVar2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = j;
                this.d = aVar;
            }
        }))) {
            i.l().h(this.ap);
            com.xunmeng.pinduoduo.lego.v8.core.a o = o();
            Context p = p();
            o.f(null, p, 101006, "bundle to vm fail, ssrPath: " + this.ap);
            return;
        }
        l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ bh R(long j, a aVar, g gVar) {
        try {
            return q(gVar, this.b, this.ap, j, aVar.d, this.c, this.g, this.h, true);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void S(final a aVar, final JSONObject jSONObject, Object obj) {
        JSONObject aA;
        this.h.Q = SystemClock.elapsedRealtime() - this.h.P;
        this.h.t = System.currentTimeMillis();
        this.g.i("lego_load_process", "start lds error");
        if (!this.aq) {
            this.e.a(LegoV8LoadFSM.LoadEvent.DATA_EVENT, new JSONObject());
            boolean z = obj instanceof Integer;
            if (z && (aA = aA()) != null) {
                int optInt = aA.optInt(obj.toString(), -1);
                String str = "lds api fail: " + this.ap + " http_code: " + obj;
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, BaseFragment.EXTRA_KEY_PUSH_URL, this.b);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "lego_ssr_api", this.ap);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "http_code", obj.toString());
                PLog.logE("LegoV8LDSHolder", str, "0");
                com.xunmeng.pinduoduo.lego.dependency.a.g().ad(null, 100032, null, Integer.valueOf(optInt), str, this.b, str, hashMap, null, null, null);
            }
            if (z && az() && aB(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) obj))) {
                this.g.i("lego_load_process", "start lds downgrade");
                String h = com.xunmeng.pinduoduo.aop_defensor.h.h("https://%s/lgdownfs/default/%s.lego", aC(), i.x(this.ap));
                LePromise k = n(h, true).k(new com.xunmeng.pinduoduo.lego.v8.utils.promise.r(this) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.ac

                    /* renamed from: a  reason: collision with root package name */
                    private final v f7536a;

                    @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.r
                    public Object c(Object obj2) {
                        return this.f7536a.X(obj2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7536a = this;
                    }
                });
                final HashMap hashMap2 = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "lego_ssr_api", this.ap);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "err_code", obj.toString());
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "cdn_url", h);
                k.m(new com.xunmeng.pinduoduo.lego.v8.utils.promise.t(this, hashMap2, aVar) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.ad
                    private final v b;
                    private final Map c;
                    private final v.a d;

                    @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.t
                    public void a(Object obj2) {
                        this.b.W(this.c, this.d, obj2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = hashMap2;
                        this.d = aVar;
                    }
                }, new com.xunmeng.pinduoduo.lego.v8.utils.promise.t(this, hashMap2) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.ae
                    private final v b;
                    private final Map c;

                    @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.t
                    public void a(Object obj2) {
                        this.b.V(this.c, obj2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = hashMap2;
                    }
                });
                k.m(new com.xunmeng.pinduoduo.lego.v8.utils.promise.t(this, jSONObject) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.af
                    private final v b;
                    private final JSONObject c;

                    @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.t
                    public void a(Object obj2) {
                        this.b.U(this.c, obj2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = jSONObject;
                    }
                }, new com.xunmeng.pinduoduo.lego.v8.utils.promise.t(this) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.ag
                    private final v b;

                    @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.t
                    public void a(Object obj2) {
                        this.b.T(obj2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
                this.g.i("lego_load_process", "end lds downgrade");
            } else {
                B(com.pushsdk.a.d, false);
                this.e.a(LegoV8LoadFSM.LoadEvent.BUNDLE_FAIL, false);
            }
        }
        this.g.e("LegoV8LDSHolder", "startProcess.requestGetConfig error");
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap4, "le_v8_get_config_failed", 1L);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "lego_ssr_api", this.ap);
        com.xunmeng.pinduoduo.lego.dependency.a.g().ab(10278L, hashMap3, null, hashMap4, null, null, null);
        this.g.i("lego_load_process", "end lds error");
        this.h.u = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void T(Object obj) {
        this.e.a(LegoV8LoadFSM.LoadEvent.BUNDLE_FAIL, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void U(JSONObject jSONObject, Object obj) {
        this.g.i("lego_load_process", "start downgrade BUNDLE_READY_EVENT");
        boolean a2 = this.e.a(LegoV8LoadFSM.LoadEvent.BUNDLE_READY_EVENT, new LegoV8LoadFSM.b((g) obj, jSONObject, new LegoV8LoadFSM.c(this) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.ah
            private final v b;

            @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadFSM.c
            public bh a(g gVar) {
                return this.b.v(gVar);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }));
        this.g.i("lego_load_process", "end downgrade BUNDLE_READY_EVENT");
        if (a2) {
            i.l().h(this.ap);
            com.xunmeng.pinduoduo.lego.v8.core.a o = o();
            Context p = p();
            o.f(null, p, 101006, "bundle to vm fail, ssrPath: " + this.ap);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void V(Map map, Object obj) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "status", "downgrade_failed");
        com.xunmeng.pinduoduo.lego.dependency.a.g().ab(91271L, map, null, null, null, null, null);
        B(com.pushsdk.a.d, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void W(Map map, a aVar, Object obj) {
        boolean z;
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "status", "downgrade_success");
        com.xunmeng.pinduoduo.lego.dependency.a.g().ab(91271L, map, null, null, null, null, null);
        String str = ((g) obj).f;
        if (aVar.e != null && !aVar.e.q) {
            z = false;
        } else {
            z = true;
        }
        B(str, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object X(Object obj) {
        return u((o) obj, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x034e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ void Y(long r20, final com.xunmeng.pinduoduo.app_lego.v8.preload.v.a r22, final org.json.JSONObject r23, java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 932
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_lego.v8.preload.v.Y(long, com.xunmeng.pinduoduo.app_lego.v8.preload.v$a, org.json.JSONObject, java.lang.Object):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Z(Object obj) {
        this.e.a(LegoV8LoadFSM.LoadEvent.BUNDLE_FAIL, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aa(JSONObject jSONObject, Object obj) {
        this.g.i("lego_load_process", "start real BUNDLE_READY_EVENT");
        boolean a2 = this.e.a(LegoV8LoadFSM.LoadEvent.BUNDLE_READY_EVENT, new LegoV8LoadFSM.b((g) obj, jSONObject, new LegoV8LoadFSM.c(this) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.az
            private final v b;

            @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadFSM.c
            public bh a(g gVar) {
                return this.b.v(gVar);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }));
        this.g.i("lego_load_process", "end real BUNDLE_READY_EVENT");
        if (a2) {
            i.l().h(this.ap);
            com.xunmeng.pinduoduo.lego.v8.core.a o = o();
            Context p = p();
            o.f(null, p, 101006, "bundle to vm fail, ssrPath: " + this.ap);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ab(boolean z, Object obj) {
        B(com.pushsdk.a.d, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object ad(Object obj) {
        return t((o) obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ae(Object obj) {
        B(com.pushsdk.a.d, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ag(Object obj) {
        B(com.pushsdk.a.d, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object ai(Object obj) {
        return t((o) obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aj(Object obj) {
        this.d.d = ((g) obj).f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object ak(Object obj) {
        return t((o) obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void al(boolean z, Object obj) {
        B(com.pushsdk.a.d, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object an(Object obj) {
        return t((o) obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ao(Object obj) {
        this.g.i("lego_load_process", "start getData response");
        this.e.a(LegoV8LoadFSM.LoadEvent.DATA_EVENT2, obj);
        this.g.i("lego_load_process", "end getData response");
    }

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.q
    protected void r(String str) {
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(str)) {
            str = "unknown reason";
        }
        sb.append(str);
        sb.append(" ssrPath=");
        sb.append(this.ap);
        String sb2 = sb.toString();
        this.g.e("LegoV8LDSHolder", sb2);
        i.l().h(this.ap);
        o().f(null, p(), 101003, sb2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(String str, String str2, String str3, String str4) {
        super(str2, str3, str4);
        this.aq = false;
        this.as = 0;
        this.av = false;
        if (!TextUtils.isEmpty(str)) {
            this.ap = str;
            this.g.g(str);
            return;
        }
        throw com.xunmeng.el.v8.function.d.c("LegoV8LDSHolder", com.xunmeng.pinduoduo.aop_defensor.h.h("invalid parameters, ssrPath: %s", str));
    }

    private JSONObject aA() {
        String v = com.xunmeng.pinduoduo.lego.dependency.a.g().v("lego.lds_api_error_code", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(v)) {
            try {
                return new JSONObject(v);
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    private boolean aB(int i) {
        JSONArray aD = aD();
        if (aD == null) {
            return false;
        }
        int length = aD.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (i == aD.optInt(i2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ac(long j, boolean z, a aVar, Object obj) {
        boolean z2;
        g gVar = (g) obj;
        i.l().g(this.ap, gVar, j);
        String str = gVar.f;
        if (!z && aVar.e != null && !aVar.e.q) {
            z2 = false;
        } else {
            z2 = true;
        }
        B(str, z2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void af(long j, Object obj) {
        i.l().g(this.ap, (g) obj, j);
        B(com.pushsdk.a.d, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ah(long j, Object obj) {
        g gVar = (g) obj;
        i.l().g(this.ap, gVar, j);
        B(gVar.f, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void am(long j, boolean z, a aVar, Object obj) {
        boolean z2;
        g gVar = (g) obj;
        i.l().g(this.ap, gVar, j);
        String str = gVar.f;
        if (!z && aVar.e != null && !aVar.e.q) {
            z2 = false;
        } else {
            z2 = true;
        }
        B(str, z2);
    }

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.bq
    public int F() {
        return 3;
    }

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.q, com.xunmeng.pinduoduo.app_lego.v8.preload.bq
    public String s() {
        return this.ap;
    }
}
