package com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a;

import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.b.a;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.model.PushConversation;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class an implements a.InterfaceC0513a<Conversation>, com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d {
    public static com.android.efix.a i;
    public com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.f j = new com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.f();
    public Boolean k;
    private String q;
    private com.xunmeng.pinduoduo.chat.foundation.a.t r;
    private com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d s;

    private void t(List<Conversation> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, i, false, 21500).f1422a) {
            return;
        }
        Message0 message0 = new Message0("chat_update_push_unread_count");
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Conversation conversation = (Conversation) V.next();
            if (conversation instanceof PushConversation) {
                PushConversation pushConversation = (PushConversation) conversation;
                message0.put(pushConversation.getMsgGroup(), Integer.valueOf(pushConversation.getAllUnreadCount()));
            }
        }
        MessageCenter.getInstance().send(message0);
    }

    private void u() {
        if (!com.android.efix.d.c(new Object[0], this, i, false, 21502).f1422a && this.s != null) {
            ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "PDD.PushConversationModel#listenSDKLogisticData", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.ar

                /* renamed from: a  reason: collision with root package name */
                private final an f10073a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f10073a.n();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10073a = this;
                }
            });
            this.s.e(new com.xunmeng.pinduoduo.chat.foundation.a.t<Conversation>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.an.2

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f10069a;

                @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
                public void c(Collection<Conversation> collection) {
                    if (com.android.efix.d.c(new Object[]{collection}, this, f10069a, false, 21445).f1422a) {
                        return;
                    }
                    an.this.j.b(collection);
                }

                @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
                public void d(Collection<Conversation> collection) {
                    if (com.android.efix.d.c(new Object[]{collection}, this, f10069a, false, 21461).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.chat.foundation.a.u.a(this, collection);
                }

                @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
                public void e(Collection<Conversation> collection) {
                    if (com.android.efix.d.c(new Object[]{collection}, this, f10069a, false, 21447).f1422a) {
                        return;
                    }
                    an.this.j.b(collection);
                }

                @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
                public void f(Collection<Conversation> collection) {
                    if (com.android.efix.d.c(new Object[]{collection}, this, f10069a, false, 21448).f1422a) {
                        return;
                    }
                    an.this.j.c(collection);
                }
            });
        }
    }

    private void v(final PushConversation pushConversation) {
        if (com.android.efix.d.c(new Object[]{pushConversation}, this, i, false, 21503).f1422a) {
            return;
        }
        if (pushConversation.getSetTopByUser() != null) {
            com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("PDD.PushConversationModel", "pay-box-pin-status setTopByUser");
            return;
        }
        Boolean bool = this.k;
        if (bool == null) {
            NetworkWrap.c("/api/fission/functions/app-chat/pay-box-pin-status", new JsonObject(), new NetworkWrap.a<JsonObject>(JsonObject.class) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.an.3
                public static com.android.efix.a e;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap.a
                /* renamed from: h */
                public void a(NetworkWrap.b bVar, JsonObject jsonObject) {
                    if (com.android.efix.d.c(new Object[]{bVar, jsonObject}, this, e, false, 21446).f1422a) {
                        return;
                    }
                    if (bVar == null && jsonObject != null) {
                        if (jsonObject.has("should_pin")) {
                            an.this.k = Boolean.valueOf(jsonObject.get("should_pin").getAsBoolean());
                            an anVar = an.this;
                            anVar.l(pushConversation, com.xunmeng.pinduoduo.aop_defensor.p.g(anVar.k));
                            com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.b("PDD.PushConversationModel", "pay-box-pin-status should_pin: %s", an.this.k);
                        }
                    } else if (bVar != null) {
                        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.b("PDD.PushConversationModel", "pay-box-pin-status error: %s", bVar);
                    }
                }
            });
        } else {
            l(pushConversation, com.xunmeng.pinduoduo.aop_defensor.p.g(bool));
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.base.b.a.InterfaceC0513a
    public void a(int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i2)}, this, i, false, 21499).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.p.b(i2, null);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public void c() {
        if (com.android.efix.d.c(new Object[0], this, i, false, 21440).f1422a) {
            return;
        }
        List<Conversation> k = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.q).k();
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.b.g(this.q, com.xunmeng.pinduoduo.aop_defensor.l.u(k));
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("PDD.PushConversationModel", "loadAllConversationList Push " + com.xunmeng.pinduoduo.aop_defensor.l.u(k));
        this.j.b(k);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(k) == 0) {
            com.xunmeng.pinduoduo.chat.api.foundation.t.a(90466, 15, 1);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public void d(Collection<Conversation> collection) {
        if (com.android.efix.d.c(new Object[]{collection}, this, i, false, 21467).f1422a) {
            return;
        }
        m.b.i(collection).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.aq

            /* renamed from: a  reason: collision with root package name */
            private final an f10072a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10072a.o((Conversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10072a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public void e(com.xunmeng.pinduoduo.chat.foundation.a.t<Conversation> tVar) {
        if (com.android.efix.d.c(new Object[]{tVar}, this, i, false, 21443).f1422a) {
            return;
        }
        this.j.h(tVar);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public void f(com.xunmeng.pinduoduo.chat.foundation.a.t<Conversation> tVar) {
        if (com.android.efix.d.c(new Object[]{tVar}, this, i, false, 21465).f1422a) {
            return;
        }
        this.j.i(tVar);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public Collection<Conversation> g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, i, false, 21474);
        if (c.f1422a) {
            return (Collection) c.b;
        }
        return this.j.f();
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public void h() {
        if (com.android.efix.d.c(new Object[0], this, i, false, 21473).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.q).i(this);
        this.j.g();
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d dVar = this.s;
        if (dVar != null) {
            dVar.h();
        }
    }

    public void l(final Conversation conversation, final boolean z) {
        if (com.android.efix.d.c(new Object[]{conversation, new Byte(z ? (byte) 1 : (byte) 0)}, this, i, false, 21508).f1422a) {
            return;
        }
        final String uid = conversation.getUid();
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "PushUserInfoNode#setPayConversationTop", new Runnable(this, uid, z, conversation) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.as

            /* renamed from: a  reason: collision with root package name */
            private final an f10074a;
            private final String b;
            private final boolean c;
            private final Conversation d;

            @Override // java.lang.Runnable
            public void run() {
                this.f10074a.m(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10074a = this;
                this.b = uid;
                this.c = z;
                this.d = conversation;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
    public void onAdd(List<Conversation> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, i, false, 21491).f1422a) {
            return;
        }
        t(list);
        this.j.b(list);
    }

    @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
    public void onChange(List<Conversation> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, i, false, 21495).f1422a) {
            return;
        }
        t(list);
        this.j.b(list);
    }

    @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
    public void onDelete(List<Conversation> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, i, false, 21492).f1422a) {
            return;
        }
        t(list);
        this.j.c(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n() {
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d dVar = this.s;
        if (dVar != null) {
            dVar.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(Conversation conversation) {
        if (conversation instanceof PushConversation) {
            PushConversation pushConversation = (PushConversation) conversation;
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(pushConversation.getMsgGroup(), "6")) {
                v(pushConversation);
            }
        }
    }

    public an(String str) {
        this.q = str;
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(str).h(this);
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("PDD.PushConversationModel", "init PushConversationViewModel " + str);
        this.s = (com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d) m.a.a(7).g(ao.f10070a).g(ap.f10071a).b();
        u();
        com.xunmeng.pinduoduo.chat.foundation.a.t<Conversation> tVar = new com.xunmeng.pinduoduo.chat.foundation.a.t<Conversation>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.an.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f10068a;

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void c(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10068a, false, 21442).f1422a) {
                    return;
                }
                an.this.d(collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void d(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10068a, false, 21468).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.a(this, collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void e(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10068a, false, 21470).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.c(this, collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void f(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10068a, false, 21472).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.d(this, collection);
            }
        };
        this.r = tVar;
        this.j.h(tVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(String str, boolean z, Conversation conversation) {
        if (com.xunmeng.pinduoduo.chat.foundation.utils.z.n()) {
            Conversation l = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.q).l(str);
            if (l != null && l.isTop() != z) {
                l.setTop(z);
                com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.q).s(conversation);
                return;
            }
            return;
        }
        conversation.setTop(z);
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.q).s(conversation);
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public String b() {
        return this.q;
    }
}
