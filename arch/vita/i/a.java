package com.xunmeng.pinduoduo.arch.vita.i;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.util.ac;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private Map<String, String> d = null;

    public void a(Map<String, String> map) {
        this.d = map;
        Logger.logD(com.pushsdk.a.d, "\u0005\u00072xN\u0005\u0007%s", "0", map);
    }

    public Map<String, String> b() {
        if (this.d == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072xO", "0");
            return new HashMap();
        }
        return new HashMap(this.d);
    }

    public Map<String, String> c(Collection<String> collection) {
        if (ac.a(collection)) {
            return new HashMap();
        }
        HashMap hashMap = new HashMap();
        Map<String, String> b = b();
        for (String str : collection) {
            if (b.containsKey(str)) {
                l.I(hashMap, str, (String) l.h(b, str));
            }
        }
        return hashMap;
    }
}
