package com.xunmeng.pinduoduo.timeline.entity.trackable;

import com.android.efix.a;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class AddFriendItemTrackable extends Trackable<FriendInfo> {
    public static a efixTag;
    private final int position;

    public AddFriendItemTrackable(FriendInfo friendInfo, int i) {
        super(friendInfo);
        this.position = i;
    }

    public int getPosition() {
        return this.position;
    }
}
