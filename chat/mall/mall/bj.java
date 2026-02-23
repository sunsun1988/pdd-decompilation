package com.xunmeng.pinduoduo.chat.mall.mall;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/* loaded from: classes4.dex */
public final /* synthetic */ class bj implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f11723a = new bj();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        JsonElement jsonElement;
        jsonElement = ((JsonObject) obj).get("jump_url");
        return jsonElement;
    }

    private bj() {
    }
}
