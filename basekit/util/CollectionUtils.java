package com.xunmeng.pinduoduo.basekit.util;

import com.xunmeng.core.log.Logger;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class CollectionUtils {
    public static <E> List<E> removeDuplicate(List<E> list) {
        if (list == null) {
            return null;
        }
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        LinkedHashSet linkedHashSet = new LinkedHashSet(list);
        list.clear();
        list.addAll(linkedHashSet);
        if (u != com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072M4", "0");
        }
        return list;
    }

    public static <E> void removeDuplicate(Collection<E> collection, Collection<E> collection2) {
        if (collection != null && collection2 != null) {
            Iterator<E> it = collection2.iterator();
            while (it.hasNext()) {
                E next = it.next();
                if (collection.contains(next)) {
                    it.remove();
                    Logger.logI("CollectionUtils", "removeDuplicate contains duplicate " + next, "0");
                }
            }
        }
    }

    public static <E> void removeNull(Collection<E> collection) {
        if (collection != null && collection.size() != 0) {
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    it.remove();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072M5", "0");
                }
            }
        }
    }
}
