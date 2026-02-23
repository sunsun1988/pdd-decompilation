package com.xunmeng.pinduoduo.classification.j;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.classification.entity.k;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static k a(List<k> list, int i) {
        CollectionUtils.removeNull(list);
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                k kVar = (k) V.next();
                if (kVar.g() && kVar.f() == i) {
                    return kVar;
                }
            }
        }
        return null;
    }
}
