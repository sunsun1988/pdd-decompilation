package com.xunmeng.pinduoduo.chat.messagebox.service;

import com.xunmeng.pinduoduo.chat.base.b.c;
import com.xunmeng.pinduoduo.chat.messagebox.service.b.af;
import com.xunmeng.pinduoduo.chat.messagebox.service.b.ag;
import com.xunmeng.pinduoduo.chat.messagebox.service.b.ah;
import com.xunmeng.pinduoduo.chat.messagebox.service.b.ai;
import com.xunmeng.pinduoduo.chat.messagebox.service.model.MsgboxMessage;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f extends com.xunmeng.pinduoduo.chat.messagebox.service.a.b {
    private String q;
    private List<c.a> r = new CopyOnWriteArrayList();
    private af s;
    private ag t;
    private ai u;
    private ah v;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.base.b.c
    public String d() {
        return this.q + "_msg_box_conversation_";
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.a.b
    public void k(MsgboxMessage msgboxMessage) {
        this.u.a(msgboxMessage);
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.a.b
    public void l(MsgboxMessage msgboxMessage) {
        this.u.b(msgboxMessage);
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.a.b
    public void n(MsgboxMessage msgboxMessage, com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        this.t.a(msgboxMessage, gVar);
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.a.b
    public void o(String str) {
        this.v.a(str);
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.a.b
    public void p(String str) {
        this.v.b(str);
    }

    public f(String str) {
        this.q = str;
        this.s = new af(str);
        this.t = new ag(str);
        this.u = new ai(str);
        this.v = new ah(str);
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.a.b
    public MsgboxMessage a(String str) {
        return a.b().d(str);
    }

    @Override // com.xunmeng.pinduoduo.chat.messagebox.service.a.b
    public boolean m(String str) {
        if (a.b().i(this.q, str) != 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.base.b.c
    public String c() {
        return "PushMsgSDKConstant";
    }
}
