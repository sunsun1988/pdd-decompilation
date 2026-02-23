package com.xunmeng.pinduoduo.timeline.service;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final /* synthetic */ class dr implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f24839a = new dr();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String optString;
        optString = ((JSONObject) obj).optString("scid");
        return optString;
    }

    private dr() {
    }
}
