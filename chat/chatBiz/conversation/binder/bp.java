package com.xunmeng.pinduoduo.chat.chatBiz.conversation.binder;

import com.google.gson.JsonElement;

/* loaded from: classes3.dex */
public final /* synthetic */ class bp implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f10193a = new bp();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return ((JsonElement) obj).getAsString();
    }

    private bp() {
    }
}
