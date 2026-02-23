package com.xunmeng.pinduoduo.timeline.new_moments.profile.c;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b extends com.xunmeng.pinduoduo.social.new_moments.b.a {
    private final MomentsUserProfileInfo p;

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<ab> h() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        MomentsUserProfileInfo momentsUserProfileInfo = this.p;
        if (momentsUserProfileInfo == null) {
            return arrayList;
        }
        if (momentsUserProfileInfo.getBottomEmptyModule() != null) {
            z = true;
        } else {
            z = false;
        }
        PLog.logI("ProfileEmptySectionModel", "newCellModels has emptyCell is " + z, "0");
        if (z) {
            arrayList.add(new com.xunmeng.pinduoduo.timeline.new_moments.profile.a.g(this.p));
        }
        return arrayList;
    }

    public b(MomentsUserProfileInfo momentsUserProfileInfo) {
        this.p = momentsUserProfileInfo;
        b();
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public int i() {
        return 300009;
    }
}
