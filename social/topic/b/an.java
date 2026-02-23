package com.xunmeng.pinduoduo.social.topic.b;

import com.xunmeng.pinduoduo.social.common.entity.User;

/* loaded from: classes6.dex */
public final /* synthetic */ class an implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f22372a = new an();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return Boolean.valueOf(((User) obj).isFriend());
    }

    private an() {
    }
}
