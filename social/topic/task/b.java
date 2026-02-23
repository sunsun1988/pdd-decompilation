package com.xunmeng.pinduoduo.social.topic.task;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final /* synthetic */ class b implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f22683a = new b();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        Boolean valueOf;
        valueOf = Boolean.valueOf(((JSONObject) obj).optBoolean("executed"));
        return valueOf;
    }

    private b() {
    }
}
