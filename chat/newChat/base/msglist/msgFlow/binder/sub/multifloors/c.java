package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.multifloors;

import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.model.bean.UpdateChatInfoResponse;

/* loaded from: classes4.dex */
public final /* synthetic */ class c implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f12573a = new c();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        UpdateChatInfoResponse.UserInfo.ExtraInfo extraInfo;
        extraInfo = ((UpdateChatInfoResponse.UserInfo) obj).extra_info;
        return extraInfo;
    }

    private c() {
    }
}
