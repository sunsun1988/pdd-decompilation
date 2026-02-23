package com.xunmeng.pinduoduo.minos;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.minos.v2.b;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class n implements b.a {
    @Override // com.xunmeng.pinduoduo.minos.v2.b.a
    public Map<String, String> a() {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "soc_name", k.e().h());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "ori_soc_name", k.e().i());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "gpu_name", k.e().j());
        Logger.logI(com.pushsdk.a.d, "\u0005\u000740z\u0005\u0007%s", "0", hashMap.toString());
        return hashMap;
    }
}
