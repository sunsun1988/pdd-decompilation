package com.xunmeng.pinduoduo.timeline.helper.mi.a;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.timeline.new_moments.d.ag;
import com.xunmeng.pinduoduo.timeline.new_moments.d.ai;
import com.xunmeng.pinduoduo.timeline.new_moments.d.v;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c extends b {
    public c() {
        super(48);
    }

    @Override // com.xunmeng.pinduoduo.timeline.helper.mi.a.b, com.xunmeng.pinduoduo.timeline.helper.mi.a.a
    public void c(List<ai> list, v<?> vVar, List<ai> list2, List<ag> list3) {
        super.c(list, vVar, list2, list3);
        int indexOf = list3.indexOf(vVar);
        if (indexOf < 0) {
            PLog.logI("MITopRecommendHeaderHelper", "reModifyModulePosition return, since miModuleIndex < 0, moduleType = " + this.e, "0");
            return;
        }
        int u = l.u(list);
        PLog.logI("MITopRecommendHeaderHelper", "reModifyModulePosition moduleType = " + this.e + ", miModuleIndex = " + indexOf + ", patchMomentSectionModels = " + u, "0");
        f(indexOf, u, list3);
    }
}
