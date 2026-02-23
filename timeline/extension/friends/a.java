package com.xunmeng.pinduoduo.timeline.extension.friends;

import com.xunmeng.pinduoduo.timeline.extension.friends.ITimelineFriendOperate;
import java.util.List;

/* loaded from: classes6.dex */
public abstract /* synthetic */ class a {
    public static List a(ITimelineFriendOperate iTimelineFriendOperate, List list) {
        return iTimelineFriendOperate.getCacheUsers(list, true);
    }

    public static void b(ITimelineFriendOperate iTimelineFriendOperate, List list, ITimelineFriendOperate.a aVar) {
        iTimelineFriendOperate.loadUsers(list, aVar, false);
    }
}
