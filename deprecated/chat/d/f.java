package com.xunmeng.pinduoduo.deprecated.chat.d;

import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;

/* loaded from: classes4.dex */
public final /* synthetic */ class f implements com.xunmeng.pinduoduo.chat.api.foundation.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.chat.api.foundation.c f13951a = new f();

    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
    public void accept(Object obj) {
        ((com.xunmeng.pinduoduo.chat.api.foundation.c) obj).accept(Event.obtain("msg_update_message_item", null));
    }

    private f() {
    }
}
