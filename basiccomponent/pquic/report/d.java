package com.xunmeng.pinduoduo.basiccomponent.pquic.report;

import com.xunmeng.basiccomponent.pnet.jni.struct.StQuicConfig;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.core.track.api.pmm.params.c;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    public static void b(HashMap<String, String> hashMap, HashMap<String, String> hashMap2, HashMap<String, Long> hashMap3) {
        a(2, hashMap, hashMap2, hashMap3);
    }

    public static void a(int i, HashMap<String, String> hashMap, HashMap<String, String> hashMap2, HashMap<String, Long> hashMap3) {
        long j;
        if (hashMap != null && hashMap2 != null && hashMap3 != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Nb\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), hashMap.toString(), hashMap2.toString(), hashMap3.toString());
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            return;
                        }
                        j = 90508;
                    } else {
                        j = 10639;
                    }
                } else {
                    j = 10640;
                }
            } else {
                j = 10636;
            }
            ITracker.PMMReport().customReport(new c.a().q(j).l(hashMap).n(hashMap2).o(hashMap3).p(new HashMap()).v());
            if (i == 2 && com.xunmeng.pinduoduo.basiccomponent.pquic.base.a.g()) {
                ITracker.PMMReport().customReport(new c.a().q(90950L).l(hashMap).n(hashMap2).o(hashMap3).p(new HashMap()).v());
            }
        }
    }

    public static void c(int i, int i2, String str, boolean z, HashMap<String, String> hashMap, HashMap<String, Long> hashMap2) {
        int i3;
        if (z) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Nl\u0005\u0007%d", "0", Integer.valueOf(i2));
            com.xunmeng.pinduoduo.basiccomponent.pquic.d.d(i2);
        }
        if (str != null && hashMap != null) {
            if (i == 0) {
                i3 = StQuicConfig.PNET_QUIC_DEFAULT_IDLE_TIMEOUT;
            } else if (i == 1) {
                i3 = 100321;
            } else {
                i3 = -1;
            }
            if (i3 == -1) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072NI\u0005\u0007%d", "0", Integer.valueOf(i));
                return;
            }
            ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(i3).o(i2).p(str).B(hashMap).C(hashMap2).F());
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072NJ\u0005\u0007%d\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(i2), str);
        }
    }
}
