package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;

/* loaded from: classes4.dex */
public final /* synthetic */ class g implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f13149a = new g();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        LstMessage.ConversationNotify conversationNotify;
        conversationNotify = ((LstMessage.MessageContext) obj).conv_notify;
        return conversationNotify;
    }

    private g() {
    }
}
