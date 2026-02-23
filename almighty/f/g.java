package com.xunmeng.pinduoduo.almighty.f;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g {
    private Map<String, Object> e = new HashMap();

    public static g a() {
        return new g();
    }

    public g b(int i) {
        l.I(this.e, "EventId", Integer.valueOf(i));
        return this;
    }

    public g c(String str, Object obj) {
        if (obj == null) {
            obj = com.pushsdk.a.d;
        }
        l.I(this.e, str, obj);
        return this;
    }

    public Map<String, Object> d() {
        return this.e;
    }
}
