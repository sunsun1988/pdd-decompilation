package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.group;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group.GetGroupInfoHttpCall;

/* loaded from: classes3.dex */
public final /* synthetic */ class b implements com.xunmeng.pinduoduo.arch.foundation.a.d {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.d f10904a = new b();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
    public boolean test(Object obj) {
        return GetGroupAndMemberNode.h((GetGroupInfoHttpCall.GroupMemberResponse) obj);
    }

    private b() {
    }
}
