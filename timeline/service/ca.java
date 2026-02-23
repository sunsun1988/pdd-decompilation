package com.xunmeng.pinduoduo.timeline.service;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final /* synthetic */ class ca implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f24805a = new ca();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        Integer valueOf;
        valueOf = Integer.valueOf(((JSONObject) obj).optInt("type"));
        return valueOf;
    }

    private ca() {
    }
}
