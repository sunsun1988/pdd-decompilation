package com.xunmeng.pinduoduo.deprecated.chat.holder.message.a;

import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.goodsVideo.GoodsVideoCard;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i extends a {
    private final Map<String, Integer> e = new HashMap();

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.a
    public int b(Message message, com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.a.b bVar) {
        String str = com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.v2.a.c(message) + "_" + a(message) + "_" + message.getId();
        if (!this.e.containsKey(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.e, str, Integer.valueOf(bVar.a()));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(this.e, str));
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.a
    public Class<? extends com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.k> d(int i) {
        return GoodsVideoCard.class;
    }
}
