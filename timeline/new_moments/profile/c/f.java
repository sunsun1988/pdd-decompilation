package com.xunmeng.pinduoduo.timeline.new_moments.profile.c;

import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import com.xunmeng.pinduoduo.social.new_moments.a.ap;
import com.xunmeng.pinduoduo.timeline.b.bc;
import com.xunmeng.pinduoduo.timeline.entity.ExtUserInfo;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import com.xunmeng.pinduoduo.timeline.new_moments.profile.a.m;
import com.xunmeng.pinduoduo.timeline.new_moments.profile.a.n;
import com.xunmeng.pinduoduo.timeline.new_moments.profile.a.o;
import com.xunmeng.pinduoduo.timeline.new_moments.profile.a.r;
import com.xunmeng.pinduoduo.timeline.new_moments.profile.a.t;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class f extends com.xunmeng.pinduoduo.social.new_moments.b.a {
    private final MomentsUserProfileInfo p;
    private final boolean q;
    private final String r;

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<ab> h() {
        ArrayList arrayList = new ArrayList();
        MomentsUserProfileInfo momentsUserProfileInfo = this.p;
        if (momentsUserProfileInfo == null) {
            return arrayList;
        }
        arrayList.add(new com.xunmeng.pinduoduo.timeline.new_moments.profile.a.l(momentsUserProfileInfo));
        if (this.p.isCloseAccount()) {
            return arrayList;
        }
        if (bc.a(this.p.getOtherScid(), this.p)) {
            arrayList.add(new com.xunmeng.pinduoduo.timeline.new_moments.profile.a.i(this.p));
        }
        if (this.p.hasCommonInterestCell()) {
            arrayList.add(new m(this.p));
        }
        if (this.p.hasMedalEntranceCell()) {
            arrayList.add(new o(this.p));
        }
        ExtUserInfo userInfo = this.p.getUserInfo();
        if (userInfo.isFriend() && this.p.getPublishStatus() == 4) {
            arrayList.add(new com.xunmeng.pinduoduo.timeline.new_moments.profile.a.e(this.p));
        } else if (userInfo.isFriend() || userInfo.isBeApplied()) {
            arrayList.add(new com.xunmeng.pinduoduo.timeline.new_moments.profile.a.k(this.p));
        }
        if (this.p.getInviteOpenModule() != null) {
            arrayList.add(new n(this.p));
        }
        if (this.p.hasAddFriendCell()) {
            arrayList.add(new com.xunmeng.pinduoduo.timeline.new_moments.profile.a.b(this.p, this.r));
        }
        if (!ci.ao()) {
            if (this.p.getTopicEntrance() != null) {
                arrayList.add(new t(this.p));
            }
            if (this.p.getLowActiveCellVo() != null) {
                arrayList.add(new r(this.p));
            }
            if (!this.q && this.p.hasTopRecGoods()) {
                arrayList.add(new com.xunmeng.pinduoduo.timeline.new_moments.profile.a.j(this.p));
            }
            if (this.p.isShowFilter()) {
                arrayList.add(new com.xunmeng.pinduoduo.timeline.new_moments.profile.a.h(this.p));
            } else {
                arrayList.add(new ap());
            }
        }
        return arrayList;
    }

    public f(MomentsUserProfileInfo momentsUserProfileInfo, boolean z, String str) {
        this.p = momentsUserProfileInfo;
        this.q = z;
        this.r = str;
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public int i() {
        return 300000;
    }
}
