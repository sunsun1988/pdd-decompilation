package com.xunmeng.pinduoduo.timeline.service;

import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final /* synthetic */ class cc implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f24807a = new cc();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        JSONObject optJSONObject;
        optJSONObject = ((JSONObject) obj).optJSONObject(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
        return optJSONObject;
    }

    private cc() {
    }
}
