package com.xunmeng.pinduoduo.chat.biz.lego.messageBoxAlert;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;

/* loaded from: classes3.dex */
public final /* synthetic */ class al implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f9464a = new al();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        JsonElement jsonElement;
        jsonElement = ((JsonObject) obj).get(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
        return jsonElement;
    }

    private al() {
    }
}
