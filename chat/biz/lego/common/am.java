package com.xunmeng.pinduoduo.chat.biz.lego.common;

import com.google.gson.JsonElement;

/* loaded from: classes3.dex */
public final /* synthetic */ class am implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f9270a = new am();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return Integer.valueOf(((JsonElement) obj).getAsInt());
    }

    private am() {
    }
}
