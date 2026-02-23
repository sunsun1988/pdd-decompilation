package com.xunmeng.pinduoduo.social.topic.task;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public final /* synthetic */ class a implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f22682a = new a();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String optString;
        optString = ((JSONObject) obj).optString("params");
        return optString;
    }

    private a() {
    }
}
