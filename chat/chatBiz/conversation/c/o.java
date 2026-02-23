package com.xunmeng.pinduoduo.chat.chatBiz.conversation.c;

import com.xunmeng.pinduoduo.chat.chatBiz.conversation.component.ConversationListComponent;

/* loaded from: classes3.dex */
public final /* synthetic */ class o implements com.xunmeng.pinduoduo.chat.api.foundation.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.chat.api.foundation.c f10255a = new o();

    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
    public void accept(Object obj) {
        ((ConversationListComponent) obj).stopRefresh();
    }

    private o() {
    }
}
