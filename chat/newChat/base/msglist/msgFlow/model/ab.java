package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.b.c;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Group;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.ab;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ab implements com.xunmeng.pinduoduo.chat.foundation.baseComponent.b.d {

    /* renamed from: a  reason: collision with root package name */
    public final String f12595a = "MsgFlowModel";
    private MsgPageProps m;
    private String n;
    private a o;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class a implements c.a<Group> {
        private com.xunmeng.pinduoduo.chat.api.foundation.g<Group> c;
        private String d;

        public a(com.xunmeng.pinduoduo.chat.api.foundation.g<Group> gVar, String str) {
            this.c = gVar;
            this.d = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b(Group group) {
            if (TextUtils.equals(group.getGroupId(), this.d)) {
                this.c.a(group);
            }
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onChange(List<Group> list) {
            m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.ah

                /* renamed from: a  reason: collision with root package name */
                private final ab.a f12602a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f12602a.b((Group) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12602a = this;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onAdd(List<Group> list) {
            com.xunmeng.pinduoduo.chat.base.b.d.a(this, list);
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onDelete(List<Group> list) {
            com.xunmeng.pinduoduo.chat.base.b.d.b(this, list);
        }
    }

    public void c(final String str, final Message message, final int i, final com.xunmeng.pinduoduo.chat.foundation.baseComponent.a<List<Message>> aVar) {
        p(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, str, message, i, aVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.ac

            /* renamed from: a  reason: collision with root package name */
            private final ab f12597a;
            private final String b;
            private final Message c;
            private final int d;
            private final com.xunmeng.pinduoduo.chat.foundation.baseComponent.a e;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f12597a.j(this.b, this.c, this.d, this.e, (Boolean) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12597a = this;
                this.b = str;
                this.c = message;
                this.d = i;
                this.e = aVar;
            }
        });
    }

    public void e(com.xunmeng.pinduoduo.chat.api.foundation.g<Group> gVar) {
        this.o = new a(gVar, this.m.uid);
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.c(this.n).h(this.o);
    }

    public void f() {
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.c(this.n).i(this.o);
    }

    public ab(MsgPageProps msgPageProps) {
        this.m = msgPageProps;
        this.n = msgPageProps.identifier;
    }

    private void p(final com.xunmeng.pinduoduo.chat.api.foundation.c<Boolean> cVar) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_first_message_load_5510", true)) {
            cVar.accept(true);
        } else {
            ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "MsgFlowModel#firstLoadExe", new Runnable(cVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.ad

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.chat.api.foundation.c f12598a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f12598a.accept(true);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12598a = cVar;
                }
            });
        }
    }

    public void d(final String str, final com.xunmeng.pinduoduo.chat.foundation.baseComponent.a<Conversation> aVar) {
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "MsgFlowModel#getConversation", new Runnable(this, str, aVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.ae

            /* renamed from: a  reason: collision with root package name */
            private final ab f12599a;
            private final String b;
            private final com.xunmeng.pinduoduo.chat.foundation.baseComponent.a c;

            @Override // java.lang.Runnable
            public void run() {
                this.f12599a.h(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12599a = this;
                this.b = str;
                this.c = aVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(String str, com.xunmeng.pinduoduo.chat.foundation.baseComponent.a aVar) {
        aVar.e(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.n).l(str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(String str, Message message, int i, com.xunmeng.pinduoduo.chat.foundation.baseComponent.a aVar, Boolean bool) {
        aVar.e(m.b.i(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().b(this.n).o(str, message, i)).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.af

            /* renamed from: a  reason: collision with root package name */
            private final ab f12600a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return this.f12600a.l((Message) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12600a = this;
            }
        }).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.ag

            /* renamed from: a  reason: collision with root package name */
            private final ab f12601a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return this.f12601a.k((Message) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12601a = this;
            }
        }).k());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean k(Message message) {
        if ((message.getFrom() != null && TextUtils.equals(message.getFrom(), this.m.uid)) || (message.getTo() != null && TextUtils.equals(message.getTo(), this.m.uid))) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean l(Message message) {
        if (message.getId() != null) {
            return true;
        }
        PLog.logI("MsgFlowModel", "item.getId() null " + message.getMsgId(), "0");
        return false;
    }

    public void b() {
    }

    public void g() {
        f();
    }
}
