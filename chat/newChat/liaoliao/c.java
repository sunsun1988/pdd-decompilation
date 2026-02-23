package com.xunmeng.pinduoduo.chat.newChat.liaoliao;

import com.xunmeng.pinduoduo.chat.api.service.message.ConversationEntity;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;

/* loaded from: classes4.dex */
public final /* synthetic */ class c implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f12757a = new c();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        ConversationEntity convEntity;
        convEntity = MessageExternalServiceImpl.toConvEntity((Conversation) obj);
        return convEntity;
    }

    private c() {
    }
}
