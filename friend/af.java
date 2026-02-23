package com.xunmeng.pinduoduo.friend;

import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import java.util.Comparator;

/* loaded from: classes4.dex */
public final /* synthetic */ class af implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    static final Comparator f15378a = new af();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return com.xunmeng.pinduoduo.social.common.util.bv.d((FriendInfo) obj, (FriendInfo) obj2);
    }

    private af() {
    }
}
