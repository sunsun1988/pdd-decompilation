package com.xunmeng.pinduoduo.friend.e;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d extends a {
    public d() {
        super(10);
    }

    public void b(FriendInfo friendInfo) {
        if (com.xunmeng.pinduoduo.friend.i.f.h(friendInfo)) {
            return;
        }
        a(friendInfo);
        PLog.logI("Pdd.FriendBlockOperator", "handleActionSuccess: " + friendInfo.toString(), "0");
    }
}
