package com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base;

import com.xunmeng.pinduoduo.deprecated.chat.entity.ChatEntity;

/* loaded from: classes3.dex */
public final /* synthetic */ class at implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f10384a = new at();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return Boolean.valueOf(((ChatEntity) obj).isForward());
    }

    private at() {
    }
}
