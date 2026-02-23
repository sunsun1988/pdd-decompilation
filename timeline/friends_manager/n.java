package com.xunmeng.pinduoduo.timeline.friends_manager;

import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.timeline.entity.ExtUserInfo;
import com.xunmeng.pinduoduo.timeline.extension.friends.TimelineFriend;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class n {
    public static TimelineFriend a(String str, ExtUserInfo extUserInfo) {
        if (extUserInfo == null) {
            return null;
        }
        TimelineFriend timelineFriend = new TimelineFriend();
        timelineFriend.setScid(str);
        timelineFriend.setNickname(extUserInfo.getNickname());
        timelineFriend.setDisplayName(extUserInfo.getDisplayName());
        timelineFriend.setAvatar(extUserInfo.getAvatarNew());
        return timelineFriend;
    }

    public static FriendInfo b(TimelineFriend timelineFriend) {
        if (timelineFriend instanceof FriendInfo) {
            return (FriendInfo) timelineFriend;
        }
        FriendInfo friendInfo = new FriendInfo();
        friendInfo.setScid(timelineFriend.getScid());
        friendInfo.setAvatar(timelineFriend.getAvatar());
        friendInfo.setDisplayName(timelineFriend.getDisplayName());
        friendInfo.setDisplayNamePinyin(timelineFriend.getDisplayNamePinyin());
        friendInfo.setNickname(timelineFriend.getNickname());
        friendInfo.setNicknamePinyin(timelineFriend.getNicknamePinyin());
        return friendInfo;
    }
}
