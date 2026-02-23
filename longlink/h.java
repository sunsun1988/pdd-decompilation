package com.xunmeng.pinduoduo.longlink;

import com.aimi.android.common.http.downgrade.NetworkDowngradeManager;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.titan.aidl.TitanDowngradeConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import okhttp3.af;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class h {
    private static final List<String> d = new ArrayList<String>() { // from class: com.xunmeng.pinduoduo.longlink.TitanDowngradeController$1
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            add("/titan/entry");
            add("/titan/background");
            add("/titan/foreground");
            add("/titan/sync");
            add("/titan/multicast_sync");
        }
    };

    public static void a() {
        try {
            boolean s = com.xunmeng.pinduoduo.apollo.a.l().s("ab_titan_downgrade_controller_4840", true);
            PLog.logI("TitanDowngradeController", "prepare " + s, "0");
            if (!s) {
                return;
            }
            b();
            if (b.f()) {
                NetworkDowngradeManager.e().i(new com.aimi.android.common.http.downgrade.a() { // from class: com.xunmeng.pinduoduo.longlink.h.1
                    @Override // com.aimi.android.common.http.downgrade.a
                    public void a() {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00073RX", "0");
                        h.b();
                    }
                });
            }
        } catch (Exception e) {
            PLog.e("TitanDowngradeController", e);
        }
    }

    public static void b() {
        try {
            TitanDowngradeConfig c = c();
            if (com.aimi.android.common.build.b.i()) {
                com.xunmeng.basiccomponent.titan.jni.a.R(c);
                com.xunmeng.basiccomponent.titan.i.x(c);
            } else {
                com.xunmeng.basiccomponent.titan.jni.a.R(c);
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073S1\u0005\u0007%s", "0", c);
        } catch (Exception e) {
            PLog.e("TitanDowngradeController", e);
        }
    }

    public static TitanDowngradeConfig c() {
        boolean s = com.xunmeng.pinduoduo.apollo.a.l().s("ab_titan_downgrade_controller_4840", true);
        if (!s) {
            PLog.logI("TitanDowngradeController", "getDowngradeConfig feature open: " + s, "0");
            return null;
        }
        TitanDowngradeConfig titanDowngradeConfig = new TitanDowngradeConfig();
        titanDowngradeConfig.isSessionDowngrade = NetworkDowngradeManager.e().u();
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(d);
        HashMap<String, Boolean> hashMap = new HashMap<>();
        if (u > 0) {
            for (int i = 0; i < u; i++) {
                List<String> list = d;
                NetworkDowngradeManager e = NetworkDowngradeManager.e();
                af.a aVar = new af.a();
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, (String) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i), Boolean.valueOf(e.j(aVar.l("https://api.pinduoduo.com" + ((String) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i))).y())));
            }
        }
        titanDowngradeConfig.taskDowngradeConfig = hashMap;
        return titanDowngradeConfig;
    }
}
