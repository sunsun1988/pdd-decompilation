package com.xunmeng.pinduoduo.timeline.service;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final /* synthetic */ class y implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f24859a = new y();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String optString;
        optString = ((JSONObject) obj).optString("sync_id");
        return optString;
    }

    private y() {
    }
}
