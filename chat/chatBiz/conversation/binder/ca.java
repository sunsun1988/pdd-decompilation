package com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;

/* loaded from: classes3.dex */
public final /* synthetic */ class ca implements com.xunmeng.pinduoduo.arch.foundation.a.d {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.d f10203a = new ca();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
    public boolean test(Object obj) {
        return UnreadClearBinder.n((Conversation) obj);
    }

    private ca() {
    }
}
