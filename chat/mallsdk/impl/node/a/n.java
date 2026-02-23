package com.xunmeng.pinduoduo.chat.mallsdk.impl.node.a;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class n {
    private String b;

    public void a(String str, String str2) {
        Message m;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072ZI\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        if (str == null || str2 == null || TextUtils.isEmpty(this.b) || (m = com.xunmeng.pinduoduo.chat.mallsdk.i.a(this.b).d().m(str, null)) == null) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(m.getExt(), "msg_add_bubble_content", str2);
        com.xunmeng.pinduoduo.chat.mallsdk.i.a(this.b).d().t(m);
        Message0 message0 = new Message0("msg_add_bubble_scroll_to_bottom");
        message0.put("message_id", str);
        MessageCenter.getInstance().send(message0);
    }

    public n(String str) {
        this.b = str;
    }
}
