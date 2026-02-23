package com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class a {
    public abstract int b(Message message, d dVar);

    public abstract Class<? extends k> c();

    /* JADX INFO: Access modifiers changed from: protected */
    public int a(Message message) {
        if (com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.e(message.getLstMessage())) {
            return 0;
        }
        return 1;
    }
}
