package com.xunmeng.pinduoduo.timeline.new_moments.d;

import com.xunmeng.pinduoduo.timeline.entity.MomentAdditionABTriggerData;
import com.xunmeng.pinduoduo.timeline.entity.MomentModuleData;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ad extends ag {
    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<com.xunmeng.pinduoduo.social.new_moments.a.ab> h() {
        ArrayList arrayList = new ArrayList(0);
        MomentModuleData momentModuleData = this.K;
        if (momentModuleData != null && (momentModuleData.getObject() instanceof MomentAdditionABTriggerData)) {
            com.xunmeng.pinduoduo.timeline.new_moments.b.n nVar = new com.xunmeng.pinduoduo.timeline.new_moments.b.n();
            nVar.f23876a = (MomentAdditionABTriggerData) momentModuleData.getObject();
            arrayList.add(nVar);
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public int i() {
        return 100001;
    }
}
