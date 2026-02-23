package com.xunmeng.pinduoduo.friend.e;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.event.FriendState;
import com.xunmeng.pinduoduo.social.common.interfaces.ITimelineFriendsInternalService;
import com.xunmeng.router.Router;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e extends a {
    public e() {
        super(4);
    }

    public void b(FriendInfo friendInfo) {
        if (com.xunmeng.pinduoduo.friend.i.f.h(friendInfo)) {
            return;
        }
        friendInfo.setFriendInfoState(FriendState.STRANGERS.value());
        com.xunmeng.pinduoduo.friend.h.a.a().b(friendInfo);
        a(friendInfo);
        ((ITimelineFriendsInternalService) Router.build("app_timeline_ITimelineFriendOperate").getGlobalService(ITimelineFriendsInternalService.class)).deleteFriend(friendInfo);
        PLog.logI("Pdd.FriendDeleteOperator", "handleActionSuccess: " + friendInfo.toString(), "0");
    }

    public void c(FriendInfo friendInfo, int i) {
        if (!com.xunmeng.pinduoduo.friend.i.f.h(friendInfo) && 53202 == i) {
            friendInfo.setFriendInfoState(FriendState.STRANGERS.value());
            com.xunmeng.pinduoduo.friend.h.a.a().b(friendInfo);
            a(friendInfo);
            PLog.logI("Pdd.FriendDeleteOperator", "handleActionFailure: " + friendInfo.toString(), "0");
        }
    }
}
