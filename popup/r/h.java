package com.xunmeng.pinduoduo.popup.r;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class h implements d {
    @Override // com.xunmeng.pinduoduo.popup.r.d
    public void a(int i, Map<String, String> map, Map<String, Float> map2, Map<String, String> map3, Map<String, Long> map4) {
        ITracker.PMMReport().customReport(new c.a().q(i).l(map).n(map3).p(map2).o(map4).v());
    }
}
