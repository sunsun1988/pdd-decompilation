package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.multifloors;

import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.model.bean.UpdateChatInfoResponse;

/* loaded from: classes4.dex */
public final /* synthetic */ class d implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f12574a = new d();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        Boolean valueOf;
        valueOf = Boolean.valueOf(((UpdateChatInfoResponse.UserInfo.ExtraInfo) obj).live_replay_status);
        return valueOf;
    }

    private d() {
    }
}
