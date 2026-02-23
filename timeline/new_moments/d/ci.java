package com.xunmeng.pinduoduo.timeline.new_moments.d;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.timeline.entity.LittleFriendRecData;
import com.xunmeng.pinduoduo.timeline.entity.LittleFriendRecInfo;
import com.xunmeng.pinduoduo.timeline.entity.MomentModuleData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ci extends ag {
    public LittleFriendRecData p;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    protected void A() {
        q(null);
    }

    public void C(int i) {
        LittleFriendRecData littleFriendRecData = this.p;
        if (littleFriendRecData != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(littleFriendRecData.getFriendInfoList());
            while (V.hasNext()) {
                LittleFriendRecInfo littleFriendRecInfo = (LittleFriendRecInfo) V.next();
                if (littleFriendRecInfo != null) {
                    littleFriendRecInfo.setShowScene(i);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<com.xunmeng.pinduoduo.social.new_moments.a.ab> h() {
        ArrayList arrayList = new ArrayList(0);
        if (!r()) {
            return arrayList;
        }
        LittleFriendRecData littleFriendRecData = this.p;
        if (littleFriendRecData != null) {
            if (!littleFriendRecData.getFriendInfoList().isEmpty()) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075km", "0");
                com.xunmeng.pinduoduo.timeline.new_moments.b.g gVar = new com.xunmeng.pinduoduo.timeline.new_moments.b.g();
                gVar.f23869a = this.p;
                arrayList.add(gVar);
                arrayList.add(new com.xunmeng.pinduoduo.social.new_moments.a.ap());
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075kn", "0");
            }
        }
        return arrayList;
    }

    public void q(LittleFriendRecData littleFriendRecData) {
        this.p = littleFriendRecData;
        if (littleFriendRecData != null) {
            C(littleFriendRecData.getShowScene());
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    public void B(MomentModuleData momentModuleData) {
        momentModuleData.setData(JSONFormatUtils.getGson().toJsonTree(this.p));
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    public boolean r() {
        if (M() || this.p == null) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.d.ag
    protected void z(MomentModuleData momentModuleData) {
        if (momentModuleData.getObject() instanceof LittleFriendRecData) {
            q((LittleFriendRecData) momentModuleData.getObject());
        }
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public int i() {
        return 34;
    }
}
