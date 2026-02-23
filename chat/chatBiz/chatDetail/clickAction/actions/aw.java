package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class aw extends e {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    public boolean g(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.d dVar, Message message) {
        new com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.b.a().a(dVar.n, com.xunmeng.pinduoduo.basekit.util.l.q(getParams(), "rtc_chat_type"));
        return true;
    }
}
