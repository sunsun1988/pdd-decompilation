package com.xunmeng.pinduoduo.friend.entity;

import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ApplicationFriendInfoTrackable extends Trackable<FriendInfo> {
    public int idx;

    public ApplicationFriendInfoTrackable(FriendInfo friendInfo, int i) {
        super(friendInfo);
        this.idx = i;
    }
}
