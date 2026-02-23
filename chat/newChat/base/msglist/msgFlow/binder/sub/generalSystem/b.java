package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.generalSystem;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;

/* loaded from: classes4.dex */
public final /* synthetic */ class b implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f12509a = new b();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return Boolean.valueOf(((LstMessage) obj).isFrom_me());
    }

    private b() {
    }
}
