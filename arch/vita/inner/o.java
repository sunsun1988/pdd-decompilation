package com.xunmeng.pinduoduo.arch.vita.inner;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.client.UpdateComp;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class o {
    private static final List<com.xunmeng.pinduoduo.arch.vita.model.a> e = new ArrayList();

    public static UpdateComp d(List<UpdateComp> list, String str) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                UpdateComp updateComp = (UpdateComp) V.next();
                if (TextUtils.equals(updateComp.name, str)) {
                    return updateComp;
                }
            }
        }
        return null;
    }

    public static void a(List<com.xunmeng.pinduoduo.arch.vita.model.a> list) {
        List<com.xunmeng.pinduoduo.arch.vita.model.a> list2 = e;
        list2.clear();
        list2.addAll(list);
    }

    public static List<UpdateComp> b(List<UpdateComp> list) {
        List<com.xunmeng.pinduoduo.arch.vita.model.a> list2 = e;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list2) == 0) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList(com.xunmeng.pinduoduo.aop_defensor.l.u(list2));
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.arch.vita.model.a aVar = (com.xunmeng.pinduoduo.arch.vita.model.a) V.next();
            if (aVar != null) {
                if (com.xunmeng.pinduoduo.arch.vita.utils.a.h()) {
                    String g = com.xunmeng.pinduoduo.arch.vita.l.a.a().g(aVar.a());
                    if (!TextUtils.isEmpty(g) && com.xunmeng.pinduoduo.arch.vita.utils.z.h(aVar.b(), g)) {
                        Logger.logD(com.pushsdk.a.d, "\u0005\u00072yX\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", aVar.a(), aVar.b(), g);
                        aVar.c(g);
                    }
                }
                UpdateComp d = d(list, aVar.a());
                if (d == null || com.xunmeng.pinduoduo.arch.vita.utils.z.h(d.currentVersion, aVar.b())) {
                    if (d != null) {
                        Logger.logD(com.pushsdk.a.d, "\u0005\u00072zu", "0");
                        list.remove(d);
                    }
                    Logger.logD(com.pushsdk.a.d, "\u0005\u00072zv\u0005\u0007%s\u0005\u0007%s", "0", aVar.a(), aVar.b());
                    arrayList.add(UpdateComp.fromFakeComp(aVar.a(), aVar.b()));
                }
            }
        }
        if (com.xunmeng.pinduoduo.arch.vita.utils.a.h()) {
            HashSet hashSet = new HashSet();
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
            while (V2.hasNext()) {
                UpdateComp updateComp = (UpdateComp) V2.next();
                if (updateComp != null) {
                    hashSet.add(updateComp.name);
                }
            }
            Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(com.xunmeng.pinduoduo.arch.vita.l.a.a().f());
            while (V3.hasNext()) {
                String str = (String) V3.next();
                if (!hashSet.contains(str)) {
                    String g2 = com.xunmeng.pinduoduo.arch.vita.l.a.a().g(str);
                    if (!TextUtils.isEmpty(g2)) {
                        Logger.logD(com.pushsdk.a.d, "\u0005\u00072A5\u0005\u0007%s\u0005\u0007%s", "0", str, g2);
                        arrayList.add(UpdateComp.fromFakeComp(str, g2));
                    }
                }
            }
        }
        return arrayList;
    }

    public static String c(List<UpdateComp> list, String str) {
        UpdateComp d = d(list, str);
        if (d != null) {
            return d.currentVersion;
        }
        return null;
    }
}
