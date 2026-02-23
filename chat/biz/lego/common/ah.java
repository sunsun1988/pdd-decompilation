package com.xunmeng.pinduoduo.chat.biz.lego.common;

import com.google.gson.JsonElement;

/* loaded from: classes3.dex */
public final /* synthetic */ class ah implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f9266a = new ah();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return Boolean.valueOf(((JsonElement) obj).getAsBoolean());
    }

    private ah() {
    }
}
