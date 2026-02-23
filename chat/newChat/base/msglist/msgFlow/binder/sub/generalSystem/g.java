package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.generalSystem;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/* loaded from: classes4.dex */
public final /* synthetic */ class g implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f12514a = new g();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        JsonElement jsonElement;
        jsonElement = ((JsonObject) obj).get("to_hide");
        return jsonElement;
    }

    private g() {
    }
}
