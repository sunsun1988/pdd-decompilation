package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;

/* loaded from: classes4.dex */
public final /* synthetic */ class ad implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f12410a = new ad();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return ((LstMessage) obj).getTraceId();
    }

    private ad() {
    }
}
