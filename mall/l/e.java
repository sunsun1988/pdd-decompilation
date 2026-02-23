package com.xunmeng.pinduoduo.mall.l;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apm.common.utils.g;
import com.xunmeng.pinduoduo.mall.c.s;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    private final Set<String> d;
    private final Map<String, String> e;

    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        for (String str : this.d) {
            String optString = jSONObject.optString(str);
            if (!TextUtils.isEmpty(optString)) {
                l.I(this.e, str, optString);
            }
        }
    }

    public void b(Map<String, String> map) {
        if (map == null) {
            return;
        }
        map.putAll(this.e);
    }

    public void c(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            for (Map.Entry<String, String> entry : this.e.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!TextUtils.isEmpty(value)) {
                    jSONObject.put(key, value);
                }
            }
        } catch (JSONException e) {
            Logger.e("MKTPresenterParameterCollection", e);
        }
    }

    public e() {
        List g;
        HashSet hashSet = new HashSet(Arrays.asList("mkt_domain", "mkt_tr_sc", "mkt_mall_token"));
        this.d = hashSet;
        this.e = new HashMap();
        if (s.O()) {
            hashSet.addAll(Arrays.asList("_oc_mkt_tr_sc", "_oc_mkt_domain", "_oc_mkt_tr_token", "_oc_mkt_type"));
        }
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("app_mall.app_mall_mkt_key_append", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(y) && (g = g.g(y, String.class)) != null && !g.isEmpty()) {
            hashSet.addAll(g);
        }
    }
}
