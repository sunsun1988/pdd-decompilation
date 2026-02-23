package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.bean.CheckClickActionResult;

/* loaded from: classes3.dex */
public final /* synthetic */ class t implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f9989a = new t();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        Boolean valueOf;
        valueOf = Boolean.valueOf(((CheckClickActionResult) obj).clickable);
        return valueOf;
    }

    private t() {
    }
}
