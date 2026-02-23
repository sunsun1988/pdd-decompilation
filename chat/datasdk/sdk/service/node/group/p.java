package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.group;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group.GetGroupInfoHttpCall;

/* loaded from: classes3.dex */
public final /* synthetic */ class p implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f10918a = new p();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        GetGroupInfoHttpCall.ExtraInfo extraInfo;
        extraInfo = ((GetGroupInfoHttpCall.GroupInfoResponse) obj).extraInfo;
        return extraInfo;
    }

    private p() {
    }
}
