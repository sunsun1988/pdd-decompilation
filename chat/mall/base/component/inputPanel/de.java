package com.xunmeng.pinduoduo.chat.mall.base.component.inputPanel;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/* loaded from: classes4.dex */
public final /* synthetic */ class de implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f11635a = new de();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        JsonElement jsonElement;
        jsonElement = ((JsonObject) obj).get("template");
        return jsonElement;
    }

    private de() {
    }
}
