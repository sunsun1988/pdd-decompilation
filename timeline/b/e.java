package com.xunmeng.pinduoduo.timeline.b;

import com.xunmeng.pinduoduo.social.common.entity.Moment;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e extends com.xunmeng.pinduoduo.social.common.util.ai {
    public static void d(List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> list, int i) {
        e(list, i, false);
    }

    public static void e(List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> list, int i, boolean z) {
        Moment moment;
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.timeline.new_moments.d.ai aiVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ai) V.next();
                if (aiVar != null && (moment = aiVar.u) != null && (z || moment.getTrendSourceType() == -1)) {
                    moment.setTrendSourceType(i);
                }
            }
        }
    }
}
