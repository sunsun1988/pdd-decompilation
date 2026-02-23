package com.xunmeng.pinduoduo.timeline.momentchat.e;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.chat.api.service.message.ConversationEntity;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.timeline.extension.friends.TimelineFriend;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    public static FriendInfo a(ConversationEntity conversationEntity) {
        FriendInfo friendInfo = new FriendInfo();
        if (conversationEntity != null) {
            friendInfo.setDisplayName(conversationEntity.getNickName());
            friendInfo.setAvatar(conversationEntity.getLogo());
            friendInfo.setScid(conversationEntity.getUid());
            friendInfo.setChatType(conversationEntity.getType());
            friendInfo.setGroupMemberCount(conversationEntity.getGroupNum());
            friendInfo.setStickTop(conversationEntity.isTop());
            try {
                friendInfo.setDisplayNamePinyin(JSONFormatUtils.fromJson2List(conversationEntity.getPinyin(), TimelineFriend.PinyinEntity.class));
            } catch (Throwable th) {
                ThrowableExtension.printStackTrace(th);
            }
        }
        return friendInfo;
    }

    public static User b(FriendInfo friendInfo) {
        User user = new User();
        user.setScid(friendInfo.getScid());
        user.setDisplayName(friendInfo.getDisplayName());
        user.setAvatar(friendInfo.getAvatar());
        user.setChatType(friendInfo.getChatType());
        user.setGroupMemberCount(friendInfo.getGroupMemberCount());
        boolean z = true;
        if (friendInfo.getFriendShipStatus() != 1) {
            z = false;
        }
        user.setFriend(z);
        return user;
    }

    public static TimelineFriend c(User user) {
        FriendInfo friendInfo = new FriendInfo();
        friendInfo.setScid(user.getScid());
        friendInfo.setAvatar(user.getAvatar());
        friendInfo.setDisplayName(user.getDisplayName());
        return friendInfo;
    }
}
