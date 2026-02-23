package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.b;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;

/* loaded from: classes4.dex */
public final /* synthetic */ class bn implements com.xunmeng.pinduoduo.arch.foundation.a.d {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.d f12346a = new bn();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
    public boolean test(Object obj) {
        boolean showUnread;
        showUnread = ((Message) obj).showUnread();
        return showUnread;
    }

    private bn() {
    }
}
