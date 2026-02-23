package com.xunmeng.pinduoduo.vita.a;

import com.google.gson.Gson;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.utils.z;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e {
    private static volatile e c;
    private final Gson d = new Gson();

    public static e a() {
        if (c == null) {
            synchronized (e.class) {
                if (c == null) {
                    c = new e();
                }
            }
        }
        return c;
    }

    private void e(List<LocalComponentInfo> list) {
        Collections.sort(list, new Comparator<LocalComponentInfo>() { // from class: com.xunmeng.pinduoduo.vita.a.e.1
            @Override // java.util.Comparator
            /* renamed from: b */
            public int compare(LocalComponentInfo localComponentInfo, LocalComponentInfo localComponentInfo2) {
                if (localComponentInfo == null && localComponentInfo2 == null) {
                    return 0;
                }
                if (localComponentInfo == null) {
                    return 1;
                }
                if (localComponentInfo2 == null) {
                    return -1;
                }
                return localComponentInfo.uniqueName.compareTo(localComponentInfo2.uniqueName);
            }
        });
    }

    private e() {
    }

    public void b() {
        if (!z.b()) {
            return;
        }
        List<LocalComponentInfo> v = com.xunmeng.pinduoduo.arch.vita.b.a.m().v();
        e(v);
        Logger.logI("VitaDebugger.GetAllComponent", "The number of component is: " + l.u(v), "0");
        a.e().d(v);
        Logger.logI("VitaDebugger.GetAllComponent", "GetAllComponent deliveryBusinessData data: " + this.d.toJson(v), "0");
    }
}
