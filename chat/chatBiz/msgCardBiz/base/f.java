package com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base;

import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.lego.LegoCard;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f extends a {
    private Map<String, Integer> f = new HashMap();

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.a
    public int b(Message message, d dVar) {
        String str = com.pushsdk.a.d + message.getType() + "_" + a(message) + "_" + message.getLstMessage().getTemplateName() + "_" + ((String) m.b.a(message).g(g.f10395a).g(h.f10396a).g(i.f10397a).g(j.f10398a).c("0"));
        if (!this.f.containsKey(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.f, str, Integer.valueOf(dVar.b()));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(this.f, str));
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.a
    public Class<? extends k> c() {
        return LegoCard.class;
    }
}
