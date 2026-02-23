package com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base;

import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.lego.LegoBuiltInCard;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.lego.LegoBuiltInCenterCard;
import com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.lego.bean.PriceDropsRemindInfo;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e extends com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.a {
    private final Map<String, Integer> e = new HashMap();
    private final Map<Integer, Integer> f = new HashMap();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.a
    public int c(int i) {
        if (this.f.containsKey(Integer.valueOf(i))) {
            return com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(this.f, Integer.valueOf(i)));
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.a
    public int a(Message message) {
        com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.legoBuiltIn.a.a a2 = com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.legoBuiltIn.b.a(com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.v2.a.c(message));
        if (a2 != null && a2.b()) {
            return 2;
        }
        return super.a(message);
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.a
    public int b(Message message, com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.a.b bVar) {
        String str;
        int c = com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base.v2.a.c(message);
        String str2 = c + "_" + a(message) + "_" + message.getLstMessage().getTemplateName();
        if (c == 17) {
            PriceDropsRemindInfo priceDropsRemindInfo = (PriceDropsRemindInfo) message.getInfo(PriceDropsRemindInfo.class);
            StringBuilder sb = new StringBuilder();
            sb.append(str2);
            if (priceDropsRemindInfo != null) {
                str = "_" + priceDropsRemindInfo.style_id;
            } else {
                str = com.pushsdk.a.d;
            }
            sb.append(str);
            str2 = sb.toString();
        }
        if (!this.e.containsKey(str2)) {
            int a2 = bVar.a();
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.e, str2, Integer.valueOf(a2));
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.f, Integer.valueOf(a2), Integer.valueOf(a(message)));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(this.e, str2));
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.message.a.a
    public Class<? extends k> d(int i) {
        if (c(i) == 2) {
            return LegoBuiltInCenterCard.class;
        }
        return LegoBuiltInCard.class;
    }
}
