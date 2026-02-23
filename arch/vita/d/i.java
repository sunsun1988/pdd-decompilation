package com.xunmeng.pinduoduo.arch.vita.d;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.k;
import com.xunmeng.pinduoduo.arch.vita.m;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class i implements k.a {
    @Override // com.xunmeng.pinduoduo.arch.vita.k.a
    public void a(String str, Map<String, String> map, Map<String, String> map2, Map<String, Float> map3, Map<String, Long> map4) {
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072sv\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, map, map2, map3, map4);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.k.a
    public void b(long j, Map map, Map map2, Map map3, Map map4) {
        m.a(this, j, map, map2, map3, map4);
    }
}
