package com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;

/* loaded from: classes3.dex */
public final /* synthetic */ class cb implements com.xunmeng.pinduoduo.arch.foundation.a.d {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.d f10204a = new cb();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
    public boolean test(Object obj) {
        return UnreadClearBinder.m((Conversation) obj);
    }

    private cb() {
    }
}
