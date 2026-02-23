package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import com.google.gson.JsonObject;

/* loaded from: classes3.dex */
public final /* synthetic */ class cy implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f9949a = new cy();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String j;
        j = com.xunmeng.pinduoduo.basekit.util.l.j((JsonObject) obj, "red_envelope_sn");
        return j;
    }

    private cy() {
    }
}
