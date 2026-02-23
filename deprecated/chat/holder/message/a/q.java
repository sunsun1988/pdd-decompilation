package com.xunmeng.pinduoduo.deprecated.chat.holder.message.a;

import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.deprecated.chat.holder.message.ar;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class q extends a {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.a
    public int a(Message message) {
        if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) m.b.a(message).g(r.f13986a).g(s.f13987a).g(t.f13988a).g(u.f13989a).c(0)) != 1) {
            return 0;
        }
        return 2;
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.a
    public Class<? extends com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.k> d(int i) {
        int c = c(i);
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_enable_middle_faq_rich_text_6540", true) && c == 2) {
            return com.xunmeng.pinduoduo.deprecated.chat.holder.message.o.class;
        }
        return ar.class;
    }
}
