package com.xunmeng.pinduoduo.chat.biz.lego;

import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.chat.biz.lego.LegoRequestResponseV2;

/* loaded from: classes3.dex */
public final /* synthetic */ class ad implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f9248a = new ad();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        JsonObject jsonObject;
        jsonObject = ((LegoRequestResponseV2.RequestResult) obj).data;
        return jsonObject;
    }

    private ad() {
    }
}
