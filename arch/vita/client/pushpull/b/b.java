package com.xunmeng.pinduoduo.arch.vita.client.pushpull.b;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.vita.client.UpdateComp;
import com.xunmeng.pinduoduo.arch.vita.client.pushpull.V3RespCompInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private static void b(V3RespCompInfo v3RespCompInfo, boolean z) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        l.I(hashMap, "compId", com.xunmeng.pinduoduo.arch.vita.utils.f.a(v3RespCompInfo.compId));
        l.I(hashMap, "event", "checkNewVersion");
        l.I(hashMap, "autoUpgrade", String.valueOf(z));
        l.I(hashMap2, "newGrayVersion", v3RespCompInfo.getGrayVersion());
        l.I(hashMap2, "newReleaseVersion", v3RespCompInfo.getReleaseVersion());
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072tq\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2);
        com.xunmeng.pinduoduo.arch.vita.b.a.k().b(91128L, hashMap, hashMap2, null, null);
    }

    private static void c(String str, boolean z) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "compId", com.xunmeng.pinduoduo.arch.vita.utils.f.a(str));
        l.I(hashMap, "event", "checkNoNewVersionLocalNotExist");
        l.I(hashMap, "autoUpgrade", String.valueOf(z));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072ty\u0005\u0007%s", "0", hashMap);
        com.xunmeng.pinduoduo.arch.vita.b.a.k().b(91128L, hashMap, null, null, null);
    }

    private static void d(String str, String str2, boolean z) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        l.I(hashMap, "compId", com.xunmeng.pinduoduo.arch.vita.utils.f.a(str));
        l.I(hashMap, "event", "checkNoNewVersionLocalExist");
        l.I(hashMap, "autoUpgrade", String.valueOf(z));
        l.I(hashMap2, "localVersion", str2);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072tW\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2);
        com.xunmeng.pinduoduo.arch.vita.b.a.k().b(91128L, hashMap, hashMap2, null, null);
    }

    public static void a(List<UpdateComp> list, boolean z, List<V3RespCompInfo> list2) {
        Iterator V = l.V(list);
        while (V.hasNext()) {
            UpdateComp updateComp = (UpdateComp) V.next();
            String str = updateComp.name;
            boolean z2 = false;
            Iterator V2 = l.V(list2);
            while (true) {
                if (!V2.hasNext()) {
                    break;
                }
                V3RespCompInfo v3RespCompInfo = (V3RespCompInfo) V2.next();
                if (com.xunmeng.pinduoduo.vita.patch.b.d.a(str, v3RespCompInfo.compId)) {
                    z2 = true;
                    if (v3RespCompInfo.hasNewVersion(updateComp.currentVersion)) {
                        b(v3RespCompInfo, z);
                    } else {
                        d(str, updateComp.currentVersion, z);
                    }
                }
            }
            if (!z2) {
                if (com.xunmeng.pinduoduo.vita.patch.b.d.b(updateComp.currentVersion)) {
                    c(str, z);
                } else {
                    d(str, updateComp.currentVersion, z);
                }
            }
        }
    }
}
