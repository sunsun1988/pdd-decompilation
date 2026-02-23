package com.xunmeng.pinduoduo.notificationbox.c;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;

/* loaded from: classes5.dex */
public final /* synthetic */ class ab implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f18399a = new ab();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        JsonElement jsonElement;
        jsonElement = ((JsonObject) obj).get(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
        return jsonElement;
    }

    private ab() {
    }
}
