package com.xunmeng.pinduoduo.social.common.util;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f22115a;

    public static <T> List<T> b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f22115a, true, 23322);
        if (c.f1422a) {
            return (List) c.b;
        }
        return new ArrayList(0);
    }

    public static <T> boolean c(Collection<T> collection) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{collection}, null, f22115a, true, 23323);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return collection == null || collection.isEmpty();
    }

    public static <E> void d(Collection<E> collection, Collection<? extends E> collection2) {
        if (!com.android.efix.d.c(new Object[]{collection, collection2}, null, f22115a, true, 23325).f1422a && collection != null && collection2 != null) {
            Iterator<? extends E> it = collection2.iterator();
            while (it.hasNext()) {
                E next = it.next();
                if (collection.contains(next)) {
                    it.remove();
                    PLog.logI("CollectionUtils", "removeDuplicate contains duplicate " + next, "0");
                }
            }
        }
    }

    public static <E> void e(Iterable<E> iterable, com.xunmeng.pinduoduo.arch.foundation.a.d<E> dVar) {
        if (!com.android.efix.d.c(new Object[]{iterable, dVar}, null, f22115a, true, 23326).f1422a && iterable != null && dVar != null) {
            Iterator<E> it = iterable.iterator();
            while (it.hasNext()) {
                if (dVar.test(it.next())) {
                    it.remove();
                }
            }
        }
    }

    public static <E> boolean f(Iterable<E> iterable, com.xunmeng.pinduoduo.arch.foundation.a.d<E> dVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{iterable, dVar}, null, f22115a, true, 23327);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (iterable == null || dVar == null) {
            return false;
        }
        for (E e : iterable) {
            if (dVar.test(e)) {
                return true;
            }
        }
        return false;
    }

    public static <E> E g(Iterable<E> iterable, com.xunmeng.pinduoduo.arch.foundation.a.d<E> dVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{iterable, dVar}, null, f22115a, true, 23329);
        if (c.f1422a) {
            return (E) c.b;
        }
        for (E e : iterable) {
            if (dVar.test(e)) {
                return e;
            }
        }
        return null;
    }

    public static <T> T h(List<T> list, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, new Integer(i)}, null, f22115a, true, 23330);
        if (c.f1422a) {
            return (T) c.b;
        }
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
            return (T) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
        }
        if (!NewAppConfig.debuggable()) {
            return null;
        }
        throw new ArrayIndexOutOfBoundsException(i);
    }

    public static <T> List<T> i(List<T> list, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, new Integer(i)}, null, f22115a, true, 23331);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > i) {
            return new ArrayList(list.subList(0, i));
        }
        return list;
    }
}
