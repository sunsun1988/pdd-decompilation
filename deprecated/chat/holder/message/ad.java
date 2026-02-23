package com.xunmeng.pinduoduo.deprecated.chat.holder.message;

import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;

/* loaded from: classes4.dex */
public final /* synthetic */ class ad implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f13993a = new ad();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return Integer.valueOf(((ClickAction) obj).getActionId());
    }

    private ad() {
    }
}
