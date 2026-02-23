package com.xunmeng.pinduoduo.timeline.new_moments.section;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final /* synthetic */ class h implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f24364a = new h();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        Long valueOf;
        valueOf = Long.valueOf(((JSONObject) obj).optLong("timestamp"));
        return valueOf;
    }

    private h() {
    }
}
