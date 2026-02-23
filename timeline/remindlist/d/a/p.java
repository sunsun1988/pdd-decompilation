package com.xunmeng.pinduoduo.timeline.remindlist.d.a;

import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;

/* loaded from: classes6.dex */
public final /* synthetic */ class p implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f24623a = new p();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return Integer.valueOf(((HttpError) obj).getError_code());
    }

    private p() {
    }
}
