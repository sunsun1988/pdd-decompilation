package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class bt {
    private Map<Long, Boolean> b = new HashMap();

    public boolean a(Message message, int i, List<Message> list) {
        long c = com.xunmeng.pinduoduo.aop_defensor.p.c(message.getId());
        boolean z = false;
        if (this.b.containsKey(Long.valueOf(c))) {
            Boolean bool = (Boolean) com.xunmeng.pinduoduo.aop_defensor.l.h(this.b, Long.valueOf(c));
            if (bool == null || !com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
                return false;
            }
            return true;
        } else if (i == 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, Long.valueOf(c), true);
            return true;
        } else {
            if (message.getTime() - ((Message) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i - 1)).getTime() > 180) {
                z = true;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, Long.valueOf(c), Boolean.valueOf(z));
            return z;
        }
    }
}
