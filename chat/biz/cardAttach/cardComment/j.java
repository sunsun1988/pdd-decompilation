package com.xunmeng.pinduoduo.chat.biz.cardAttach.cardComment;

import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;

/* loaded from: classes3.dex */
public final /* synthetic */ class j implements com.xunmeng.pinduoduo.chat.api.foundation.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.chat.api.foundation.c f9096a = new j();

    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
    public void accept(Object obj) {
        ((com.xunmeng.pinduoduo.chat.foundation.baseComponent.f) obj).dispatchSingleEvent(Event.obtain("msg_flow_sroll_to_bottom", null));
    }

    private j() {
    }
}
