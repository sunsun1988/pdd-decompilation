package com.xunmeng.pinduoduo.chat.biz.cardAttach.cardComment;

import com.google.gson.JsonObject;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.basekit.util.l;

/* loaded from: classes3.dex */
public final /* synthetic */ class c implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f9089a = new c();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        JsonObject g;
        g = l.g((JsonObject) obj, EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
        return g;
    }

    private c() {
    }
}
