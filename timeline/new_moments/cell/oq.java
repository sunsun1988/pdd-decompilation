package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final /* synthetic */ class oq implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f24206a = new oq();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String optString;
        optString = ((JSONObject) obj).optString("params");
        return optString;
    }

    private oq() {
    }
}
