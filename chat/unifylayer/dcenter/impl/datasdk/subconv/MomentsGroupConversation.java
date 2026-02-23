package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.subconv;

import com.xunmeng.pinduoduo.chat.unifylayer.config.b;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MomentsGroupConversation extends DefaultConversation {
    @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.subconv.DefaultConversation, com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation
    public String getIdentifier() {
        return b.a().h(6);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation
    public boolean showMention() {
        return true;
    }
}
