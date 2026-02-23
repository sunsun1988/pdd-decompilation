package com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel;

import com.xunmeng.pinduoduo.chat.biz.userSize.ChatMallSuggestionResponse;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ChatSuggestionResponse;

/* loaded from: classes4.dex */
public final /* synthetic */ class br implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f11595a = new br();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        ChatSuggestionResponse chatSuggestionResponse;
        chatSuggestionResponse = ((ChatMallSuggestionResponse) obj).result;
        return chatSuggestionResponse;
    }

    private br() {
    }
}
