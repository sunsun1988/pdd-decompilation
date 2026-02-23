package com.xunmeng.pinduoduo.pmm.sampling;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.util.ac;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends PMMModelConfig {
    @SerializedName("config")

    /* renamed from: a  reason: collision with root package name */
    Map<String, C0785a> f19354a;
    @SerializedName("strategyConfig")
    Map<String, b> b;

    @Override // com.xunmeng.pinduoduo.pmm.sampling.PMMModelConfig
    public boolean isIgnoreGlobalSampling(String str) {
        try {
            List<String> ignoreGlobalList = getIgnoreGlobalList();
            String substring = str.substring(0, str.indexOf("#"));
            if (!ac.a(ignoreGlobalList)) {
                if (ignoreGlobalList.contains(substring)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074p5\u0005\u0007%s\u0005\u0007%s", "0", th.toString(), str);
            return false;
        }
    }

    @Override // com.xunmeng.pinduoduo.pmm.sampling.PMMModelConfig
    public int getSamplingRate(String str) {
        try {
            String substring = str.substring(0, str.indexOf("#"));
            String substring2 = str.substring(str.indexOf("#") + 1);
            Map<String, C0785a> map = this.f19354a;
            if (map != null && map.containsKey(substring)) {
                C0785a c0785a = (C0785a) l.h(this.f19354a, substring);
                Map<String, Integer> map2 = c0785a.b;
                if (map2 != null && map2.containsKey(substring2)) {
                    return ((Integer) l.h(map2, substring2)).intValue();
                }
                Integer num = c0785a.f19355a;
                if (num != null) {
                    return num.intValue();
                }
            }
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074oB\u0005\u0007%s\u0005\u0007%s", "0", th.toString(), str);
        }
        return getDefaultSamplingRate();
    }

    @Override // com.xunmeng.pinduoduo.pmm.sampling.PMMModelConfig
    public e getSamplingStrategyParams(String str) {
        try {
            String substring = str.substring(0, str.indexOf("#"));
            String substring2 = str.substring(str.indexOf("#") + 1);
            Map<String, b> map = this.b;
            if (map != null && map.containsKey(substring)) {
                b bVar = (b) l.h(this.b, substring);
                Map<String, e> map2 = bVar.b;
                if (map2 != null && map2.containsKey(substring2)) {
                    return (e) l.h(map2, substring2);
                }
                return bVar.f19356a;
            }
            return null;
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074oB\u0005\u0007%s\u0005\u0007%s", "0", th.toString(), str);
            return null;
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.pmm.sampling.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    static class C0785a {
        @SerializedName("sampling")

        /* renamed from: a  reason: collision with root package name */
        public Integer f19355a;
        @SerializedName("errorCodes")
        public Map<String, Integer> b;

        C0785a() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    static class b {
        @SerializedName("default")

        /* renamed from: a  reason: collision with root package name */
        public e f19356a;
        @SerializedName("errorCodes")
        public Map<String, e> b;

        b() {
        }
    }
}
