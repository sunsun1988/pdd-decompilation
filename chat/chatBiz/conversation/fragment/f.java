package com.xunmeng.pinduoduo.chat.chatBiz.conversation.fragment;

import com.xunmeng.pinduoduo.chat.chatBiz.conversation.component.ConversationListComponent;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.uiComponent.AbsUIComponent;

/* loaded from: classes3.dex */
public final /* synthetic */ class f implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f10354a = new f();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.a cellCount;
        cellCount = ((ConversationListComponent) ((AbsUIComponent) obj)).getCellCount();
        return cellCount;
    }

    private f() {
    }
}
