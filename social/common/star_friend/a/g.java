package com.xunmeng.pinduoduo.social.common.star_friend.a;

import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g extends a {
    public g() {
        super(8);
    }

    @Override // com.xunmeng.pinduoduo.social.common.star_friend.a.c
    public <T extends FriendInfo> void c(T t) {
        d(Collections.singletonList(t));
    }

    @Override // com.xunmeng.pinduoduo.social.common.star_friend.a.c
    public <T extends FriendInfo> void d(List<T> list) {
        a(list);
    }
}
