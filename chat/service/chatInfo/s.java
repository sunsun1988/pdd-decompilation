package com.xunmeng.pinduoduo.chat.service.chatInfo;

import com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.MallRecordInfo;

/* loaded from: classes4.dex */
public final /* synthetic */ class s implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f12815a = new s();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        return ChatInfo.fromMallRecord((MallRecordInfo) obj);
    }

    private s() {
    }
}
