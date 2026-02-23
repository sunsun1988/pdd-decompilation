package com.xunmeng.pinduoduo.lego.a;

import android.net.Uri;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.lego.v8.core.ao;
import com.xunmeng.pinduoduo.lego.v8.g.g;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static String a(String str, Map<String, String> map) {
        String str2;
        String str3;
        if (str != null && str.startsWith("http")) {
            return str;
        }
        if (map != null) {
            str2 = map.remove("lego_ssr_local");
        } else {
            str2 = null;
        }
        if (TextUtils.isEmpty(str2)) {
            str3 = com.xunmeng.pinduoduo.t.a.C(str, null);
        } else {
            str3 = str2 + str;
        }
        if (map != null && l.M(map) > 0) {
            Uri.Builder buildUpon = r.a(str3).buildUpon();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                buildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
            }
            return buildUpon.build().toString();
        }
        return str3;
    }

    public static void b(String str, Map<String, String> map, boolean z, final com.xunmeng.pinduoduo.lego.dependency.a.a<JSONObject> aVar, final ao aoVar) {
        HttpCall.Builder d = d(a(str, map), "GET", null, new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.lego.a.b.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                com.xunmeng.pinduoduo.lego.dependency.a.a.this.h(i, jSONObject);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, JSONObject jSONObject, com.xunmeng.pinduoduo.basekit.http.c.a aVar2) {
                Map<String, String> hashMap;
                ao aoVar2;
                if (aVar2 != null && (aoVar2 = aoVar) != null) {
                    aoVar2.L = aVar2.e();
                    aoVar.M = aVar2.f();
                    aoVar.N = aVar2.d();
                    aoVar.O = aVar2.g();
                }
                super.onResponseSuccess(i, (int) jSONObject, aVar2);
                if (com.xunmeng.pinduoduo.lego.v8.e.a.b().e()) {
                    com.xunmeng.pinduoduo.lego.dependency.a.a aVar3 = com.xunmeng.pinduoduo.lego.dependency.a.a.this;
                    if (aVar2 != null) {
                        hashMap = aVar2.f8749a;
                    } else {
                        hashMap = new HashMap<>();
                    }
                    aVar3.i(i, jSONObject, hashMap, null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                com.xunmeng.pinduoduo.lego.dependency.a.a.this.g(exc);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                String httpError2;
                super.onResponseError(i, httpError);
                com.xunmeng.pinduoduo.lego.dependency.a.a aVar2 = com.xunmeng.pinduoduo.lego.dependency.a.a.this;
                if (httpError == null) {
                    httpError2 = "null";
                } else {
                    httpError2 = httpError.toString();
                }
                aVar2.f(i, httpError2, null);
            }
        }, map.containsKey("disable_ssr"));
        d.callbackOnMain(z);
        d.build().execute();
    }

    private static HttpCall.Builder d(String str, String str2, String str3, CMTCallback cMTCallback, boolean z) {
        com.xunmeng.pinduoduo.lego.log.d.f("LegoRequestModel", "wrapRequest: " + str);
        HashMap<String, String> c = com.xunmeng.pinduoduo.t.a.c();
        if (z) {
            l.K(c, "disable_ssr", "1");
        }
        l.K(c, "lego-cookie", com.xunmeng.pinduoduo.lego.dependency.a.g().ax());
        return HttpCall.get().method(str2).params(str3).url(str).header(c).callback(cMTCallback);
    }

    public static void c(final String str, String str2, boolean z, JSONObject jSONObject, String str3, boolean z2, boolean z3, long j, String str4, String str5, final com.xunmeng.pinduoduo.lego.dependency.a.a<String> aVar) {
        HashMap<String, String> b;
        if (g.c(str)) {
            str = com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.c()) + str;
        }
        if (z) {
            b = com.xunmeng.pinduoduo.aj.c.c();
        } else {
            b = com.xunmeng.pinduoduo.aj.c.b();
        }
        if (jSONObject != null) {
            b.putAll(g.b(jSONObject));
        }
        if (com.xunmeng.pinduoduo.lego.dependency.a.g().f()) {
            l.K(b, "X-Canary-Staging", "1");
        }
        com.xunmeng.pinduoduo.lego.log.d.f("LegoRequestModel", "httpcall url=" + str);
        HttpCall.get().autoAddCommonHeader(z ^ true).callbackOnMain(z2).method(str2).url(str).header(b).params(str3).addCustomShardInfo(str4, str5).forceAntiToken(z3).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.lego.a.b.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, String str6) {
                com.xunmeng.pinduoduo.lego.log.d.f("LegoRequestModel", "onResponseSuccess url=" + str);
                aVar.h(i, str6);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str6) {
                String str7;
                if (httpError != null) {
                    str7 = httpError.toString();
                } else {
                    str7 = "null";
                }
                com.xunmeng.pinduoduo.lego.log.d.b("LegoRequestModel", "onErrorWithOriginResponse url=" + str + " msg=" + str7);
                aVar.f(i, str7, str6);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                com.xunmeng.pinduoduo.lego.log.d.d("LegoRequestModel", "onFailure url=" + str, exc);
                aVar.g(exc);
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
            /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void onResponseSuccess(int r6, java.lang.String r7, com.xunmeng.pinduoduo.basekit.http.c.a r8) {
                /*
                    r5 = this;
                    super.onResponseSuccess(r6, r7, r8)
                    r0 = 0
                    java.util.HashMap r1 = new java.util.HashMap     // Catch: java.lang.Exception -> L35
                    r1.<init>()     // Catch: java.lang.Exception -> L35
                    if (r8 == 0) goto L3c
                    java.lang.String r0 = "jsonParse"
                    long r2 = r8.e()     // Catch: java.lang.Exception -> L33
                    java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Exception -> L33
                    r1.put(r0, r2)     // Catch: java.lang.Exception -> L33
                    java.lang.String r0 = "threadSwitch"
                    long r2 = r8.f()     // Catch: java.lang.Exception -> L33
                    java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Exception -> L33
                    r1.put(r0, r2)     // Catch: java.lang.Exception -> L33
                    java.lang.String r0 = "service"
                    long r2 = r8.d()     // Catch: java.lang.Exception -> L33
                    java.lang.Long r2 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Exception -> L33
                    r1.put(r0, r2)     // Catch: java.lang.Exception -> L33
                    goto L3c
                L33:
                    r0 = move-exception
                    goto L39
                L35:
                    r1 = move-exception
                    r4 = r1
                    r1 = r0
                    r0 = r4
                L39:
                    com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r0)
                L3c:
                    com.xunmeng.pinduoduo.lego.dependency.a.a r0 = r2
                    if (r8 == 0) goto L43
                    java.util.Map<java.lang.String, java.lang.String> r8 = r8.f8749a
                    goto L48
                L43:
                    java.util.HashMap r8 = new java.util.HashMap
                    r8.<init>()
                L48:
                    r0.i(r6, r7, r8, r1)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.lego.a.b.AnonymousClass2.onResponseSuccess(int, java.lang.String, com.xunmeng.pinduoduo.basekit.http.c.a):void");
            }
        }).requestTimeout(j).build().execute();
    }
}
