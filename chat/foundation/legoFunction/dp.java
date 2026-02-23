package com.xunmeng.pinduoduo.chat.foundation.legoFunction;

import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.model.DarenViewModel;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.model.bean.UpdateChatInfoResponse;

/* loaded from: classes4.dex */
public final /* synthetic */ class dp implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f11090a = new dp();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        UpdateChatInfoResponse value;
        value = ((DarenViewModel) obj).a().getValue();
        return value;
    }

    private dp() {
    }
}
