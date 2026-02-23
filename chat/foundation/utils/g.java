package com.xunmeng.pinduoduo.chat.foundation.utils;

import com.google.gson.JsonElement;

/* loaded from: classes4.dex */
public final /* synthetic */ class g implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f11377a = new g();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        Boolean valueOf;
        valueOf = Boolean.valueOf(((JsonElement) obj).getAsBoolean());
        return valueOf;
    }

    private g() {
    }
}
