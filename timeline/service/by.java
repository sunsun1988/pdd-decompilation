package com.xunmeng.pinduoduo.timeline.service;

import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final /* synthetic */ class by implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f24803a = new by();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        JSONArray optJSONArray;
        optJSONArray = ((JSONObject) obj).optJSONArray("emojis");
        return optJSONArray;
    }

    private by() {
    }
}
