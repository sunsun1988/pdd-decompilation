package com.xunmeng.pinduoduo.friend;

import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.interfaces.ITimelineFriendsInternalService;

/* loaded from: classes4.dex */
public final /* synthetic */ class ca implements com.xunmeng.pinduoduo.arch.foundation.a.a {
    private final ITimelineFriendsInternalService c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static com.xunmeng.pinduoduo.arch.foundation.a.a b(ITimelineFriendsInternalService iTimelineFriendsInternalService) {
        return new ca(iTimelineFriendsInternalService);
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
    public void a(Object obj) {
        this.c.addFriend((FriendInfo) obj);
    }

    private ca(ITimelineFriendsInternalService iTimelineFriendsInternalService) {
        this.c = iTimelineFriendsInternalService;
    }
}
