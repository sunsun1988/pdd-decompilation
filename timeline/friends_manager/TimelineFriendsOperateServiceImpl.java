package com.xunmeng.pinduoduo.timeline.friends_manager;

import com.xunmeng.pinduoduo.social.common.interfaces.ITimelineFriendsInternalService;
import com.xunmeng.pinduoduo.timeline.extension.friends.ITimelineFriendOperate;
import com.xunmeng.pinduoduo.timeline.extension.friends.TimelineFriend;
import java.util.List;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TimelineFriendsOperateServiceImpl implements ITimelineFriendsInternalService, ITimelineFriendOperate {
    @Override // com.xunmeng.pinduoduo.social.common.interfaces.ITimelineFriendsInternalService
    public void addFriend(TimelineFriend timelineFriend) {
        a.b().h(timelineFriend);
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.friends.ITimelineFriendOperate
    public List<TimelineFriend> blockGetCacheUsers(List<String> list) {
        return a.b().l(list);
    }

    @Override // com.xunmeng.pinduoduo.social.common.interfaces.ITimelineFriendsInternalService
    public void deleteFriend(TimelineFriend timelineFriend) {
        a.b().i(timelineFriend);
    }

    @Override // com.xunmeng.pinduoduo.social.common.interfaces.ITimelineFriendsInternalService
    public Set<TimelineFriend> getAllFriends() {
        return a.b().n();
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.friends.ITimelineFriendOperate
    public List getCacheUsers(List list) {
        return com.xunmeng.pinduoduo.timeline.extension.friends.a.a(this, list);
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.friends.ITimelineFriendOperate
    public List<TimelineFriend> getCacheUsers(List<String> list, boolean z) {
        return a.b().k(list, z);
    }

    @Override // com.xunmeng.pinduoduo.social.common.interfaces.ITimelineFriendsInternalService
    public String getFullVersion() {
        return a.b().e();
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.friends.ITimelineFriendOperate
    public void loadUsers(List<String> list, ITimelineFriendOperate.a aVar, boolean z) {
        a.b().m(list, aVar, z);
    }

    @Override // com.xunmeng.pinduoduo.social.common.interfaces.ITimelineFriendsInternalService, com.xunmeng.pinduoduo.timeline.extension.friends.ITimelineFriendOperate
    public void sync() {
        a.b().g();
    }

    @Override // com.xunmeng.pinduoduo.social.common.interfaces.ITimelineFriendsInternalService
    public void syncFriends(List<? extends TimelineFriend> list, String str) {
        a.b().d(list, str);
    }

    @Override // com.xunmeng.pinduoduo.social.common.interfaces.ITimelineFriendsInternalService
    public void syncUsers(List<? extends TimelineFriend> list) {
        a.b().f(list);
    }

    @Override // com.xunmeng.pinduoduo.social.common.interfaces.ITimelineFriendsInternalService
    public void update(TimelineFriend timelineFriend, boolean z) {
        a.b().j(timelineFriend, z);
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.friends.ITimelineFriendOperate
    public void loadUsers(List list, ITimelineFriendOperate.a aVar) {
        com.xunmeng.pinduoduo.timeline.extension.friends.a.b(this, list, aVar);
    }

    @Override // com.xunmeng.pinduoduo.social.common.interfaces.ITimelineFriendsInternalService
    public void syncFriends(List list) {
        com.xunmeng.pinduoduo.social.common.interfaces.b.a(this, list);
    }
}
