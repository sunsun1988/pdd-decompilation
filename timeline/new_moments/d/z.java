package com.xunmeng.pinduoduo.timeline.new_moments.d;

import com.xunmeng.pinduoduo.timeline.entity.MIBaseData;
import com.xunmeng.pinduoduo.timeline.entity.MomentModuleData;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class z extends v<MIBaseData> {
    public z() {
        super(48);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.v
    void E(MomentModuleData momentModuleData) {
        if (momentModuleData.getObject() instanceof MIBaseData) {
            D((MIBaseData) momentModuleData.getObject());
        }
    }
}
