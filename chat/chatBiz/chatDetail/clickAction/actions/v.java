package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import com.xunmeng.pinduoduo.chat.api.entity.chat.ClickAction;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.bean.CheckClickActionResult;

/* loaded from: classes3.dex */
public final /* synthetic */ class v implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f9991a = new v();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        ClickAction clickAction;
        clickAction = ((CheckClickActionResult) obj).next_click_action;
        return clickAction;
    }

    private v() {
    }
}
