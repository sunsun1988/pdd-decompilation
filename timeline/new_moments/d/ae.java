package com.xunmeng.pinduoduo.timeline.new_moments.d;

import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.timeline.entity.ModuleGuideStarFriendData;
import com.xunmeng.pinduoduo.timeline.entity.MomentModuleData;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ae extends ag {
    public ModuleGuideStarFriendData p;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    protected void A() {
        this.p = null;
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    public void B(MomentModuleData momentModuleData) {
        momentModuleData.setData(JSONFormatUtils.getGson().toJsonTree(this.p));
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<com.xunmeng.pinduoduo.social.new_moments.a.ab> h() {
        if (!r()) {
            return new ArrayList(0);
        }
        ArrayList arrayList = new ArrayList();
        ModuleGuideStarFriendData moduleGuideStarFriendData = this.p;
        if (moduleGuideStarFriendData != null && moduleGuideStarFriendData.isShowCell()) {
            com.xunmeng.pinduoduo.timeline.new_moments.b.h hVar = new com.xunmeng.pinduoduo.timeline.new_moments.b.h();
            hVar.f23870a = this.p;
            arrayList.add(hVar);
            arrayList.add(new com.xunmeng.pinduoduo.social.new_moments.a.ap());
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    public boolean r() {
        ModuleGuideStarFriendData moduleGuideStarFriendData;
        if (M() || (moduleGuideStarFriendData = this.p) == null || !moduleGuideStarFriendData.isShowCell()) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    protected void z(MomentModuleData momentModuleData) {
        if (momentModuleData.getObject() instanceof ModuleGuideStarFriendData) {
            this.p = (ModuleGuideStarFriendData) momentModuleData.getObject();
        }
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public int i() {
        return 100005;
    }
}
