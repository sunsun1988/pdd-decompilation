package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.legoBuiltIn.a;

import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.legoBuiltIn.LegoBuiltInM2TemplateEnum;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.legoBuiltIn.a.a;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class p extends a {
    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.legoBuiltIn.a.a
    public Boolean e() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.legoBuiltIn.a.a
    public Boolean g() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.legoBuiltIn.a.a
    public Boolean i() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.legoBuiltIn.a.a
    public Boolean j() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.legoBuiltIn.a.a
    public a.C0550a a(LstMessage lstMessage) {
        if (com.xunmeng.pinduoduo.chat.foundation.utils.z.k() && lstMessage.getType() == 0 && lstMessage.getSub_type() == 0) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) m.b.a(lstMessage).g(q.f12548a).g(r.f12549a).g(s.f12550a).c(0));
            if (b == 1) {
                return new a.C0550a(LegoBuiltInM2TemplateEnum.LegoBuiltInTemplate_card_goods_card_normal_pic);
            }
            if (b == 2) {
                return new a.C0550a(LegoBuiltInM2TemplateEnum.LegoBuiltInTemplate_card_goods_card_small_pic);
            }
        } else if (com.xunmeng.pinduoduo.chat.foundation.utils.z.l() && lstMessage.getType() == 0 && lstMessage.getSub_type() == 2 && com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) m.b.a(lstMessage).g(t.f12551a).g(u.f12552a).g(v.f12553a).c(0)) == 2) {
            return new a.C0550a(LegoBuiltInM2TemplateEnum.LegoBuiltInTemplate_card_goods_card_small_pic);
        }
        return new a.C0550a(LegoBuiltInM2TemplateEnum.LegoBuiltInTemplate_card_goods_card);
    }
}
