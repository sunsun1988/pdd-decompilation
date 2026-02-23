package com.xunmeng.pinduoduo.timeline.share;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final /* synthetic */ class k implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f24882a = new k();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        Boolean valueOf;
        valueOf = Boolean.valueOf(((JSONObject) obj).optBoolean("availability"));
        return valueOf;
    }

    private k() {
    }
}
