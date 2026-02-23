package com.xunmeng.pinduoduo.timeline.new_moments.d;

import com.xunmeng.pinduoduo.timeline.entity.MomentModuleData;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ab extends ag {
    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<com.xunmeng.pinduoduo.social.new_moments.a.ab> h() {
        ArrayList arrayList = new ArrayList(0);
        MomentModuleData momentModuleData = this.K;
        if (momentModuleData != null && momentModuleData.getPreLoadPos() != null) {
            com.xunmeng.pinduoduo.timeline.new_moments.b.c cVar = new com.xunmeng.pinduoduo.timeline.new_moments.b.c();
            cVar.f23866a = momentModuleData;
            arrayList.add(cVar);
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public int i() {
        return 100003;
    }
}
