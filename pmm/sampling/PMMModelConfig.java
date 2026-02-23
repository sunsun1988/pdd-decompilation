package com.xunmeng.pinduoduo.pmm.sampling;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.util.ac;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class PMMModelConfig {
    @SerializedName("coldStartOnlyList")
    private List<String> coldStartOnlyList;
    @SerializedName("default")
    private Integer defaultSamplingRate;
    @SerializedName("global")
    private Integer globalSamplingRate;
    @SerializedName("ignoreGlobalList")
    private List<String> ignoreGlobalList;

    public abstract int getSamplingRate(String str);

    public abstract e getSamplingStrategyParams(String str);

    public int getDefaultSamplingRate() {
        Integer num = this.defaultSamplingRate;
        if (num == null) {
            return 10000;
        }
        return p.b(num);
    }

    public int getGlobalSamplingRate() {
        Integer num = this.globalSamplingRate;
        if (num == null) {
            return 10000;
        }
        return p.b(num);
    }

    public boolean isIgnoreGlobalSampling(String str) {
        if (!ac.a(this.ignoreGlobalList) && this.ignoreGlobalList.contains(str)) {
            return true;
        }
        return false;
    }

    public List<String> getColdStartOnlyList() {
        return this.coldStartOnlyList;
    }

    public List<String> getIgnoreGlobalList() {
        return this.ignoreGlobalList;
    }
}
