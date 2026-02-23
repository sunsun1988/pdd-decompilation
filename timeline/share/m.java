package com.xunmeng.pinduoduo.timeline.share;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final /* synthetic */ class m implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f24883a = new m();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        Integer valueOf;
        valueOf = Integer.valueOf(((JSONObject) obj).optInt("type"));
        return valueOf;
    }

    private m() {
    }
}
