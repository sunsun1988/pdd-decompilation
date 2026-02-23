package com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;

/* loaded from: classes3.dex */
public final /* synthetic */ class bz implements com.xunmeng.pinduoduo.arch.foundation.a.d {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.d f10202a = new bz();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
    public boolean test(Object obj) {
        return UnreadClearBinder.o((Conversation) obj);
    }

    private bz() {
    }
}
