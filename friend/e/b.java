package com.xunmeng.pinduoduo.friend.e;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.event.FriendState;
import com.xunmeng.pinduoduo.social.common.interfaces.ITimelineFriendsInternalService;
import com.xunmeng.router.Router;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends a {
    public b() {
        super(2);
    }

    public void b(FriendInfo friendInfo) {
        if (com.xunmeng.pinduoduo.friend.i.f.h(friendInfo)) {
            return;
        }
        friendInfo.setFriendInfoState(FriendState.FRIENDS.value());
        com.xunmeng.pinduoduo.friend.h.a.a().b(friendInfo);
        a(friendInfo);
        PLog.logI("Pdd.FriendAcceptOperator", "handleActionSuccess: " + friendInfo.toString(), "0");
        com.xunmeng.pinduoduo.friend.c.b.c();
        ((ITimelineFriendsInternalService) Router.build("app_timeline_ITimelineFriendOperate").getGlobalService(ITimelineFriendsInternalService.class)).addFriend(friendInfo);
    }
}
