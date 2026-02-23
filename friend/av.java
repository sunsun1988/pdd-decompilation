package com.xunmeng.pinduoduo.friend;

import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;

/* loaded from: classes4.dex */
public final /* synthetic */ class av implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f15387a = new av();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return Integer.valueOf(((HttpError) obj).getError_code());
    }

    private av() {
    }
}
