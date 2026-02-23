package com.xunmeng.pinduoduo.social.topic.dialog;

import com.xunmeng.pinduoduo.social.common.entity.Comment;

/* loaded from: classes6.dex */
public final /* synthetic */ class k implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f22581a = new k();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return ((Comment) obj).getParentComment();
    }

    private k() {
    }
}
