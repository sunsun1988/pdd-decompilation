package com.xunmeng.pinduoduo.chat.biz.lego;

import com.google.gson.JsonElement;

/* loaded from: classes3.dex */
public final /* synthetic */ class h implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f9445a = new h();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return Boolean.valueOf(((JsonElement) obj).getAsBoolean());
    }

    private h() {
    }
}
