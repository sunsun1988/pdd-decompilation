package com.xunmeng.pinduoduo.friend.e;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.event.FriendState;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f extends a {
    public f() {
        super(6);
    }

    public void b(FriendInfo friendInfo) {
        if (com.xunmeng.pinduoduo.friend.i.f.h(friendInfo)) {
            return;
        }
        friendInfo.setFriendInfoState(FriendState.REC_IGNORE.value());
        com.xunmeng.pinduoduo.friend.h.a.a().b(friendInfo);
        a(friendInfo);
        PLog.logI("Pdd.FriendRecIgnoreOperator", "handleActionSuccess: " + friendInfo.toString(), "0");
    }
}
