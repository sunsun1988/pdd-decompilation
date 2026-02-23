package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class dz extends e {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    public boolean a(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b bVar, Message message) {
        if (message == null) {
            message = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2).i()).m((String) m.a.a(getParams()).g(ea.f9969a).g(eb.f9970a).c(com.pushsdk.a.d), null);
        }
        com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.c.c(getValue("mall_id"), message, getIntValue("status"), null);
        return true;
    }
}
