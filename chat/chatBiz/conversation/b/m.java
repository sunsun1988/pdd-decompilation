package com.xunmeng.pinduoduo.chat.chatBiz.conversation.b;

import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.ConvPageProps;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f10125a;
    private final ConvPageProps u;
    private final com.xunmeng.pinduoduo.chat.foundation.a.b<Conversation> v;
    private final a w;
    private List<com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d> x;
    private final com.xunmeng.pinduoduo.chat.foundation.a.t<Conversation> y;
    private final com.xunmeng.pinduoduo.chat.foundation.a.t<Conversation> z;

    private void A() {
        if (com.android.efix.d.c(new Object[0], this, f10125a, false, 21379).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("ConversationListModel", "initSceneModel start");
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.b.d();
        if (com.xunmeng.pinduoduo.chat.foundation.utils.z.A()) {
            List<com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d> k = m.b.i(B()).n(z.f10140a).n(aa.f10098a).k();
            this.x = k;
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(k);
            while (V.hasNext()) {
                ((com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d) V.next()).e(this.z);
            }
        } else {
            m.b.i(B()).n(ab.f10099a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.ac

                /* renamed from: a  reason: collision with root package name */
                private final m f10100a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f10100a.f((String) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10100a = this;
                }
            });
        }
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("ConversationListModel", "initSceneModel end");
    }

    private List<Integer> B() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f10125a, false, 21381);
        if (c.f1422a) {
            return (List) c.b;
        }
        return (List) m.b.a(this.u).g(ad.f10101a).c(new ArrayList());
    }

    private com.xunmeng.pinduoduo.chat.foundation.a.t<Conversation> C(final com.xunmeng.pinduoduo.chat.foundation.a.b<Conversation> bVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, this, f10125a, false, 21400);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.chat.foundation.a.t) c.b;
        }
        return new com.xunmeng.pinduoduo.chat.foundation.a.t<Conversation>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.m.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f10127a;

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void c(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10127a, false, 21360).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.b(this, collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void d(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10127a, false, 21352).f1422a) {
                    return;
                }
                bVar.b(collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void e(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10127a, false, 21370).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.c(this, collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void f(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10127a, false, 21356).f1422a) {
                    return;
                }
                bVar.c(collection);
            }
        };
    }

    public void b() {
        if (com.android.efix.d.c(new Object[0], this, f10125a, false, 21349).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.chat.foundation.utils.z.A()) {
            m.b.i(this.x).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.n

                /* renamed from: a  reason: collision with root package name */
                private final m f10128a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f10128a.t((com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10128a = this;
                }
            });
            this.x.clear();
        } else {
            ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "ConversationListModel#onDestroy", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.o

                /* renamed from: a  reason: collision with root package name */
                private final m f10129a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f10129a.q();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10129a = this;
                }
            });
        }
        this.v.i(this.y);
        this.v.g();
        this.w.b();
    }

    public void c(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f10125a, false, 21353).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.chat.foundation.utils.z.A()) {
            com.xunmeng.pinduoduo.chat.newChat.init.g.a();
            m.b.i(this.x).m(x.f10138a);
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "ConversationListModel#refreshSceneOld", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.y

            /* renamed from: a  reason: collision with root package name */
            private final m f10139a;

            @Override // java.lang.Runnable
            public void run() {
                this.f10139a.l();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10139a = this;
            }
        });
    }

    public void d() {
        if (com.android.efix.d.c(new Object[0], this, f10125a, false, 21357).f1422a) {
            return;
        }
        this.w.c();
    }

    public void e(List<Integer> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f10125a, false, 21374).f1422a) {
            return;
        }
        this.w.d(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d dVar) {
        dVar.f(this.z);
    }

    public m(ConvPageProps convPageProps, final com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.f fVar) {
        this.u = convPageProps;
        com.xunmeng.pinduoduo.chat.foundation.a.b<Conversation> b = e.b();
        this.v = b;
        this.w = new a(b);
        this.z = C(b);
        com.xunmeng.pinduoduo.chat.foundation.a.t<Conversation> tVar = new com.xunmeng.pinduoduo.chat.foundation.a.t<Conversation>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.m.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f10126a;

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void c(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10126a, false, 21351).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.b(this, collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void d(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10126a, false, 21350).f1422a) {
                    return;
                }
                fVar.a(collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void e(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10126a, false, 21364).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.c(this, collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void f(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10126a, false, 21388).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.d(this, collection);
            }
        };
        this.y = tVar;
        b.h(tVar);
        A();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d j(String str) {
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.b.e(str);
        return af.b(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void m(com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d dVar) {
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.b.f(dVar.b());
        dVar.c();
        dVar.d(dVar.g());
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.b.h(dVar.b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void p(com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d dVar) {
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.b.f(dVar.b());
        dVar.c();
        dVar.d(dVar.g());
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.b.h(dVar.b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(final String str) {
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.b.e(str);
        m.b.a(af.b(str)).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, str) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.ae

            /* renamed from: a  reason: collision with root package name */
            private final m f10102a;
            private final String b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10102a.g(this.b, (com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10102a = this;
                this.b = str;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(final String str, final com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d dVar) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "ConversationListModel#init", new Runnable(this, str, dVar) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.p

            /* renamed from: a  reason: collision with root package name */
            private final m f10130a;
            private final String b;
            private final com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d c;

            @Override // java.lang.Runnable
            public void run() {
                this.f10130a.h(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10130a = this;
                this.b = str;
                this.c = dVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(String str, com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d dVar) {
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.b.f(str);
        dVar.e(this.z);
        dVar.c();
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.b.h(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l() {
        com.xunmeng.pinduoduo.chat.newChat.init.g.a();
        m.b.i(B()).n(q.f10131a).n(r.f10132a).m(s.f10133a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q() {
        m.b.i(B()).n(u.f10135a).n(v.f10136a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.w

            /* renamed from: a  reason: collision with root package name */
            private final m f10137a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10137a.r((com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10137a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d dVar) {
        dVar.h();
        dVar.f(this.z);
    }
}
