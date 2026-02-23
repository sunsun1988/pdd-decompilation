package com.xunmeng.pinduoduo.chat.chatBiz.conversation.component;

import com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.ConvPageProps;
import java.util.Collection;

/* loaded from: classes3.dex */
public final /* synthetic */ class p implements com.xunmeng.pinduoduo.chat.api.foundation.b {
    static final com.xunmeng.pinduoduo.chat.api.foundation.b b = new p();

    @Override // com.xunmeng.pinduoduo.chat.api.foundation.b
    public Collection a(Object obj) {
        return ((ConvPageProps) obj).getLogicComponents();
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public /* synthetic */ Object apply(Object obj) {
        return a(obj);
    }

    private p() {
    }
}
