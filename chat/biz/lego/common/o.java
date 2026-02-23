package com.xunmeng.pinduoduo.chat.biz.lego.common;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/* loaded from: classes3.dex */
public final /* synthetic */ class o implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f9300a = new o();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        JsonElement jsonElement;
        jsonElement = ((JsonObject) obj).get("name");
        return jsonElement;
    }

    private o() {
    }
}
