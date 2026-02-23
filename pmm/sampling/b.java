package com.xunmeng.pinduoduo.pmm.sampling;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends PMMModelConfig {
    @SerializedName("config")

    /* renamed from: a  reason: collision with root package name */
    private Map<String, Integer> f19357a;
    @SerializedName("strategyConfig")
    private Map<String, e> b;

    @Override // com.xunmeng.pinduoduo.pmm.sampling.PMMModelConfig
    public int getSamplingRate(String str) {
        Map<String, Integer> map = this.f19357a;
        if (map != null && map.containsKey(str)) {
            return p.b((Integer) l.h(this.f19357a, str));
        }
        return getDefaultSamplingRate();
    }

    @Override // com.xunmeng.pinduoduo.pmm.sampling.PMMModelConfig
    public e getSamplingStrategyParams(String str) {
        Map<String, e> map = this.b;
        if (map != null && map.containsKey(str)) {
            return (e) l.h(this.b, str);
        }
        return null;
    }
}
