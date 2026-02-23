package com.xunmeng.pinduoduo.chat.foundation.legoFunction;

import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;

/* loaded from: classes4.dex */
public final /* synthetic */ class fm implements com.xunmeng.pinduoduo.chat.api.foundation.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.chat.api.foundation.c f11139a = new fm();

    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
    public void accept(Object obj) {
        ((com.xunmeng.pinduoduo.chat.foundation.baseComponent.e) obj).handleEvent(Event.obtain("refresh_header_banner", null));
    }

    private fm() {
    }
}
