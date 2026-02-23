package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.ConversationDeleteNode;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class r {
    private String d;
    private com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a.g e;
    private com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a.a f;
    private com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.a g;

    private String h(String str, String str2) {
        return "clean_up_conv_last_msg_" + str + "_" + str2;
    }

    public boolean a(String str) {
        Conversation l = com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.d).b().l(str);
        if (l == null) {
            return true;
        }
        if (!TextUtils.isEmpty(l.getLastMsgId())) {
            new ConversationDeleteNode(this.d).c(str, l.getLastMsgId(), true, 0, 3);
        }
        int g = this.e.g(str, TextUtils.equals(str, com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.d).f().getSelfUserId(this.d)));
        com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.d).c().a(str);
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.b("MessageCleanUpNode", "MessageCleanUpNode uid %s", str);
        new com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.j(this.d).a(l);
        b(this.d, str, l.getLastMsgId());
        if (g > 0) {
            return true;
        }
        return false;
    }

    public r(String str) {
        this.d = str;
        this.e = new com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a.g(str);
        this.f = new com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a.a(str);
        this.g = new com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.a(str);
    }

    public void b(String str, String str2, String str3) {
        com.xunmeng.pinduoduo.chat.sync.b.b.y().putString(h(str, str2), str3);
    }

    public String c(String str, String str2) {
        return com.xunmeng.pinduoduo.chat.sync.b.b.y().b(h(str, str2));
    }
}
