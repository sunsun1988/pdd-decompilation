package com.xunmeng.pinduoduo.face_anti_spoofing_ui.c;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    private final HashMap<String, Object> f;

    public e a(String str, Object obj) {
        l.K(this.f, str, obj);
        return this;
    }

    public String c() {
        return e("req_id");
    }

    public String d() {
        return e("service_code");
    }

    public String e(String str) {
        Object L = l.L(this.f, str);
        if (L instanceof String) {
            return (String) L;
        }
        return String.valueOf(L);
    }

    public String toString() {
        return JSONFormatUtils.toJson((Map) this.f.clone());
    }

    public e() {
        HashMap<String, Object> hashMap = new HashMap<>();
        this.f = hashMap;
        l.K(hashMap, "req_id", g());
    }

    private String g() {
        String str = StringUtil.get32UUID();
        return str + "-" + System.currentTimeMillis();
    }

    public String b() {
        return JSONFormatUtils.getGson().toJson(this.f);
    }
}
