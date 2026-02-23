package com.xunmeng.pinduoduo.friend.e;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.event.FriendState;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c extends a {
    public c() {
        super(1);
    }

    public void b(FriendInfo friendInfo) {
        if (com.xunmeng.pinduoduo.friend.i.f.h(friendInfo)) {
            return;
        }
        friendInfo.setFriendInfoState(FriendState.APPLYING.value());
        com.xunmeng.pinduoduo.friend.h.a.a().b(friendInfo);
        a(friendInfo);
        PLog.logI("Pdd.FriendAddOperator", "handleActionSuccess: " + friendInfo, "0");
    }

    public void c(FriendInfo friendInfo, int i) {
        if (!com.xunmeng.pinduoduo.friend.i.f.h(friendInfo) && 53201 == i) {
            friendInfo.setFriendInfoState(FriendState.FRIENDS.value());
            com.xunmeng.pinduoduo.friend.h.a.a().b(friendInfo);
            a(friendInfo);
            PLog.logI("Pdd.FriendAddOperator", "handleActionFailure: " + friendInfo, "0");
        }
    }
}
