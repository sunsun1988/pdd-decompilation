package com.xunmeng.pinduoduo.timeline.presenter;

import com.xunmeng.pinduoduo.timeline.entity.MomentsListResponse;

/* loaded from: classes6.dex */
public final /* synthetic */ class u implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f24431a = new u();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return Boolean.valueOf(((MomentsListResponse) obj).isRequestHot());
    }

    private u() {
    }
}
