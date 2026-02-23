package com.xunmeng.pinduoduo.chat.chatBiz.conversation.d;

import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.FoldingConversation;

/* loaded from: classes3.dex */
public final /* synthetic */ class h implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f10307a = new h();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return Integer.valueOf(((FoldingConversation) obj).getAllUnreadCount());
    }

    private h() {
    }
}
