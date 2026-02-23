package com.xunmeng.pinduoduo.social.common.comment;

import org.json.JSONObject;

/* loaded from: classes5.dex */
public final /* synthetic */ class c implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f21788a = new c();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        Boolean valueOf;
        valueOf = Boolean.valueOf(((JSONObject) obj).optBoolean("executed"));
        return valueOf;
    }

    private c() {
    }
}
