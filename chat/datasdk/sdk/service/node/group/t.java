package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.group;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group.GetGroupInfoHttpCall;
import java.util.List;

/* loaded from: classes3.dex */
public final /* synthetic */ class t implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f10935a = new t();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        List list;
        list = ((GetGroupInfoHttpCall.GroupInfoResponse) obj).permissions;
        return list;
    }

    private t() {
    }
}
