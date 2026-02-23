package com.xunmeng.pinduoduo.chat.base.lego;

import com.google.gson.JsonElement;

/* loaded from: classes3.dex */
public final /* synthetic */ class bg implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f9018a = new bg();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return Integer.valueOf(((JsonElement) obj).getAsInt());
    }

    private bg() {
    }
}
