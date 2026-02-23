package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction;

import com.google.gson.JsonObject;

/* loaded from: classes3.dex */
public final /* synthetic */ class z implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f10018a = new z();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        com.google.gson.l asJsonPrimitive;
        asJsonPrimitive = ((JsonObject) obj).getAsJsonPrimitive("check_result");
        return asJsonPrimitive;
    }

    private z() {
    }
}
