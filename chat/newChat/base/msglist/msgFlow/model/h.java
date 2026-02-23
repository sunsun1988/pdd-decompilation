package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model;

import android.os.Looper;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.h;
import com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.b;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h {
    private final List<Message> B = Collections.synchronizedList(new ArrayList());
    private com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.b<a> C = new com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.b<>();

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void onLoadInit(List<Message> list);

        void onLoadInit(List<Message> list, List<Long> list2);

        void onLoadMore(List<Message> list, int i);
    }

    private List<Message> E(List<Message> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            Long l = null;
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Message message = (Message) V.next();
                if (message.getId().equals(l)) {
                    V.remove();
                } else {
                    l = message.getId();
                }
            }
        }
        return list;
    }

    private List<Message> F(List<Message> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            Collections.sort(list, aa.f12594a);
            return list;
        }
        return new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void A(a aVar) {
        aVar.onLoadInit(this.B);
    }

    public List<Message> b() {
        return new ArrayList(this.B);
    }

    public void e(final List<Message> list, final com.xunmeng.pinduoduo.chat.api.foundation.c<Boolean> cVar) {
        D(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, list, cVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.v

            /* renamed from: a  reason: collision with root package name */
            private final h f12622a;
            private final List b;
            private final com.xunmeng.pinduoduo.chat.api.foundation.c c;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f12622a.r(this.b, this.c, (Boolean) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12622a = this;
                this.b = list;
                this.c = cVar;
            }
        });
    }

    public void h(a aVar) {
        this.C.a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(List list) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.B) > 0 && list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            final Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.B);
            while (V.hasNext()) {
                final Message message = (Message) V.next();
                m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(message, V) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.k

                    /* renamed from: a  reason: collision with root package name */
                    private final Message f12611a;
                    private final Iterator b;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        h.l(this.f12611a, this.b, (Message) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12611a = message;
                        this.b = V;
                    }
                });
            }
            this.C.c(new b.InterfaceC0557b(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.l

                /* renamed from: a  reason: collision with root package name */
                private final h f12612a;

                @Override // com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.b.InterfaceC0557b
                public void onNotify(Object obj) {
                    this.f12612a.k((h.a) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12612a = this;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(a aVar) {
        aVar.onLoadInit(this.B);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(final List list, final com.xunmeng.pinduoduo.chat.api.foundation.c cVar) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            this.B.addAll(list);
            this.C.c(new b.InterfaceC0557b(this, list, cVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.m

                /* renamed from: a  reason: collision with root package name */
                private final h f12613a;
                private final List b;
                private final com.xunmeng.pinduoduo.chat.api.foundation.c c;

                @Override // com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.b.InterfaceC0557b
                public void onNotify(Object obj) {
                    this.f12613a.n(this.b, this.c, (h.a) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12613a = this;
                    this.b = list;
                    this.c = cVar;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(List list, final com.xunmeng.pinduoduo.chat.api.foundation.c cVar, Boolean bool) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            this.B.addAll(list);
            this.C.c(new b.InterfaceC0557b(this, cVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.o

                /* renamed from: a  reason: collision with root package name */
                private final h f12615a;
                private final com.xunmeng.pinduoduo.chat.api.foundation.c b;

                @Override // com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.b.InterfaceC0557b
                public void onNotify(Object obj) {
                    this.f12615a.s(this.b, (h.a) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12615a = this;
                    this.b = cVar;
                }
            });
            return;
        }
        cVar.accept(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(com.xunmeng.pinduoduo.chat.api.foundation.c cVar, a aVar) {
        aVar.onLoadInit(E(F(this.B)));
        cVar.accept(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(final List list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            this.B.addAll(0, E(F(list)));
            this.C.c(new b.InterfaceC0557b(this, list) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.p

                /* renamed from: a  reason: collision with root package name */
                private final h f12616a;
                private final List b;

                @Override // com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.b.InterfaceC0557b
                public void onNotify(Object obj) {
                    this.f12616a.u(this.b, (h.a) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12616a = this;
                    this.b = list;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u(List list, a aVar) {
        aVar.onLoadMore(this.B, com.xunmeng.pinduoduo.aop_defensor.l.u(list));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v(final List list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            for (final int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.B); i++) {
                m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, i) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.q

                    /* renamed from: a  reason: collision with root package name */
                    private final h f12617a;
                    private final int b;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        this.f12617a.y(this.b, (Message) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12617a = this;
                        this.b = i;
                    }
                });
            }
            this.C.c(new b.InterfaceC0557b(this, list) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.r

                /* renamed from: a  reason: collision with root package name */
                private final h f12618a;
                private final List b;

                @Override // com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.b.InterfaceC0557b
                public void onNotify(Object obj) {
                    this.f12618a.w(this.b, (h.a) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12618a = this;
                    this.b = list;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void y(int i, Message message) {
        if (((Message) com.xunmeng.pinduoduo.aop_defensor.l.y(this.B, i)).getId().equals(message.getId())) {
            this.B.set(i, message);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void z() {
        this.B.clear();
        this.C.c(new b.InterfaceC0557b(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.u

            /* renamed from: a  reason: collision with root package name */
            private final h f12621a;

            @Override // com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention.b.InterfaceC0557b
            public void onNotify(Object obj) {
                this.f12621a.A((h.a) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12621a = this;
            }
        });
    }

    private void D(final com.xunmeng.pinduoduo.chat.api.foundation.c<Boolean> cVar) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            cVar.accept(true);
        } else if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_use_send_at_front_5510", true)) {
            ThreadPool.getInstance().getMainHandler2(ThreadBiz.Chat).postAtFrontOfQueue(new Runnable(cVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.w

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.chat.api.foundation.c f12623a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f12623a.accept(true);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12623a = cVar;
                }
            });
        } else {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("MessageDataModel#invokeUI", new Runnable(cVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.x

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.chat.api.foundation.c f12624a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f12624a.accept(true);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12624a = cVar;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ int i(Message message, Message message2) {
        long c = com.xunmeng.pinduoduo.aop_defensor.p.c(message.getId()) - com.xunmeng.pinduoduo.aop_defensor.p.c(message2.getId());
        if (c == 0) {
            return 0;
        }
        if (c > 0) {
            return 1;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void l(Message message, Iterator it, Message message2) {
        if (message.getId().equals(message2.getId())) {
            it.remove();
        }
    }

    public void a() {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("MessageDataModel#onClear", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.i

            /* renamed from: a  reason: collision with root package name */
            private final h f12609a;

            @Override // java.lang.Runnable
            public void run() {
                this.f12609a.z();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12609a = this;
            }
        });
    }

    public void c(final List<Message> list) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("MessageDataModel#updateMessageList", new Runnable(this, list) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.j

            /* renamed from: a  reason: collision with root package name */
            private final h f12610a;
            private final List b;

            @Override // java.lang.Runnable
            public void run() {
                this.f12610a.v(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12610a = this;
                this.b = list;
            }
        });
    }

    public void d(final List<Message> list) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("MessageDataModel#addOldMessageList", new Runnable(this, list) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.t

            /* renamed from: a  reason: collision with root package name */
            private final h f12620a;
            private final List b;

            @Override // java.lang.Runnable
            public void run() {
                this.f12620a.t(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12620a = this;
                this.b = list;
            }
        });
    }

    public void f(final List<Message> list, final com.xunmeng.pinduoduo.chat.api.foundation.c<Boolean> cVar) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("MessageDataModel#addNewMessageList", new Runnable(this, list, cVar) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.y

            /* renamed from: a  reason: collision with root package name */
            private final h f12625a;
            private final List b;
            private final com.xunmeng.pinduoduo.chat.api.foundation.c c;

            @Override // java.lang.Runnable
            public void run() {
                this.f12625a.m(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12625a = this;
                this.b = list;
                this.c = cVar;
            }
        });
    }

    public void g(final List<Message> list) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("MessageDataModel#deleteMessageList", new Runnable(this, list) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.z

            /* renamed from: a  reason: collision with root package name */
            private final h f12626a;
            private final List b;

            @Override // java.lang.Runnable
            public void run() {
                this.f12626a.j(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12626a = this;
                this.b = list;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(List list, com.xunmeng.pinduoduo.chat.api.foundation.c cVar, a aVar) {
        aVar.onLoadInit(E(F(this.B)), m.b.i(list).n(n.f12614a).k());
        cVar.accept(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void w(List list, a aVar) {
        aVar.onLoadInit(E(F(this.B)), m.b.i(list).n(s.f12619a).k());
    }
}
