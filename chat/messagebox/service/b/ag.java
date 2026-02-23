package com.xunmeng.pinduoduo.chat.messagebox.service.b;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.messagebox.service.model.MsgboxMessage;
import java.util.Collections;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ag {
    private String b;
    private af c;

    public void a(MsgboxMessage msgboxMessage, com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        if (msgboxMessage != null && !TextUtils.isEmpty(msgboxMessage.getNotificationId())) {
            if (com.xunmeng.pinduoduo.chat.messagebox.service.a.b().h(msgboxMessage.getNotificationId()) > 0) {
                this.c.b(msgboxMessage);
                if (gVar != null) {
                    gVar.a(true);
                }
                com.xunmeng.pinduoduo.chat.messagebox.service.g.a(this.b).b().f(Collections.singletonList(msgboxMessage));
            } else if (gVar != null) {
                gVar.b("delete fail", null);
            }
        } else if (gVar != null) {
            gVar.b("message is empty", null);
        }
    }

    public ag(String str) {
        this.b = str;
        this.c = new af(str);
    }
}
