package com.xunmeng.pinduoduo.timeline.redenvelope.c;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final /* synthetic */ class c implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f24445a = new c();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String optString;
        optString = ((JSONObject) obj).optString("jump_promotion_url");
        return optString;
    }

    private c() {
    }
}
