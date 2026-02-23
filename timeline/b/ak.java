package com.xunmeng.pinduoduo.timeline.b;

import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ak {
    public static com.xunmeng.pinduoduo.social.new_moments.b.a a(List<com.xunmeng.pinduoduo.social.new_moments.b.a> list, int i) {
        if (list == null) {
            return null;
        }
        boolean z = false;
        for (int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1; u >= 0; u--) {
            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, u);
            if (z) {
                if (aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ai) {
                    return aVar;
                }
            } else if ((aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ag) && aVar.i() == i) {
                z = true;
            }
        }
        return null;
    }
}
