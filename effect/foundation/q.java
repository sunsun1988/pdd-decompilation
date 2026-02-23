package com.xunmeng.pinduoduo.effect.foundation;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.effect_core_api.foundation.c;

/* loaded from: classes4.dex */
public final /* synthetic */ class q implements c.a {
    static final c.a b = new q();

    @Override // com.xunmeng.effect_core_api.foundation.c.a
    public Object a(Object[] objArr) {
        Object event;
        event = ITracker.event();
        return event;
    }

    private q() {
    }
}
