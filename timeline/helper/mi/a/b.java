package com.xunmeng.pinduoduo.timeline.helper.mi.a;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.timeline.entity.MIBaseData;
import com.xunmeng.pinduoduo.timeline.entity.MomentModuleData;
import com.xunmeng.pinduoduo.timeline.new_moments.d.ag;
import com.xunmeng.pinduoduo.timeline.new_moments.d.ai;
import com.xunmeng.pinduoduo.timeline.new_moments.d.v;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b implements a {
    protected final int e;

    /* JADX INFO: Access modifiers changed from: protected */
    public void f(int i, int i2, List<ag> list) {
        if (i < 0 || i >= l.u(list) || i2 == 0) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075dv", "0");
        }
        PLog.logI("MIBaseModuleHelper", "updateModulePosition moduleType = " + this.e + ", index = " + i + ", count = " + i2, "0");
        while (i < l.u(list)) {
            MomentModuleData g = g((ag) l.y(list, i));
            if (g != null) {
                g.setPosition(g.getPosition() + i2);
            }
            i++;
        }
    }

    protected MomentModuleData g(ag agVar) {
        if (agVar != null && agVar.K != null) {
            return agVar.K;
        }
        return null;
    }

    public b(int i) {
        this.e = i;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.xunmeng.pinduoduo.timeline.entity.MIBaseData] */
    @Override // com.xunmeng.pinduoduo.timeline.helper.mi.a.a
    public void a(v<?> vVar, List<ag> list) {
        ?? C = vVar.C();
        if (C != 0 && !com.xunmeng.pinduoduo.social.common.util.a.c(C.getMomentSectionModels())) {
            int indexOf = list.indexOf(vVar);
            if (indexOf < 0) {
                PLog.logI("MIBaseModuleHelper", "modifyModulePosition return, since miModuleIndex < 0, moduleType = " + this.e, "0");
                return;
            }
            int u = l.u(C.getMomentSectionModels());
            PLog.logI("MIBaseModuleHelper", "modifyModulePosition moduleType = " + this.e + ", miModuleIndex = " + indexOf + ", momentSize = " + u, "0");
            f(indexOf + 1, u, list);
            return;
        }
        PLog.logI("MIBaseModuleHelper", "modifyModulePosition return, since miBaseData == null, moduleType = " + this.e, "0");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.xunmeng.pinduoduo.timeline.entity.MIBaseData] */
    @Override // com.xunmeng.pinduoduo.timeline.helper.mi.a.a
    public void b(MIBaseData mIBaseData, v<?> vVar, List<ai> list, List<ag> list2) {
        int i;
        ?? C = vVar.C();
        if (C != 0) {
            int u = l.u(list);
            CollectionUtils.removeDuplicate(C.getMomentSectionModels(), list);
            i = l.u(list) - u;
            PLog.logI("MIBaseModuleHelper", "modifyModulePosition remove old moment, count = " + i + ", moduleType = " + this.e, "0");
        } else {
            i = 0;
        }
        CollectionUtils.removeDuplicate(list, mIBaseData.getMomentSectionModels());
        MomentModuleData momentModuleData = vVar.K;
        if (momentModuleData != null) {
            momentModuleData.setObject(mIBaseData);
        }
        vVar.L(momentModuleData);
        vVar.b();
        int indexOf = list2.indexOf(vVar);
        if (indexOf < 0) {
            PLog.logI("MIBaseModuleHelper", "modifyModulePosition return, since miModuleIndex < 0, moduleType = " + this.e, "0");
            return;
        }
        int u2 = i + l.u(mIBaseData.getMomentSectionModels());
        PLog.logI("MIBaseModuleHelper", "modifyModulePosition moduleType = " + this.e + ", miModuleIndex = " + indexOf + ", count = " + u2, "0");
        f(indexOf + 1, u2, list2);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.xunmeng.pinduoduo.timeline.entity.MIBaseData] */
    @Override // com.xunmeng.pinduoduo.timeline.helper.mi.a.a
    public void c(List<ai> list, v<?> vVar, List<ai> list2, List<ag> list3) {
        ?? C = vVar.C();
        if (C != 0 && !com.xunmeng.pinduoduo.social.common.util.a.c(C.getMomentSectionModels())) {
            CollectionUtils.removeDuplicate(C.getMomentSectionModels(), list2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.xunmeng.pinduoduo.timeline.entity.MIBaseData] */
    @Override // com.xunmeng.pinduoduo.timeline.helper.mi.a.a
    public void d(int i, v<?> vVar, List<ai> list, List<ag> list2) {
        ?? C = vVar.C();
        if (C != 0 && !com.xunmeng.pinduoduo.social.common.util.a.c(C.getMomentSectionModels())) {
            CollectionUtils.removeDuplicate(C.getMomentSectionModels(), list);
        }
        int indexOf = list2.indexOf(vVar);
        if (indexOf < 0) {
            PLog.logI("MIBaseModuleHelper", "reModifyModulePosition return, since miModuleIndex < 0, moduleType = " + this.e, "0");
            return;
        }
        PLog.logI("MIBaseModuleHelper", "reModifyModulePosition moduleType = " + this.e + ", miModuleIndex = " + indexOf + ", count = " + i, "0");
        f(indexOf + 1, i, list2);
    }
}
