package com.xunmeng.pinduoduo.chat.newChat.liaoliao;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.GroupMemberServiceImpl;

/* loaded from: classes4.dex */
public final /* synthetic */ class i implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f12763a = new i();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String uid;
        uid = ((GroupMemberServiceImpl.SearchResult) obj).conversation.getUid();
        return uid;
    }

    private i() {
    }
}
