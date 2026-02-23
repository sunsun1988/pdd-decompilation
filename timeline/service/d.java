package com.xunmeng.pinduoduo.timeline.service;

import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;

/* loaded from: classes6.dex */
public final /* synthetic */ class d implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f24825a = new d();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return Integer.valueOf(((HttpError) obj).getError_code());
    }

    private d() {
    }
}
