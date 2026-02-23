package com.xunmeng.pinduoduo.timeline.new_moments.d;

import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.timeline.entity.MomentModuleData;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class u extends ag {
    public DynamicViewEntity C;
    private final boolean p = com.xunmeng.pinduoduo.timeline.b.ap.aI();

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    protected void A() {
        this.C = null;
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<com.xunmeng.pinduoduo.social.new_moments.a.ab> h() {
        ArrayList arrayList = new ArrayList(0);
        if (!r()) {
            if (this.p) {
                arrayList.add(new com.xunmeng.pinduoduo.timeline.new_moments.b.d());
                arrayList.add(new com.xunmeng.pinduoduo.timeline.new_moments.b.d());
            }
            return arrayList;
        }
        com.xunmeng.pinduoduo.timeline.new_moments.b.j jVar = new com.xunmeng.pinduoduo.timeline.new_moments.b.j();
        jVar.b = this.C;
        jVar.f23872a = com.xunmeng.pinduoduo.timeline.manager.n.f23492a.a(this.C);
        arrayList.add(jVar);
        arrayList.add(new com.xunmeng.pinduoduo.social.new_moments.a.ap());
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    public boolean r() {
        if (M() || this.C == null) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    protected void z(MomentModuleData momentModuleData) {
        if (momentModuleData.getObject() instanceof DynamicViewEntity) {
            this.C = (DynamicViewEntity) momentModuleData.getObject();
        }
    }
}
