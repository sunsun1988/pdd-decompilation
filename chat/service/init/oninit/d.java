package com.xunmeng.pinduoduo.chat.service.init.oninit;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.chat.base.b.c;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MMessage;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    private static volatile c.a<Message> e;

    public static boolean c(List<Message> list) {
        if (list == null || com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 0) {
            return false;
        }
        LstMessage lstMessage = ((Message) com.xunmeng.pinduoduo.aop_defensor.l.y(list, com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1)).getLstMessage();
        if (lstMessage == null || lstMessage.getType() == 51 || lstMessage.getType() == 31 || !com.xunmeng.pinduoduo.chat.foundation.utils.d.s(lstMessage) || TextUtils.equals(lstMessage.getFrom().getUid(), com.aimi.android.common.auth.b.g())) {
            return true;
        }
        com.xunmeng.pinduoduo.chat.service.a.a.a(lstMessage);
        return false;
    }

    public static synchronized void a() {
        synchronized (d.class) {
            b();
        }
    }

    public static synchronized void b() {
        synchronized (d.class) {
            if (e != null) {
                return;
            }
            e = new c.a<Message>() { // from class: com.xunmeng.pinduoduo.chat.service.init.oninit.d.1
                @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
                public void onAdd(List<Message> list) {
                    if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0 && ((MMessage) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).getMessageExt().type == 1) {
                        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                        while (V.hasNext()) {
                            d.d(((Message) V.next()).getLstMessage());
                        }
                        d.c(list);
                    }
                }

                @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
                public void onChange(List<Message> list) {
                    com.xunmeng.pinduoduo.chat.base.b.d.c(this, list);
                }

                @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
                public void onDelete(List<Message> list) {
                    com.xunmeng.pinduoduo.chat.base.b.d.b(this, list);
                }
            };
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2).i()).h(e);
        }
    }

    public static void d(LstMessage lstMessage) {
        Message0 message0 = new Message0();
        message0.name = BotMessageConstants.RECEIVE_ONE_MALL_PUSH;
        message0.put("message", lstMessage);
        message0.put("mall_id", lstMessage.getMallId());
        MessageCenter.getInstance().send(message0);
    }
}
