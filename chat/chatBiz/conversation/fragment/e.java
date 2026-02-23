package com.xunmeng.pinduoduo.chat.chatBiz.conversation.fragment;

import com.xunmeng.pinduoduo.chat.chatBiz.conversation.component.ConversationPageComponent;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;

/* loaded from: classes3.dex */
public final /* synthetic */ class e implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f10353a = new e();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        AbsUIComponent findComponent;
        findComponent = ((ConversationPageComponent) obj).findComponent("ConversationListComponent");
        return findComponent;
    }

    private e() {
    }
}
