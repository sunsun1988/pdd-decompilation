package com.xunmeng.pinduoduo.friend.e;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.event.FriendState;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g extends a {
    public g() {
        super(9);
    }

    public void b(FriendInfo friendInfo) {
        if (com.xunmeng.pinduoduo.friend.i.f.h(friendInfo)) {
            return;
        }
        friendInfo.setFriendInfoState(FriendState.REQUEST_RECALLED.value());
        com.xunmeng.pinduoduo.friend.h.a.a().b(friendInfo);
        a(friendInfo);
        PLog.logI("Pdd.FriendRecallRequestOperator", "handleActionSuccess: " + friendInfo.toString(), "0");
    }

    public void c(FriendInfo friendInfo, int i) {
        if (!com.xunmeng.pinduoduo.friend.i.f.h(friendInfo) && 53222 == i) {
            friendInfo.setFriendInfoState(FriendState.FRIENDS.value());
            com.xunmeng.pinduoduo.friend.h.a.a().b(friendInfo);
            a(friendInfo);
            PLog.logI("Pdd.FriendRecallRequestOperator", "handleActionFailure: " + friendInfo.toString(), "0");
        }
    }
}
