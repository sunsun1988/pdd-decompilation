package com.xunmeng.pinduoduo.timeline.view.template;

import com.xunmeng.pinduoduo.social.common.entity.Moment;

/* loaded from: classes6.dex */
public final /* synthetic */ class f implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f25038a = new f();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return Long.valueOf(((Moment) obj).getTimestamp());
    }

    private f() {
    }
}
