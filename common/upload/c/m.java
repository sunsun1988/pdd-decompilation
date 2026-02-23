package com.xunmeng.pinduoduo.common.upload.c;

import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class m {
    public static void a(int i, String str, long j, long j2, Map<String, String> map) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "VerifyCode", String.valueOf(i));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "VerifyMsg", str);
        if (map != null && com.xunmeng.pinduoduo.aop_defensor.l.M(map) > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, entry.getKey(), entry.getValue());
            }
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "VerifyTime", Long.valueOf(j));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "FileSize", Long.valueOf(j2));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073el\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", hashMap.toString(), hashMap2.toString(), hashMap3.toString());
        ITracker.PMMReport().customReport(new c.a().q(90429L).l(hashMap).n(hashMap2).o(hashMap3).v());
    }
}
