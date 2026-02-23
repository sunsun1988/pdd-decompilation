package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class FileMessage extends DefaultMessage {
    @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.DefaultMessage, com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message
    public void prepare(String str, com.xunmeng.pinduoduo.chat.api.foundation.g<Message> gVar) {
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.a aVar = new com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.a.a();
        aVar.d = str;
        if (aVar.c(this)) {
            gVar.a(this);
        } else {
            aVar.a(this, -1, gVar);
        }
    }
}
