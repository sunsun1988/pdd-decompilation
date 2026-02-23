package com.xunmeng.pinduoduo.timeline.new_moments.profile.c;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import com.xunmeng.pinduoduo.timeline.new_moments.profile.a.t;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class l extends com.xunmeng.pinduoduo.social.new_moments.b.a {
    private final MomentsUserProfileInfo p;

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<ab> h() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        MomentsUserProfileInfo momentsUserProfileInfo = this.p;
        if (momentsUserProfileInfo == null) {
            return arrayList;
        }
        if (momentsUserProfileInfo.getTopicEntrance() != null) {
            z = true;
        } else {
            z = false;
        }
        PLog.logI("ProfileTopicEntranceSectionModel", "newCellModels has topicEntrance is " + z, "0");
        if (z) {
            arrayList.add(new t(this.p));
        }
        return arrayList;
    }

    public l(MomentsUserProfileInfo momentsUserProfileInfo) {
        this.p = momentsUserProfileInfo;
        b();
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public int i() {
        return 300007;
    }
}
