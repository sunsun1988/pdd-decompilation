package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import com.google.gson.JsonElement;

/* loaded from: classes3.dex */
public final /* synthetic */ class s implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f9988a = new s();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return Boolean.valueOf(((JsonElement) obj).getAsBoolean());
    }

    private s() {
    }
}
