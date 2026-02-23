package com.xunmeng.pinduoduo.notificationbox.widget;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;

/* loaded from: classes5.dex */
public final /* synthetic */ class h implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f18577a = new h();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        JsonElement jsonElement;
        jsonElement = ((JsonObject) obj).get(PayChannel.IconContentVO.TYPE_ICON);
        return jsonElement;
    }

    private h() {
    }
}
