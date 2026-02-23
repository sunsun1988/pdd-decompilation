package com.xunmeng.pinduoduo.timeline.new_moments.profile.c;

import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import com.xunmeng.pinduoduo.social.new_moments.a.ap;
import com.xunmeng.pinduoduo.social.new_moments.a.aq;
import com.xunmeng.pinduoduo.social.new_moments.a.ar;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import com.xunmeng.pinduoduo.timeline.new_moments.profile.a.q;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e extends com.xunmeng.pinduoduo.social.new_moments.b.a {
    public MomentsUserProfileInfo.RecFriendsListInfo p;
    private MomentsUserProfileInfo q;

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<ab> h() {
        int i;
        ArrayList arrayList = new ArrayList();
        if (this.q == null) {
            return arrayList;
        }
        MomentsUserProfileInfo.RecFriendsListInfo recFriendsListInfo = this.p;
        if (recFriendsListInfo != null && recFriendsListInfo.isShow()) {
            List<FriendInfo> recUserList = this.p.getRecUserList();
            if (!recUserList.isEmpty()) {
                if (!this.q.getUserInfo().isApply()) {
                    Object[] objArr = new Object[1];
                    if (this.q.getUserInfo().getGender() == 1) {
                        i = R.string.app_timeline_male;
                    } else {
                        i = R.string.app_timeline_female;
                    }
                    objArr[0] = ImString.getString(i);
                    arrayList.add(new aq(ImString.format(R.string.app_timeline_profile_see_moments, objArr)));
                    arrayList.add(new ap());
                }
                arrayList.add(new ar(ImString.getString((int) R.string.app_timeline_profile_recommend_friend_title), false));
            }
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(recUserList);
            while (V.hasNext()) {
                FriendInfo friendInfo = (FriendInfo) V.next();
                if (friendInfo != null) {
                    arrayList.add(new q(friendInfo));
                }
            }
        }
        return arrayList;
    }

    public e(MomentsUserProfileInfo momentsUserProfileInfo) {
        this.q = momentsUserProfileInfo;
        if (momentsUserProfileInfo != null) {
            this.p = momentsUserProfileInfo.getRecFriendsListInfo();
        }
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public int i() {
        return 300002;
    }
}
