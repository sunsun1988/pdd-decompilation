package com.xunmeng.pinduoduo.arch.vita.client.pushpull.b;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.vita.client.pushpull.V3RemoteComponentInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8441a;

    public static void b(List<V3RemoteComponentInfo> list) {
        if (com.android.efix.d.c(new Object[]{list}, null, f8441a, true, 4300).f1422a) {
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            c((V3RemoteComponentInfo) V.next());
        }
    }

    private static void c(V3RemoteComponentInfo v3RemoteComponentInfo) {
        if (com.android.efix.d.c(new Object[]{v3RemoteComponentInfo}, null, f8441a, true, 4306).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        l.I(hashMap, "compId", com.xunmeng.pinduoduo.arch.vita.utils.f.a(v3RemoteComponentInfo.uniqueName));
        l.I(hashMap, "operation", String.valueOf(v3RemoteComponentInfo.operation));
        l.I(hashMap, "releaseStatus", String.valueOf(v3RemoteComponentInfo.releaseStatus));
        l.I(hashMap2, "version", v3RemoteComponentInfo.version);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072tm\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2);
        com.xunmeng.pinduoduo.arch.vita.b.a.k().b(91148L, hashMap, hashMap2, null, null);
    }
}
