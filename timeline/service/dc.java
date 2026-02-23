package com.xunmeng.pinduoduo.timeline.service;

import com.xunmeng.pinduoduo.timeline.entity.MomentsListResponse;

/* loaded from: classes6.dex */
public final /* synthetic */ class dc implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f24829a = new dc();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return Integer.valueOf(((MomentsListResponse) obj).getTimelineType());
    }

    private dc() {
    }
}
