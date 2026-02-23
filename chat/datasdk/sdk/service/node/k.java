package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;

/* loaded from: classes3.dex */
public final /* synthetic */ class k implements com.xunmeng.pinduoduo.arch.foundation.a.d {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.d f10944a = new k();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
    public boolean test(Object obj) {
        boolean z;
        z = ((LstMessage.MentionUser) obj).is_me;
        return z;
    }

    private k() {
    }
}
