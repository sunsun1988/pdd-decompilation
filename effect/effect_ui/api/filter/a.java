package com.xunmeng.pinduoduo.effect.effect_ui.api.filter;

import com.xunmeng.pinduoduo.aop_defensor.k;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract /* synthetic */ class a {
    public static long[] a(String str) {
        long[] jArr = new long[2];
        try {
            JSONObject a2 = k.a(str);
            jArr[0] = a2.optLong("tab_id", -1L);
            jArr[1] = a2.optLong("material_id", -1L);
        } catch (JSONException unused) {
        }
        return jArr;
    }
}
