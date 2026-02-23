package com.xunmeng.pinduoduo.timeline.new_moments.d;

import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.timeline.entity.FriendOpRedEnvelopeModuleData;
import com.xunmeng.pinduoduo.timeline.entity.MomentModuleData;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class o extends ag {
    public int p = -1;
    public FriendOpRedEnvelopeModuleData q;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    protected void A() {
        this.q = null;
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<com.xunmeng.pinduoduo.social.new_moments.a.ab> h() {
        ArrayList arrayList = new ArrayList(0);
        if (!r()) {
            return arrayList;
        }
        FriendOpRedEnvelopeModuleData friendOpRedEnvelopeModuleData = this.q;
        if (friendOpRedEnvelopeModuleData != null && !friendOpRedEnvelopeModuleData.getItemInfoList().isEmpty()) {
            com.xunmeng.pinduoduo.timeline.new_moments.b.m mVar = new com.xunmeng.pinduoduo.timeline.new_moments.b.m();
            mVar.f23875a = this.p;
            mVar.b = this.q;
            arrayList.add(mVar);
            arrayList.add(new com.xunmeng.pinduoduo.social.new_moments.a.ap());
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    public void B(MomentModuleData momentModuleData) {
        momentModuleData.setData(JSONFormatUtils.getGson().toJsonTree(this.q));
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    public boolean r() {
        FriendOpRedEnvelopeModuleData friendOpRedEnvelopeModuleData;
        if (M() || (friendOpRedEnvelopeModuleData = this.q) == null || friendOpRedEnvelopeModuleData.getItemInfoList().isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    protected void z(MomentModuleData momentModuleData) {
        this.p = momentModuleData.getType();
        if (momentModuleData.getObject() instanceof FriendOpRedEnvelopeModuleData) {
            this.q = (FriendOpRedEnvelopeModuleData) momentModuleData.getObject();
        }
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public int i() {
        return this.p;
    }
}
