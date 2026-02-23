package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final /* synthetic */ class os implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f24208a = new os();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String optString;
        optString = ((JSONObject) obj).optString("request_nano_time");
        return optString;
    }

    private os() {
    }
}
