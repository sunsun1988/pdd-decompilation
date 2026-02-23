package com.xunmeng.pinduoduo.timeline.new_moments.d;

import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.timeline.entity.MIBaseData;
import com.xunmeng.pinduoduo.timeline.entity.MomentModuleData;
import com.xunmeng.pinduoduo.timeline.helper.mi.MIModule;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class v<D extends MIBaseData> extends ag {
    private final int F;
    protected D p;
    public com.xunmeng.pinduoduo.timeline.helper.mi.a.b q;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    protected void A() {
        this.p = null;
    }

    abstract void E(MomentModuleData momentModuleData);

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    public void B(MomentModuleData momentModuleData) {
        if (this.p != null) {
            momentModuleData.setData(JSONFormatUtils.getGson().toJsonTree(this.p));
        }
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<com.xunmeng.pinduoduo.social.new_moments.a.ab> h() {
        ArrayList arrayList = new ArrayList(0);
        int moduleViewType = MIModule.getModuleViewType(this.F);
        if (r() && moduleViewType != -1) {
            com.xunmeng.pinduoduo.timeline.new_moments.b.b bVar = new com.xunmeng.pinduoduo.timeline.new_moments.b.b(moduleViewType);
            bVar.a(this.p);
            arrayList.add(bVar);
        }
        return arrayList;
    }

    public v(int i) {
        this.F = i;
        this.q = MIModule.getHelper(i);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    public boolean r() {
        D d;
        if (M() || (d = this.p) == null || com.xunmeng.pinduoduo.social.common.util.a.c(d.getMomentSectionModels())) {
            return false;
        }
        return true;
    }

    public void D(D d) {
        this.p = d;
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    protected void z(MomentModuleData momentModuleData) {
        E(momentModuleData);
    }

    public D C() {
        return this.p;
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public int i() {
        return this.F;
    }
}
