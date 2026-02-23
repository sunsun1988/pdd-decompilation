package com.xunmeng.pinduoduo.meepo.core.d;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.meepo.annotation.ThreadMode;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.meepo.core.base.c;
import com.xunmeng.pinduoduo.meepo.core.base.e;
import com.xunmeng.pinduoduo.meepo.core.base.k;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static Map<Class<? extends c>, List<com.xunmeng.pinduoduo.meepo.core.a.b>> d = new ConcurrentHashMap();
    private static Map<Class<? extends k>, com.xunmeng.pinduoduo.meepo.core.a.b> e = new ConcurrentHashMap();

    public static void a(com.xunmeng.pinduoduo.meepo.core.a.b bVar) {
        if (bVar == null) {
            return;
        }
        Iterator V = l.V(bVar.d());
        while (V.hasNext()) {
            Class cls = (Class) V.next();
            List list = (List) l.h(d, cls);
            if (list == null) {
                list = new ArrayList();
                l.I(d, cls, list);
            }
            if (!list.contains(bVar)) {
                list.add(bVar);
            }
        }
        l.I(e, bVar.c(), bVar);
    }

    public static List<Class<? extends com.xunmeng.pinduoduo.meepo.core.base.a>> b(Page page, Class<? extends c> cls) {
        ArrayList arrayList = new ArrayList();
        if (cls == null) {
            return arrayList;
        }
        List list = (List) l.h(d, cls);
        if (list != null) {
            for (int i = 0; i < l.u(list); i++) {
                com.xunmeng.pinduoduo.meepo.core.a.b bVar = (com.xunmeng.pinduoduo.meepo.core.a.b) l.y(list, i);
                if (bVar.a().contains(page.x()) && (l.u(bVar.b()) <= 0 || bVar.b().contains(f(page.o())))) {
                    arrayList.add(bVar.c());
                }
            }
        }
        return arrayList;
    }

    public static e c(Class cls, Method method) {
        com.xunmeng.pinduoduo.meepo.core.a.b bVar = (com.xunmeng.pinduoduo.meepo.core.a.b) l.h(e, cls);
        if (bVar != null) {
            return bVar.e(com.xunmeng.pinduoduo.meepo.core.g.c.a(method));
        }
        return new e(com.xunmeng.pinduoduo.meepo.core.g.c.a(method), 0, ThreadMode.SYNC.name());
    }

    private static String f(String str) {
        if (str == null) {
            return null;
        }
        return r.a(str).getPath();
    }
}
