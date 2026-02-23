package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.b.a;
import com.xunmeng.pinduoduo.chat.base.b.c;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t;
import com.xunmeng.pinduoduo.chat.messagebox.service.g;
import com.xunmeng.pinduoduo.chat.messagebox.service.model.MsgboxConversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.model.PushConversation;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends t {
    private String A;
    private String B = com.aimi.android.common.auth.b.g();
    private c.a<MsgboxConversation> C = new a.InterfaceC0513a<MsgboxConversation>() { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.a.1
        @Override // com.xunmeng.pinduoduo.chat.base.b.a.InterfaceC0513a
        public void a(int i) {
            a.this.a(i);
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onAdd(List<MsgboxConversation> list) {
            a.this.e(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.model.a.d(list));
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onChange(List<MsgboxConversation> list) {
            a.this.g(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.model.a.d(list));
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onDelete(List<MsgboxConversation> list) {
            a.this.f(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.model.a.d(list));
        }
    };

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.base.b.c
    public String d() {
        return this.A + "_push_conv_";
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public List<Conversation> k() {
        return com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.model.a.d(g.a(this.B).c().l());
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public Conversation l(String str) {
        return com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.model.a.b(g.a(this.B).c().m(str));
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public List<Conversation> m(List<String> list) {
        return com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.model.a.d(g.a(this.B).c().n(list));
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public int n() {
        return g.a(this.B).c().o();
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public boolean o(Conversation conversation) {
        if (conversation instanceof PushConversation) {
            return g.a(this.B).c().p(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.model.a.a((PushConversation) conversation));
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public boolean q(Conversation conversation) {
        if (conversation instanceof PushConversation) {
            return g.a(this.B).c().q(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.model.a.a((PushConversation) conversation));
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public void r(Conversation conversation, final com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        if (conversation instanceof PushConversation) {
            g.a(this.B).c().r(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.model.a.a((PushConversation) conversation), new com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean>() { // from class: com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.a.2
                @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                public void b(String str, Object obj) {
                    gVar.b(str, obj);
                }

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                /* renamed from: e */
                public void a(Boolean bool) {
                    gVar.a(bool);
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public boolean s(Conversation conversation) {
        if (conversation instanceof PushConversation) {
            return g.a(this.B).c().s(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.model.a.a((PushConversation) conversation));
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public void w(String str, boolean z, com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        g.a(this.B).c().v(str, z, gVar);
    }

    public a(String str) {
        this.A = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean x(Conversation conversation) {
        if (conversation.getUnreadCount() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.chat.base.b.c
    public void h(c.a<Conversation> aVar) {
        super.h(aVar);
        g.a(this.B).c().h(this.C);
    }

    @Override // com.xunmeng.pinduoduo.chat.base.b.c
    public void i(c.a<Conversation> aVar) {
        super.i(aVar);
        if (l.u(this.b) == 0) {
            g.a(this.B).c().i(this.C);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public boolean t(List<Conversation> list) {
        return g.a(this.B).c().t(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.model.a.c(m.b.i(list).o(b.f13156a).n(c.f13157a).k()));
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public void u(String str) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_mark_logic_read_when_mark_5620", true) && TextUtils.equals(str, "7")) {
            String h = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().h(7);
            Iterator V = l.V(m.b.i(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(h).k()).o(d.f13158a).k());
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(h).u(((Conversation) V.next()).getUid());
            }
        }
        g.a(this.B).c().u(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ PushConversation y(Conversation conversation) {
        return (PushConversation) conversation;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean z(Conversation conversation) {
        return conversation instanceof PushConversation;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public boolean p(List<Conversation> list) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.base.b.c
    public String c() {
        return "dcenter";
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public void v(String str, boolean z, com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
    }
}
