package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder;

import com.google.gson.JsonElement;

/* loaded from: classes4.dex */
public final /* synthetic */ class k implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f12402a = new k();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return Integer.valueOf(((JsonElement) obj).getAsInt());
    }

    private k() {
    }
}
