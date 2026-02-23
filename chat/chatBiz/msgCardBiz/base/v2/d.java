package com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.v2;

import com.google.gson.JsonElement;

/* loaded from: classes3.dex */
public final /* synthetic */ class d implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f10413a = new d();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return Integer.valueOf(((JsonElement) obj).getAsInt());
    }

    private d() {
    }
}
