package com.xunmeng.pinduoduo.lego.v8.g;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.lego.v8.g.g;
import com.xunmeng.pinduoduo.m2.core.ah;
import com.xunmeng.pinduoduo.m2.core.ar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g {
    private static a d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.lego.v8.g.g$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass2 implements com.xunmeng.pinduoduo.lego.dependency.a.a<String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f16876a;
        final /* synthetic */ String b;
        final /* synthetic */ b c;
        final /* synthetic */ String d;
        final /* synthetic */ long e;
        final /* synthetic */ String j;

        /* JADX WARN: Removed duplicated region for block: B:16:0x0067  */
        /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
        @Override // com.xunmeng.pinduoduo.lego.dependency.a.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void f(int r8, java.lang.String r9, java.lang.String r10) {
            /*
                r7 = this;
                r0 = 0
                org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L2e
                r1.<init>()     // Catch: org.json.JSONException -> L2e
                java.lang.String r0 = "body"
                org.json.JSONObject r2 = com.xunmeng.pinduoduo.aop_defensor.k.a(r10)     // Catch: org.json.JSONException -> L2b
                r1.put(r0, r2)     // Catch: org.json.JSONException -> L2b
                java.lang.String r0 = "ok"
                r2 = 200(0xc8, float:2.8E-43)
                if (r8 != r2) goto L17
                r2 = 1
                goto L18
            L17:
                r2 = 0
            L18:
                r1.put(r0, r2)     // Catch: org.json.JSONException -> L2b
                java.lang.String r0 = "status"
                r1.put(r0, r8)     // Catch: org.json.JSONException -> L2b
                java.lang.String r8 = "statusText"
                r1.put(r8, r9)     // Catch: org.json.JSONException -> L2b
                java.lang.String r8 = "text"
                r1.put(r8, r10)     // Catch: org.json.JSONException -> L2b
                goto L33
            L2b:
                r8 = move-exception
                r0 = r1
                goto L2f
            L2e:
                r8 = move-exception
            L2f:
                com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r8)
                r1 = r0
            L33:
                com.xunmeng.pinduoduo.m2.core.ah r8 = com.xunmeng.el.v8.c.a.e(r1)
                java.lang.StringBuilder r10 = new java.lang.StringBuilder
                r10.<init>()
                java.lang.String r0 = "onResponseFailure"
                r10.append(r0)
                r10.append(r9)
                java.lang.String r10 = r10.toString()
                java.lang.String r0 = "Lego-fetchHandler"
                com.xunmeng.pinduoduo.lego.log.d.b(r0, r10)
                com.xunmeng.pinduoduo.lego.dependency.j r10 = com.xunmeng.pinduoduo.lego.dependency.a.g()
                com.xunmeng.pinduoduo.lego.v8.g.i r0 = new com.xunmeng.pinduoduo.lego.v8.g.i
                com.xunmeng.pinduoduo.lego.v8.g.g$b r1 = r7.c
                r0.<init>(r1, r8)
                java.lang.String r8 = "FetchHandlerM2#onErrorWithOriginResponse"
                r10.af(r8, r0)
                com.xunmeng.pinduoduo.lego.v8.e.a r8 = com.xunmeng.pinduoduo.lego.v8.e.a.b()
                boolean r8 = r8.e()
                if (r8 == 0) goto L7d
                java.lang.String r0 = r7.d
                long r1 = java.lang.System.currentTimeMillis()
                long r3 = java.lang.System.currentTimeMillis()
                long r5 = r7.e
                float r3 = com.xunmeng.pinduoduo.lego.v8.e.c.b(r3, r5)
                java.lang.String r4 = r7.j
                r5 = r9
                com.xunmeng.pinduoduo.lego.v8.e.c.f(r0, r1, r3, r4, r5)
            L7d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.lego.v8.g.g.AnonymousClass2.f(int, java.lang.String, java.lang.String):void");
        }

        AnonymousClass2(boolean z, String str, b bVar, String str2, long j, String str3) {
            this.f16876a = z;
            this.b = str;
            this.c = bVar;
            this.d = str2;
            this.e = j;
            this.j = str3;
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
        /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
        @Override // com.xunmeng.pinduoduo.lego.dependency.a.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void g(java.lang.Exception r11) {
            /*
                r10 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "onFailure[Exception]="
                r0.append(r1)
                java.lang.String r1 = ""
                if (r11 == 0) goto L13
                java.lang.String r2 = com.xunmeng.pinduoduo.aop_defensor.l.s(r11)
                goto L14
            L13:
                r2 = r1
            L14:
                r0.append(r2)
                java.lang.String r0 = r0.toString()
                java.lang.String r2 = "Lego-fetchHandler"
                com.xunmeng.pinduoduo.lego.log.d.b(r2, r0)
                r0 = 0
                org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> L46
                r2.<init>()     // Catch: org.json.JSONException -> L46
                java.lang.String r3 = "body"
                r2.put(r3, r0)     // Catch: org.json.JSONException -> L44
                java.lang.String r0 = "ok"
                r3 = 0
                r2.put(r0, r3)     // Catch: org.json.JSONException -> L44
                java.lang.String r0 = "status"
                r3 = -1
                r2.put(r0, r3)     // Catch: org.json.JSONException -> L44
                java.lang.String r0 = "statusText"
                java.lang.String r3 = "NetWorkError"
                r2.put(r0, r3)     // Catch: org.json.JSONException -> L44
                java.lang.String r0 = "text"
                r2.put(r0, r1)     // Catch: org.json.JSONException -> L44
                goto L4d
            L44:
                r0 = move-exception
                goto L4a
            L46:
                r2 = move-exception
                r9 = r2
                r2 = r0
                r0 = r9
            L4a:
                com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r0)
            L4d:
                com.xunmeng.pinduoduo.m2.core.ah r0 = com.xunmeng.el.v8.c.a.e(r2)
                com.xunmeng.pinduoduo.lego.dependency.j r2 = com.xunmeng.pinduoduo.lego.dependency.a.g()
                com.xunmeng.pinduoduo.lego.v8.g.j r3 = new com.xunmeng.pinduoduo.lego.v8.g.j
                com.xunmeng.pinduoduo.lego.v8.g.g$b r4 = r10.c
                r3.<init>(r4, r0)
                java.lang.String r0 = "FetchHandlerM2#onFailure"
                r2.af(r0, r3)
                com.xunmeng.pinduoduo.lego.v8.e.a r0 = com.xunmeng.pinduoduo.lego.v8.e.a.b()
                boolean r0 = r0.e()
                if (r0 == 0) goto L87
                java.lang.String r2 = r10.d
                long r3 = java.lang.System.currentTimeMillis()
                long r5 = java.lang.System.currentTimeMillis()
                long r7 = r10.e
                float r5 = com.xunmeng.pinduoduo.lego.v8.e.c.b(r5, r7)
                java.lang.String r6 = r10.j
                if (r11 == 0) goto L83
                java.lang.String r1 = com.xunmeng.pinduoduo.aop_defensor.l.s(r11)
            L83:
                r7 = r1
                com.xunmeng.pinduoduo.lego.v8.e.c.f(r2, r3, r5, r6, r7)
            L87:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.lego.v8.g.g.AnonymousClass2.g(java.lang.Exception):void");
        }

        @Override // com.xunmeng.pinduoduo.lego.dependency.a.a
        /* renamed from: k */
        public void h(int i, String str) {
            if (this.f16876a) {
                return;
            }
            com.xunmeng.pinduoduo.lego.log.d.h("Lego-fetchHandler", "onResponseSuccess  " + this.b);
            JSONObject jSONObject = new JSONObject();
            try {
                boolean z = true;
                jSONObject.put("body", com.xunmeng.pinduoduo.aop_defensor.k.a(com.xunmeng.pinduoduo.aop_defensor.h.h("{\"value\": %s}", str)).opt("value"));
                if (i != 200) {
                    z = false;
                }
                jSONObject.put("ok", z);
                jSONObject.put("status", i);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
            final ah e2 = com.xunmeng.el.v8.c.a.e(jSONObject);
            com.xunmeng.pinduoduo.lego.dependency.j g = com.xunmeng.pinduoduo.lego.dependency.a.g();
            final b bVar = this.c;
            g.af("FetchHandlerM2#onResponseSuccess", new Runnable(bVar, e2) { // from class: com.xunmeng.pinduoduo.lego.v8.g.h

                /* renamed from: a  reason: collision with root package name */
                private final g.b f16877a;
                private final ah b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f16877a.e(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16877a = bVar;
                    this.b = e2;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.lego.dependency.a.a
        /* renamed from: l */
        public void i(int i, String str, Map<String, String> map, Map<String, Long> map2) {
            if (this.f16876a) {
                com.xunmeng.pinduoduo.lego.log.d.h("Lego-fetchHandler", "onResponseSuccess  " + this.b);
                JSONObject jSONObject = new JSONObject();
                try {
                    boolean z = true;
                    jSONObject.put("body", new JSONObject(String.format("{\"value\": %s}", str)).opt("value"));
                    if (i != 200) {
                        z = false;
                    }
                    jSONObject.put("ok", z);
                    jSONObject.put("status", i);
                    if (map2 != null) {
                        jSONObject.put("perfInfo", new JSONObject(map2));
                    }
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
                final ah e2 = com.xunmeng.el.v8.c.a.e(jSONObject);
                com.xunmeng.pinduoduo.lego.dependency.j g = com.xunmeng.pinduoduo.lego.dependency.a.g();
                final b bVar = this.c;
                g.af("FetchHandlerM2#onResponseSuccess", new Runnable(bVar, e2) { // from class: com.xunmeng.pinduoduo.lego.v8.g.k

                    /* renamed from: a  reason: collision with root package name */
                    private final g.b f16880a;
                    private final ah b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f16880a.e(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f16880a = bVar;
                        this.b = e2;
                    }
                });
            }
            if (com.xunmeng.pinduoduo.lego.v8.e.a.b().e()) {
                com.xunmeng.pinduoduo.lego.v8.e.c.e(this.d, System.currentTimeMillis(), com.xunmeng.pinduoduo.lego.v8.e.c.b(System.currentTimeMillis(), this.e), map, this.j);
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        boolean a(JSONObject jSONObject, b bVar);
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void e(ah ahVar);

        void f(ah ahVar);
    }

    public static void a(final com.xunmeng.el.v8.core.f fVar, final com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
        JSONObject jSONObject = new JSONObject();
        ah n = ar.n(0, fVar);
        if (n.aF == 2) {
            jSONObject.putOpt(BaseFragment.EXTRA_KEY_PUSH_URL, n.aO());
        } else {
            jSONObject = (JSONObject) com.xunmeng.el.v8.c.a.f(n, null);
        }
        JSONObject jSONObject2 = jSONObject;
        final ah aM = ah.aM(ar.n(1, fVar));
        final ah aM2 = ah.aM(ar.n(2, fVar));
        if (com.xunmeng.pinduoduo.m2.core.a.w()) {
            xmg.mobilebase.lego.a.d.a(cVar, jSONObject2, new xmg.mobilebase.lego.a.l(aM), new xmg.mobilebase.lego.a.l(aM2));
            ar.k(fVar);
            return;
        }
        e(cVar, jSONObject2, new b() { // from class: com.xunmeng.pinduoduo.lego.v8.g.g.1
            @Override // com.xunmeng.pinduoduo.lego.v8.g.g.b
            public void e(ah ahVar) {
                try {
                    com.xunmeng.el.v8.core.f.this.Q(aM, new ah[]{ahVar});
                } catch (Exception e) {
                    com.xunmeng.pinduoduo.lego.v8.utils.d bw = cVar.bw();
                    bw.e("Lego-fetchHandler", "onResponseSuccess[Exception]" + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                }
            }

            @Override // com.xunmeng.pinduoduo.lego.v8.g.g.b
            public void f(ah ahVar) {
                try {
                    com.xunmeng.el.v8.core.f.this.Q(aM2, new ah[]{ahVar});
                } catch (Exception e) {
                    com.xunmeng.pinduoduo.lego.v8.utils.d bw = cVar.bw();
                    bw.e("Lego-fetchHandler", "onResponseFailure[Exception]" + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                }
            }
        }, cVar.cF(), cVar.as(), cVar.aU());
        ar.k(fVar);
    }

    public static Map<String, String> b(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object opt = jSONObject.opt(next);
                if (opt != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, next, opt.toString());
                }
            }
        }
        return hashMap;
    }

    private static void e(com.xunmeng.pinduoduo.lego.v8.core.c cVar, JSONObject jSONObject, b bVar, long j, String str, boolean z) {
        long j2;
        a aVar;
        if (com.xunmeng.pinduoduo.lego.dependency.a.g().e() && (aVar = d) != null) {
            if (aVar.a(jSONObject, bVar)) {
                return;
            }
        }
        String optString = jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
        String optString2 = jSONObject.optString("method");
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(optString2, com.pushsdk.a.d)) {
            optString2 = null;
        }
        String str2 = optString2;
        String optString3 = jSONObject.optString("body");
        boolean optBoolean = jSONObject.optBoolean("force_anti_token");
        JSONObject optJSONObject = jSONObject.optJSONObject("headers");
        if (optJSONObject == null) {
            try {
                optJSONObject = new JSONObject();
            } catch (Exception unused) {
            }
        }
        optJSONObject.put("lego-cookie", com.xunmeng.pinduoduo.lego.dependency.a.g().ax());
        JSONObject jSONObject2 = optJSONObject;
        if (jSONObject.has("requestTimeout")) {
            j2 = jSONObject.optLong("requestTimeout", -1L);
        } else {
            j2 = -1;
        }
        String optString4 = jSONObject.optString("sharedKey");
        String optString5 = jSONObject.optString("sharedValue");
        if (com.xunmeng.pinduoduo.lego.v8.e.a.b().e()) {
            com.xunmeng.pinduoduo.lego.v8.e.c.d(optString, System.currentTimeMillis(), com.xunmeng.pinduoduo.lego.v8.e.c.b(System.currentTimeMillis(), j), str);
        }
        com.xunmeng.pinduoduo.lego.dependency.a.g().ae(optString, str2, jSONObject2, false, optString3, false, optBoolean, j2, optString4, optString5, new AnonymousClass2(z, optString, bVar, optString, j, str));
    }

    public static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            Uri parse = Uri.parse(str);
            if (parse == null) {
                return true;
            }
            String host = parse.getHost();
            String scheme = parse.getScheme();
            if (TextUtils.isEmpty(host)) {
                if (TextUtils.isEmpty(scheme)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            com.xunmeng.pinduoduo.lego.log.d.c("Lego-fetchHandler", "isUrlWithoutSchemeAndHost e:%s", Log.getStackTraceString(e));
            return false;
        }
    }
}
