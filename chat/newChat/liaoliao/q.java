package com.xunmeng.pinduoduo.chat.newChat.liaoliao;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.MConversation;

/* loaded from: classes4.dex */
public final /* synthetic */ class q implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f12771a = new q();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String mallId;
        mallId = ((MConversation) ((Conversation) obj)).getMallId(com.aimi.android.common.auth.b.g());
        return mallId;
    }

    private q() {
    }
}
