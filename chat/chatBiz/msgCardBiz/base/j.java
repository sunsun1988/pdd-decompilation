package com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base;

import com.google.gson.JsonObject;

/* loaded from: classes3.dex */
public final /* synthetic */ class j implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f10398a = new j();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String j;
        j = com.xunmeng.pinduoduo.basekit.util.l.j((JsonObject) obj, "hash");
        return j;
    }

    private j() {
    }
}
