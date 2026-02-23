package com.xunmeng.pinduoduo.timeline.new_moments.profile.c;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.new_moments.a.ab;
import com.xunmeng.pinduoduo.social.new_moments.a.ap;
import com.xunmeng.pinduoduo.social.new_moments.a.aq;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import com.xunmeng.pinduoduo.timeline.new_moments.profile.a.q;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class d extends com.xunmeng.pinduoduo.social.new_moments.b.a {
    public static com.android.efix.a p;
    private MomentsUserProfileInfo.RecFriendsListInfo r;
    private MomentsUserProfileInfo s;
    private String t = com.pushsdk.a.d;

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public List<ab> h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, p, false, 17308);
        if (c.f1422a) {
            return (List) c.b;
        }
        ArrayList arrayList = new ArrayList();
        if (this.s == null) {
            return arrayList;
        }
        MomentsUserProfileInfo.RecFriendsListInfo recFriendsListInfo = this.r;
        if (recFriendsListInfo != null && recFriendsListInfo.isShow()) {
            List<FriendInfo> recUserList = this.r.getRecUserList();
            if (!recUserList.isEmpty()) {
                if (!this.s.getUserInfo().isFriend() && !this.s.getUserInfo().isSelf()) {
                    arrayList.add(new ap());
                } else {
                    arrayList.add(new aq(this.t));
                }
                arrayList.add(new com.xunmeng.pinduoduo.timeline.new_moments.profile.a.c(this.s));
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

    public void q(boolean z) {
        MomentsUserProfileInfo momentsUserProfileInfo;
        int i;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, p, false, 17307).f1422a || (momentsUserProfileInfo = this.s) == null) {
            return;
        }
        if (momentsUserProfileInfo.getUserInfo().isFriend() || this.s.getUserInfo().isSelf()) {
            if (this.s.getUserInfo().isSelf()) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075ke", "0");
                if (z) {
                    i = R.string.app_timeline_profile_bottom_rec_header_self_no_more;
                } else {
                    i = R.string.app_timeline_profile_bottom_rec_header_self_empty;
                }
                this.t = ImString.get(i);
            } else if (!z) {
                this.t = ImString.get(R.string.app_timeline_profile_bottom_rec_header_other_empty);
            } else if (TextUtils.isEmpty(this.s.getFooterText())) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075kf", "0");
                this.t = ImString.get(R.string.moment_footer_text_v2);
            } else {
                this.t = this.s.getFooterText();
            }
        }
    }

    public d(MomentsUserProfileInfo momentsUserProfileInfo) {
        this.s = momentsUserProfileInfo;
        if (momentsUserProfileInfo != null) {
            this.r = momentsUserProfileInfo.getRecFriendsListInfo();
        }
    }

    @Override // com.xunmeng.pinduoduo.social.new_moments.b.a
    public int i() {
        return 300011;
    }
}
