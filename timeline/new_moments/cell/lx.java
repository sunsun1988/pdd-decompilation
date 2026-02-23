package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import com.xunmeng.pinduoduo.social.common.entity.Moment;

/* loaded from: classes6.dex */
public final /* synthetic */ class lx implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f24150a = new lx();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return Long.valueOf(((Moment) obj).getTimestamp());
    }

    private lx() {
    }
}
