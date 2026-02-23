package com.xunmeng.pinduoduo.timeline.new_moments.d;

import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.timeline.entity.MomentModuleData;
import com.xunmeng.pinduoduo.timeline.entity.RecentLockedTrendData;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class af extends ag {
    public RecentLockedTrendData p;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    protected void A() {
        this.p = null;
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<com.xunmeng.pinduoduo.social.new_moments.a.ab> h() {
        ArrayList arrayList = new ArrayList(0);
        if (!r()) {
            return arrayList;
        }
        com.xunmeng.pinduoduo.timeline.new_moments.b.l lVar = new com.xunmeng.pinduoduo.timeline.new_moments.b.l();
        lVar.f23874a = this.p;
        arrayList.add(lVar);
        arrayList.add(new com.xunmeng.pinduoduo.social.new_moments.a.ap());
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    public void B(MomentModuleData momentModuleData) {
        momentModuleData.setData(JSONFormatUtils.getGson().toJsonTree(this.p));
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    public boolean r() {
        RecentLockedTrendData recentLockedTrendData;
        RecentLockedTrendData.LockedModule lockedModule;
        if (M() || (recentLockedTrendData = this.p) == null || (lockedModule = recentLockedTrendData.getLockedModule()) == null || lockedModule.getUser() == null) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    protected void z(MomentModuleData momentModuleData) {
        if (momentModuleData.getObject() instanceof RecentLockedTrendData) {
            this.p = (RecentLockedTrendData) momentModuleData.getObject();
        }
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public int i() {
        return 670;
    }
}
