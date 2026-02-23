package com.xunmeng.pinduoduo.timeline.new_moments.section;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final /* synthetic */ class i implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f24365a = new i();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String optString;
        optString = ((JSONObject) obj).optString("request_nano_time");
        return optString;
    }

    private i() {
    }
}
