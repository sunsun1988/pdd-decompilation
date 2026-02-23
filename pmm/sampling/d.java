package com.xunmeng.pinduoduo.pmm.sampling;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends PMMModelConfig {
    @SerializedName("config")

    /* renamed from: a  reason: collision with root package name */
    Map<String, a> f19360a;

    @Override // com.xunmeng.pinduoduo.pmm.sampling.PMMModelConfig
    public int getSamplingRate(String str) {
        try {
            Map<String, a> map = this.f19360a;
            if (map != null) {
                for (String str2 : map.keySet()) {
                    a aVar = (a) l.h(this.f19360a, str2);
                    if (aVar != null) {
                        if (aVar.f19361a == 0) {
                            if (str.contains(str2)) {
                                return aVar.b;
                            }
                        } else if (aVar.f19361a == 1 && Pattern.compile(str2).matcher(str).matches()) {
                            return aVar.b;
                        }
                    }
                }
            }
        } catch (Exception e) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074p4\u0005\u0007%s\u0005\u0007%s", "0", e, str);
        }
        return getDefaultSamplingRate();
    }

    @Override // com.xunmeng.pinduoduo.pmm.sampling.PMMModelConfig
    public e getSamplingStrategyParams(String str) {
        return null;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    static class a {
        @SerializedName("type")

        /* renamed from: a  reason: collision with root package name */
        int f19361a;
        @SerializedName("sampling")
        int b;

        a() {
        }
    }
}
