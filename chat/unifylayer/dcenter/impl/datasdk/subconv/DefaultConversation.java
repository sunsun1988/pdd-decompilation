package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.subconv;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class DefaultConversation extends Conversation {
    public String getConversationTAG() {
        Object h = l.h(getExt(), "conversation_tag");
        if (h instanceof String) {
            return (String) h;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation
    public String getIdentifier() {
        return null;
    }
}
