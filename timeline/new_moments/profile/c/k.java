package com.xunmeng.pinduoduo.timeline.new_moments.profile.c;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class k extends com.xunmeng.pinduoduo.social.new_moments.b.a {
    private final MomentsUserProfileInfo p;
    private final boolean q;

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<ab> h() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        MomentsUserProfileInfo momentsUserProfileInfo = this.p;
        if (momentsUserProfileInfo == null) {
            return arrayList;
        }
        if (!this.q && momentsUserProfileInfo.hasTopRecGoods()) {
            z = true;
        } else {
            z = false;
        }
        PLog.logI("ProfileTopRecGoodsSectionModel", "newCellModels has topRecGoods is " + z, "0");
        if (z) {
            arrayList.add(new com.xunmeng.pinduoduo.timeline.new_moments.profile.a.j(this.p));
        }
        return arrayList;
    }

    public k(MomentsUserProfileInfo momentsUserProfileInfo, boolean z) {
        this.p = momentsUserProfileInfo;
        this.q = z;
        b();
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public int i() {
        return 300008;
    }
}
