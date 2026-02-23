package com.xunmeng.pinduoduo.timeline.b;

import com.xunmeng.pinduoduo.timeline.entity.MomentModuleData;

/* loaded from: classes6.dex */
public final /* synthetic */ class bi implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f22971a = new bi();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return Boolean.valueOf(((MomentModuleData) obj).isPreLoadCellInserted());
    }

    private bi() {
    }
}
