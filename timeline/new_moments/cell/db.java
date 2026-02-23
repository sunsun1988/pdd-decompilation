package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import com.xunmeng.pinduoduo.social.common.entity.Moment;

/* loaded from: classes6.dex */
public final /* synthetic */ class db implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f23959a = new db();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return Integer.valueOf(((Moment.ExtraInfo) obj).getModuleType());
    }

    private db() {
    }
}
