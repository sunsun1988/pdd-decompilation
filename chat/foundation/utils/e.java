package com.xunmeng.pinduoduo.chat.foundation.utils;

import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;

/* loaded from: classes4.dex */
public final /* synthetic */ class e implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f11375a = new e();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        JsonObject context;
        context = ((LstMessage) obj).getContext();
        return context;
    }

    private e() {
    }
}
