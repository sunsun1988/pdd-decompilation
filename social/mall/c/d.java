package com.xunmeng.pinduoduo.social.mall.c;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.social.mall.entity.RecMallMoment;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    public static void a(List<RecMallMoment> list) {
        if (list != null && l.u(list) != 0) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                RecMallMoment recMallMoment = (RecMallMoment) V.next();
                if (recMallMoment == null || !com.xunmeng.pinduoduo.social.mall.common.a.a(recMallMoment.getBroadcast().getType())) {
                    V.remove();
                }
            }
        }
    }
}
