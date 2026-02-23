package com.xunmeng.pinduoduo.effect.foundation.a;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class n implements com.xunmeng.effect_core_api.foundation.r {
    @Override // com.xunmeng.effect_core_api.foundation.r
    public void b(int i, Map<String, String> map, Map<String, String> map2, Map<String, Float> map3, Map<String, Long> map4) {
        long j = i;
        ITracker.PMMReport().customReport(new c.a().q(j).l(com.xunmeng.pinduoduo.effect.foundation.utils.c.a(j, map)).n(map2).p(map3).o(map4).v());
    }

    @Override // com.xunmeng.effect_core_api.foundation.r
    public void a(com.xunmeng.core.track.api.pmm.params.c cVar) {
        ITracker.PMMReport().customReport(cVar);
    }
}
