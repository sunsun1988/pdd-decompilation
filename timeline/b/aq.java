package com.xunmeng.pinduoduo.timeline.b;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class aq extends CollectionUtils {
    public static <E> void a(List<E> list, Collection<? extends E> collection) {
        if (list != null && collection != null) {
            Iterator<? extends E> it = collection.iterator();
            while (it.hasNext()) {
                E next = it.next();
                if (list.contains(next)) {
                    b(list, next);
                    it.remove();
                    PLog.logI("MomentsCollectionUtils", "replaceDuplicate contains duplicate " + next, "0");
                }
            }
        }
    }

    public static <E> void b(List<E> list, E e) {
        int indexOf = list.indexOf(e);
        if (indexOf != -1) {
            list.set(indexOf, e);
        }
    }
}
