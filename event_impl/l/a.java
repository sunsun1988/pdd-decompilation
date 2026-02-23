package com.xunmeng.pinduoduo.event_impl.l;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private final List<String> b;
    private final JSONObject c;
    private final int d;

    private int e(Map<String, String> map, int i, JSONObject jSONObject) {
        if (i >= l.u(this.b)) {
            return -9999;
        }
        int f = f(map, i, (String) l.h(map, (String) l.y(this.b, i)), jSONObject);
        if (f != -9999) {
            return f;
        }
        return f(map, i, "*", jSONObject);
    }

    private int f(Map<String, String> map, int i, String str, JSONObject jSONObject) {
        if (str == null) {
            return -9999;
        }
        Object opt = jSONObject.opt(str);
        if (opt instanceof Integer) {
            return p.b((Integer) opt);
        }
        if (opt instanceof JSONObject) {
            return e(map, i + 1, (JSONObject) opt);
        }
        return -9999;
    }

    public int a(Map<String, String> map) {
        JSONObject jSONObject = this.c;
        if (jSONObject != null && this.b != null) {
            int e = e(map, 0, jSONObject);
            if (e == -9999) {
                return this.d;
            }
            return e;
        }
        return this.d;
    }

    public a(List<String> list, JSONObject jSONObject, int i) {
        this.b = list;
        this.c = jSONObject;
        this.d = i;
    }
}
