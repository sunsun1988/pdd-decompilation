package com.xunmeng.pinduoduo.chat.datasdk.sdk.service;

import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.SyncMessageNode;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.aq;
import com.xunmeng.pinduoduo.chat.datasdk.sync.MsgSyncItem;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ab extends z {
    private String H;
    private com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a.g I;
    private SyncMessageNode J;
    private aq K;
    private com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.ad L;
    private com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.j M;
    private com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.r N;
    private com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.s O;
    private com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.t P;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String E(Long l) {
        return com.pushsdk.a.d + l;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.z
    public void A(List<MsgSyncItem> list) {
        this.M.d(m.b.i(this.L.c(this.J.a(list).normalMsgList)).o(ac.f10850a).k());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.base.b.c
    public String d() {
        return this.H + "_message_";
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public Message k(long j, String str) {
        return com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.i.c(this.H, this.I.h(j, str));
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public Message m(String str, String str2) {
        return com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.i.c(this.H, this.I.j(str, str2));
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public Message n(String str) {
        return com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.i.c(this.H, this.I.m(str));
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public List<Message> o(String str, Message message, int i) {
        return com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.i.f(this.H, this.I.n(str, com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.i.d(message), i));
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public List<Message> p(String str, String str2, String str3, int i) {
        return com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.i.f(this.H, this.I.o(str, str2, str3, i));
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public List<Message> r(String str, Message message, int i) {
        return com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.i.f(this.H, this.I.q(str, com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.i.d(message), i));
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public List<Message> s(String str, String str2) {
        return com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.i.f(this.H, this.I.r(str, str2));
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public void t(Message message) {
        if (message != null && message.getId() != null) {
            Message k = k(com.xunmeng.pinduoduo.aop_defensor.p.c(message.getId()), com.pushsdk.a.d);
            if ((k == null || !this.P.f(this.H, k.getMsgId()) || k.getType() == message.getType() || !com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_update_revoke_msg_5440", true)) && k != null) {
                this.L.a(message);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public boolean u(String str) {
        return this.N.a(str);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public void v(Message message, com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        this.O.a(message, gVar);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public void w(Message message, com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        this.P.a(message, gVar);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public void x(Message message) {
        this.K.a(message);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public void y(String str, final Message message) {
        Runnable runnable = new Runnable(this, message) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.ae

            /* renamed from: a  reason: collision with root package name */
            private final ab f10852a;
            private final Message b;

            @Override // java.lang.Runnable
            public void run() {
                this.f10852a.D(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10852a = this;
                this.b = message;
            }
        };
        if (com.xunmeng.pinduoduo.chat.sync.a.a.b().f12866a == Thread.currentThread().getId()) {
            runnable.run();
        } else {
            com.xunmeng.pinduoduo.chat.sync.a.a.b().c(runnable);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public void z(Message message) {
        this.K.b(message);
    }

    public ab(String str) {
        this.H = str;
        this.I = new com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a.g(str);
        this.J = new SyncMessageNode(str);
        this.K = new aq(str);
        this.L = new com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.ad(str);
        this.M = new com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.j(str);
        this.N = new com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.r(str);
        this.O = new com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.s(str);
        this.P = new com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.t(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean F(Message message) {
        Boolean bool = (Boolean) m.b.a(message).g(af.f10853a).g(ag.f10854a).g(ah.f10855a).g(ai.f10856a).b();
        if (bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D(Message message) {
        if (m(message.getMsgId(), com.pushsdk.a.d) != null) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.b("MessageServiceImpl", "insertMessage updateMessage, msgId: %s", message.getMsgId());
            if (!com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_not_update_when_insert_5800", true)) {
                this.L.a(message);
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.b("MessageServiceImpl", "insertMessage, msgId: %s", message.getMsgId());
        this.L.b(message);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public List<Message> l(List<Long> list) {
        return com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.i.f(this.H, this.I.i(m.b.i(list).n(ad.f10851a).k()));
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.z
    public void B() {
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.z
    public void C() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.base.b.c
    public String c() {
        return "MsgSDK";
    }
}
