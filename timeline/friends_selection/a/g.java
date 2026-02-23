package com.xunmeng.pinduoduo.timeline.friends_selection.a;

import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.util.bv;
import java.util.Comparator;

/* loaded from: classes6.dex */
public final /* synthetic */ class g implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    static final Comparator f23148a = new g();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return bv.d((FriendInfo) obj, (FriendInfo) obj2);
    }

    private g() {
    }
}
