package com.xunmeng.pinduoduo.chat.foundation.legoFunction;

import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.model.MallChatViewModel;
import com.xunmeng.pinduoduo.chat.service.chatInfo.ChatInfo;

/* loaded from: classes4.dex */
public final /* synthetic */ class dw implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f11097a = new dw();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        ChatInfo value;
        value = ((MallChatViewModel) obj).g().getValue();
        return value;
    }

    private dw() {
    }
}
