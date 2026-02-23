package com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin;

import com.google.gson.JsonElement;

/* loaded from: classes4.dex */
public final /* synthetic */ class n implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f12750a = new n();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return ((JsonElement) obj).getAsJsonObject();
    }

    private n() {
    }
}
