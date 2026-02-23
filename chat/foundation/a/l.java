package com.xunmeng.pinduoduo.chat.foundation.a;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;

/* loaded from: classes4.dex */
public final /* synthetic */ class l implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f11030a = new l();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String h;
        h = com.xunmeng.pinduoduo.aop_defensor.h.h("%s: %b,%b,%d,%s", r1.getUid(), Boolean.valueOf(r1.isPin()), Boolean.valueOf(r1.isTop()), Long.valueOf(r1.getUpdateTime()), ((Conversation) obj).getUid());
        return h;
    }

    private l() {
    }
}
