package com.xunmeng.pinduoduo.chat.mall.base;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;

/* loaded from: classes4.dex */
public final /* synthetic */ class ah implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f11478a = new ah();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String msg_id;
        msg_id = ((Message) obj).getLstMessage().getMsg_id();
        return msg_id;
    }

    private ah() {
    }
}
