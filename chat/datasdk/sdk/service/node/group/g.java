package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.group;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group.GetGroupInfoHttpCall;

/* loaded from: classes3.dex */
public final /* synthetic */ class g implements com.xunmeng.pinduoduo.arch.foundation.a.d {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.d f10909a = new g();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
    public boolean test(Object obj) {
        boolean R;
        GetGroupInfoHttpCall.GroupMemberResponse groupMemberResponse = (GetGroupInfoHttpCall.GroupMemberResponse) obj;
        R = com.xunmeng.pinduoduo.aop_defensor.l.R("1", com.pushsdk.a.d + groupMemberResponse.roleType);
        return R;
    }

    private g() {
    }
}
