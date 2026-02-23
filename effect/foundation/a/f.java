package com.xunmeng.pinduoduo.effect.foundation.a;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f implements com.xunmeng.effect_core_api.foundation.g {
    @Override // com.xunmeng.effect_core_api.foundation.g
    public void a(long j, Map<String, String> map, Map<String, String> map2, Map<String, Float> map3) {
        b(j, map, map2, map3, new HashMap());
    }

    @Override // com.xunmeng.effect_core_api.foundation.g
    public void b(long j, Map<String, String> map, Map<String, String> map2, Map<String, Float> map3, Map<String, Long> map4) {
        ITracker.PMMReport().customReport(new c.a().q(j).l(com.xunmeng.pinduoduo.effect.foundation.utils.c.a(j, map)).n(map2).p(map3).o(map4).v());
    }
}
