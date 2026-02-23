package com.xunmeng.pinduoduo.timeline.entity;

import com.xunmeng.pinduoduo.timeline.template.TimelineFriendRequestEntity;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class FriendRequestTrackable extends Trackable<TimelineFriendRequestEntity.UserInfo> {
    public int idx;

    public FriendRequestTrackable(TimelineFriendRequestEntity.UserInfo userInfo, int i) {
        super(userInfo);
        this.idx = i;
    }
}
