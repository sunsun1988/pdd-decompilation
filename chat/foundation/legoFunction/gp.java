package com.xunmeng.pinduoduo.chat.foundation.legoFunction;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Group;

/* loaded from: classes4.dex */
public final /* synthetic */ class gp implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f11168a = new gp();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        Integer valueOf;
        valueOf = Integer.valueOf(((Group.GroupExt) obj).sizeLimit);
        return valueOf;
    }

    private gp() {
    }
}
