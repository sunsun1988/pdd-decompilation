package com.xunmeng.pinduoduo.timeline.media_browser;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final /* synthetic */ class n implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f23618a = new n();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String optString;
        optString = ((JSONObject) obj).optString("request_nano_time");
        return optString;
    }

    private n() {
    }
}
