package com.xunmeng.pinduoduo.global_notification.holder;

import com.google.gson.JsonElement;

/* loaded from: classes4.dex */
public final /* synthetic */ class e implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f15608a = new e();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String asString;
        asString = ((JsonElement) obj).getAsString();
        return asString;
    }

    private e() {
    }
}
