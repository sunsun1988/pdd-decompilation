package com.xunmeng.pinduoduo.timeline.share;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final /* synthetic */ class j implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f24881a = new j();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        JSONObject optJSONObject;
        optJSONObject = ((JSONObject) obj).optJSONObject("red_envelope_info");
        return optJSONObject;
    }

    private j() {
    }
}
