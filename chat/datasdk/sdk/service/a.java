package com.xunmeng.pinduoduo.chat.datasdk.sdk.service;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.b.c;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.po.ConversationPO;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.ConversationDeleteNode;
import com.xunmeng.pinduoduo.chat.datasdk.sync.conversation.httpcall.bean.ConvSyncBean;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends y {
    private String C;
    private com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a.a D;
    private com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.a E;
    private com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.e F;
    private ConversationDeleteNode G;
    private com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.o H;
    private com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.b I;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean B(ConversationPO conversationPO) {
        return !TextUtils.equals(com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.C).f().getSelfUserId(this.C), conversationPO.getUid());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.base.b.c
    public String d() {
        return this.C + "_conv_";
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public List<Conversation> k() {
        return com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.a.d(this.C, m.b.i(this.D.h()).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b

            /* renamed from: a  reason: collision with root package name */
            private final a f10857a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return this.f10857a.B((ConversationPO) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10857a = this;
            }
        }).k());
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public Conversation l(String str) {
        return com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.a.a(this.C, this.D.f(str));
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public List<Conversation> m(List<String> list) {
        return com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.a.d(this.C, this.D.g(list));
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public boolean o(Conversation conversation) {
        boolean z;
        if (this.D.a(com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.a.b(conversation)) > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.C).b().e(Arrays.asList(conversation));
        }
        return z;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public boolean p(List<Conversation> list) {
        this.D.b(com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.a.c(list));
        com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.C).b().e(list);
        return true;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public boolean q(Conversation conversation) {
        return this.G.b(conversation);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public boolean s(Conversation conversation) {
        boolean d = this.D.d(com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.a.b(conversation));
        if (d) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.C).b().g(Arrays.asList(conversation));
        }
        return d;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public boolean t(List<Conversation> list) {
        this.D.e(com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.a.c(list));
        com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.C).b().g(list);
        return true;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public void u(String str) {
        this.E.a(str);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public void v(String str, boolean z, com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        this.I.b(str, z, gVar);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public void w(String str, boolean z, com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        this.I.c(str, z, gVar);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.y
    public void x(List<ConvSyncBean> list) {
        this.H.a(list, false);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.y
    public void z() {
        this.E.b();
        this.G.d();
    }

    public a(String str) {
        this.C = str;
        this.D = new com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a.a(str);
        this.E = new com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.a(str);
        this.F = new com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.e(str);
        this.G = new ConversationDeleteNode(str);
        this.H = new com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.o(str);
        this.I = new com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.b(str);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.y
    public void A() {
        j();
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.e eVar = this.F;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.base.b.c
    public void h(c.a<Conversation> aVar) {
        super.h(aVar);
        this.F.b();
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public int n() {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(k());
        int i = 0;
        while (V.hasNext()) {
            Conversation conversation = (Conversation) V.next();
            if (conversation.getRemindType() == 0 && !TextUtils.equals("1", String.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.h(conversation.getExt(), "group_message_frequence_control")))) {
                i += conversation.getAllUnreadCount();
            }
        }
        return i;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.t
    public void r(Conversation conversation, com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        boolean q = q(conversation);
        if (gVar == null) {
            return;
        }
        if (q) {
            gVar.a(true);
        } else {
            gVar.b("delete failed", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.base.b.c
    public String c() {
        return "MsgSDK";
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.y
    public void y() {
    }
}
