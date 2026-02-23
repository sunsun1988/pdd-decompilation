package com.xunmeng.pinduoduo.chat.mallsdk.impl.node.a;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;

/* loaded from: classes4.dex */
public final /* synthetic */ class i implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f11892a = new i();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String clientMsgId;
        clientMsgId = ((Message) obj).getLstMessage().getClientMsgId();
        return clientMsgId;
    }

    private i() {
    }
}
