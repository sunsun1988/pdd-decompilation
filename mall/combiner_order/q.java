package com.xunmeng.pinduoduo.mall.combiner_order;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.mall.c.ah;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class q extends v {

    /* renamed from: a  reason: collision with root package name */
    public n f17493a;
    private final HashMap<String, HttpCall> r = new HashMap<>();

    public void c(com.xunmeng.pinduoduo.mall.entity.p pVar, String str, List<c> list, f fVar, String str2, String str3, String str4, String str5) {
        d(pVar, str, list, fVar, str2, str3, str4, str5, this.r);
    }

    public static void d(com.xunmeng.pinduoduo.mall.entity.p pVar, final String str, List<c> list, final f fVar, String str2, String str3, String str4, String str5, final HashMap<String, HttpCall> hashMap) {
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "front_env", 3);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "scene_id", b(pVar));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "sub_biz_type", com.xunmeng.pinduoduo.mall.e.a.c);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "coupon_page_from", 11);
        if (!TextUtils.isEmpty(str3)) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "promotion_id", str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "promotion_type", str4);
        }
        if (com.xunmeng.pinduoduo.mall.c.s.ad()) {
            CollectionUtils.removeDuplicate(list);
        }
        HashMap hashMap3 = new HashMap();
        if (!TextUtils.isEmpty(str5)) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap3, "cart_entrance_shop_mall_id", str5);
        }
        if (pVar != null && pVar.p() && com.xunmeng.pinduoduo.mall.c.s.aQ()) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap3, "sub_page_from", "1100");
        }
        if (!hashMap3.isEmpty()) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "extension", hashMap3);
        }
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                c cVar = (c) V.next();
                if ((cVar != null && cVar.g() != 0) || !com.xunmeng.pinduoduo.mall.c.s.aG()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("goods_id", cVar.e());
                    jSONObject.put("group_id", cVar.f());
                    jSONObject.put("goods_number", cVar.g());
                    jSONObject.put("sku_id", cVar.h());
                    jSONArray.put(jSONObject);
                }
            }
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "cart_goods_list", jSONArray);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "msn", str2);
        HttpCall build = HttpCall.get().url(ah.w()).tag(str).params(new JSONObject(hashMap2).toString()).method("POST").header(com.xunmeng.pinduoduo.t.a.c()).callback(new CMTCallback<com.xunmeng.pinduoduo.mall.entity.combinedOrder.b>() { // from class: com.xunmeng.pinduoduo.mall.combiner_order.q.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i, com.xunmeng.pinduoduo.mall.entity.combinedOrder.b bVar) {
                if (bVar != null && bVar.g()) {
                    HttpCall httpCall = (HttpCall) com.xunmeng.pinduoduo.aop_defensor.l.L(hashMap, str);
                    if (httpCall != null) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073TS", "0");
                        f.this.e((String) httpCall.getTag(), bVar);
                    }
                    hashMap.remove(str);
                    return;
                }
                f.this.f();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                f.this.f();
                super.onFailure(exc);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073TT", "0");
                f.this.f();
                super.onResponseError(i, httpError);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public com.xunmeng.pinduoduo.mall.entity.combinedOrder.b parseResponseString(String str6) throws Throwable {
                return (com.xunmeng.pinduoduo.mall.entity.combinedOrder.b) super.parseResponseString(str6);
            }
        }).build();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, str, build);
        build.execute();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:4|(3:20|21|(6:23|7|8|9|10|11))|6|7|8|9|10|11) */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0046, code lost:
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0047, code lost:
        com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void g(final com.xunmeng.pinduoduo.mall.entity.p r8, final boolean r9, final java.util.List<java.lang.String> r10, final java.util.List<com.xunmeng.pinduoduo.mall.combiner_order.z> r11, final com.xunmeng.pinduoduo.mall.combiner_order.n r12) {
        /*
            if (r10 == 0) goto L86
            int r0 = com.xunmeng.pinduoduo.aop_defensor.l.u(r10)
            if (r0 != 0) goto La
            goto L86
        La:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = "scene_id"
            if (r8 == 0) goto L21
            boolean r2 = r8.d()     // Catch: org.json.JSONException -> L1f
            if (r2 == 0) goto L21
            java.lang.String r2 = "other_mall_fav_goods"
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L1f
            goto L28
        L1f:
            r1 = move-exception
            goto L4b
        L21:
            java.lang.String r2 = b(r8)     // Catch: org.json.JSONException -> L1f
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L1f
        L28:
            java.lang.String r1 = "sub_biz_type"
            java.lang.String r2 = com.xunmeng.pinduoduo.mall.e.a.c     // Catch: org.json.JSONException -> L1f
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L1f
            java.lang.String r1 = "is_selected"
            r0.put(r1, r9)     // Catch: org.json.JSONException -> L1f
            java.lang.String r1 = "like_from"
            r2 = 39
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L1f
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch: org.json.JSONException -> L1f
            r1.<init>(r10)     // Catch: org.json.JSONException -> L1f
            java.lang.String r2 = "goods_id_list"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L46
            goto L4e
        L46:
            r1 = move-exception
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r1)     // Catch: org.json.JSONException -> L1f
            goto L4e
        L4b:
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r1)
        L4e:
            java.lang.String r1 = com.xunmeng.pinduoduo.mall.c.ah.D()
            com.aimi.android.common.http.HttpCall$Builder r2 = com.aimi.android.common.http.HttpCall.get()
            java.lang.String r3 = "POST"
            com.aimi.android.common.http.HttpCall$Builder r2 = r2.method(r3)
            java.util.HashMap r3 = com.xunmeng.pinduoduo.t.a.c()
            com.aimi.android.common.http.HttpCall$Builder r2 = r2.header(r3)
            java.lang.String r0 = r0.toString()
            com.aimi.android.common.http.HttpCall$Builder r0 = r2.params(r0)
            com.aimi.android.common.http.HttpCall$Builder r0 = r0.url(r1)
            com.xunmeng.pinduoduo.mall.combiner_order.q$3 r7 = new com.xunmeng.pinduoduo.mall.combiner_order.q$3
            r1 = r7
            r2 = r11
            r3 = r9
            r4 = r12
            r5 = r8
            r6 = r10
            r1.<init>()
            com.aimi.android.common.http.HttpCall$Builder r8 = r0.callback(r7)
            com.aimi.android.common.http.HttpCall r8 = r8.build()
            r8.execute()
        L86:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.mall.combiner_order.q.g(com.xunmeng.pinduoduo.mall.entity.p, boolean, java.util.List, java.util.List, com.xunmeng.pinduoduo.mall.combiner_order.n):void");
    }

    public void e(com.xunmeng.pinduoduo.mall.entity.p pVar, final int i, String str, String str2, String str3, String str4, JsonElement jsonElement, List<z> list) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mall_id", str);
            jSONObject.put("scene_id", b(pVar));
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("page_sn", str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put("promotion_sn", str3);
            }
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put("promotion_type", str4);
            }
            if ((jsonElement instanceof JsonObject) && i != 1) {
                jSONObject.put("front_control", com.xunmeng.pinduoduo.aop_defensor.k.a(jsonElement.toString()));
            }
            if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                JSONObject jSONObject2 = new JSONObject();
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    z zVar = (z) V.next();
                    String h = zVar.h();
                    String sku_id = zVar.b().getSku_id();
                    JSONArray optJSONArray = jSONObject2.optJSONArray(h);
                    if (optJSONArray == null) {
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(sku_id);
                        jSONObject2.put(h, jSONArray);
                    } else {
                        optJSONArray.put(sku_id);
                    }
                }
                jSONObject.put("selected_goods_ids", jSONObject2);
            }
        } catch (JSONException e) {
            Logger.logE("MallMergePayPresenter", "requestFavListData fail: " + e.getMessage(), "0");
        }
        HttpCall.get().method("POST").header(com.xunmeng.pinduoduo.t.a.c()).params(jSONObject.toString()).url(ah.C()).callback(new CMTCallback<com.xunmeng.pinduoduo.mall.entity.combinedOrder.d>() { // from class: com.xunmeng.pinduoduo.mall.combiner_order.q.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i2, com.xunmeng.pinduoduo.mall.entity.combinedOrder.d dVar) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073TR", "0");
                if (dVar != null && q.this.f17493a != null) {
                    n nVar = q.this.f17493a;
                    int i3 = i;
                    boolean z = true;
                    if (i3 == 1) {
                        z = false;
                    }
                    nVar.e(dVar, i3, z, dVar.c());
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                if (q.this.f17493a != null) {
                    q.this.f17493a.f(i, -1);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                super.onResponseError(i2, httpError);
                if (q.this.f17493a != null) {
                    q.this.f17493a.f(i, i2);
                }
            }
        }).build().execute();
    }

    public void f(com.xunmeng.pinduoduo.mall.entity.p pVar, boolean z, List<String> list, List<z> list2) {
        g(pVar, z, list, list2, this.f17493a);
    }

    public q(n nVar) {
        this.f17493a = nVar;
    }

    public static String b(com.xunmeng.pinduoduo.mall.entity.p pVar) {
        if (i(pVar)) {
            return com.xunmeng.pinduoduo.mall.e.a.b;
        }
        return com.xunmeng.pinduoduo.mall.e.a.f17540a;
    }
}
