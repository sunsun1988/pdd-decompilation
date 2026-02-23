package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent;

import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;

/* loaded from: classes4.dex */
public final /* synthetic */ class bm implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f12446a = new bm();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        Boolean valueOf;
        valueOf = Boolean.valueOf(((com.xunmeng.pinduoduo.chat.foundation.baseComponent.f) obj).dispatchSingleEvent(Event.obtain("msg_inputpanel_hide_panel", null)));
        return valueOf;
    }

    private bm() {
    }
}
