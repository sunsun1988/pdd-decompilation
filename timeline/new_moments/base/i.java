package com.xunmeng.pinduoduo.timeline.new_moments.base;

import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import java.util.List;

/* loaded from: classes6.dex */
public abstract /* synthetic */ class i {
    public static void a(h hVar, a aVar, ab abVar, int i) {
        if (aVar != null) {
            aVar.j(abVar);
        }
    }

    public static void b(h hVar, a aVar, List list, int i) {
        if (aVar != null && list != null && !list.isEmpty() && i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
            aVar.j((ab) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i));
        }
    }
}
