package com.xunmeng.pinduoduo.effectserivce_plugin.legacy;

import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.effect.e_component.utils.Suppliers;
import com.xunmeng.pinduoduo.effect.e_component.utils.i;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    static final i<com.xunmeng.pinduoduo.effectservice.service.b> f14560a = Suppliers.a(b.f14561a);

    public static long[] d(String str) {
        long[] jArr = new long[2];
        try {
            JSONObject a2 = k.a(str);
            jArr[0] = a2.optLong("tab_id", -1L);
            jArr[1] = a2.optLong("material_id", -1L);
        } catch (JSONException unused) {
        }
        return jArr;
    }

    public static String c(long j, long j2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tab_id", j);
            jSONObject.put("material_id", j2);
        } catch (JSONException unused) {
        }
        return jSONObject.toString();
    }

    public static com.xunmeng.pinduoduo.effectservice.service.b b() {
        return EffectServiceFactory.getEffectService();
    }
}
