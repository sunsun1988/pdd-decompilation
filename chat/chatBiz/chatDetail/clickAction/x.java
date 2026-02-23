package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;

/* loaded from: classes3.dex */
public final /* synthetic */ class x implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f10016a = new x();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        JsonElement jsonElement;
        jsonElement = ((JsonObject) obj).get(PayChannel.IconContentVO.TYPE_TEXT);
        return jsonElement;
    }

    private x() {
    }
}
