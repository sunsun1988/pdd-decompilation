package com.xunmeng.pinduoduo.sku_checkout.checkout.b;

import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class de {
    public static com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.a a(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.f.b bVar;
        if (aVar == null || (bVar = aVar.J) == null) {
            return null;
        }
        return new com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.a(bVar);
    }

    private static boolean e(String str, List<String> list) {
        if (str == null || com.xunmeng.pinduoduo.aop_defensor.l.m(com.xunmeng.pinduoduo.aop_defensor.l.l(str)) == 0) {
            return false;
        }
        if (list == null || list.isEmpty()) {
            return true;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            String str2 = (String) V.next();
            if (str2 != null && com.xunmeng.pinduoduo.util.q.a(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public static String b(com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.a aVar) {
        if (aVar == null) {
            return null;
        }
        return aVar.d;
    }

    public static boolean c(com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.a aVar) {
        if (aVar == null) {
            return true;
        }
        return e(aVar.d, aVar.i());
    }

    public static boolean d(com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual.a aVar, String str) {
        if (aVar == null) {
            return true;
        }
        return e(str, aVar.i());
    }
}
