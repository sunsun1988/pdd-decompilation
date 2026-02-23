package com.xunmeng.pinduoduo.chat.service.chatInfo;

import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.http.HttpCall;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap;
import com.xunmeng.pinduoduo.chat.api.foundation.d;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.MallRecordInfo;
import com.xunmeng.pinduoduo.chat.service.chatInfo.bean.ChatInfoListItem;
import com.xunmeng.pinduoduo.chat.service.chatInfo.bean.ChatInfoListRequest;
import com.xunmeng.pinduoduo.chat.service.chatInfo.c;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c extends com.xunmeng.pinduoduo.chat.api.foundation.a {
    private ConcurrentHashMap<String, ChatInfo> L;

    /* renamed from: a  reason: collision with root package name */
    public ConcurrentLinkedQueue<String> f12801a;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.service.chatInfo.c$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 extends NetworkWrap.c<ChatInfoListItem> {
        final /* synthetic */ List e;
        final /* synthetic */ InterfaceC0553c f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Class cls, List list, InterfaceC0553c interfaceC0553c) {
            super(cls);
            this.e = list;
            this.f = interfaceC0553c;
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap.a
        /* renamed from: h */
        public void a(NetworkWrap.b bVar, List<ChatInfoListItem> list) {
            c.this.f12801a.removeAll(this.e);
            final List k = m.b.i(list).n(ag.f12796a).k();
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007326\u0005\u0007%d", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(k)));
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.f, new com.xunmeng.pinduoduo.chat.api.foundation.c(k) { // from class: com.xunmeng.pinduoduo.chat.service.chatInfo.ah

                /* renamed from: a  reason: collision with root package name */
                private final List f12797a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((c.InterfaceC0553c) obj).a(this.f12797a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12797a = k;
                }
            });
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static abstract class a extends NetworkWrap.a<ChatInfo> {
        private String e;
        private boolean f;

        public abstract void g(boolean z, ChatInfo chatInfo);

        /* JADX INFO: Access modifiers changed from: protected */
        public a(String str) {
            super(ChatInfo.class);
            this.f = false;
            this.e = str;
        }

        public void h(boolean z, ChatInfo chatInfo) {
            if (!this.f) {
                g(z, chatInfo);
                this.f = true;
            }
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.NetworkWrap.a
        /* renamed from: i */
        public void a(NetworkWrap.b bVar, final ChatInfo chatInfo) {
            String str;
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007321", "0");
            boolean z = true;
            if (bVar != null && bVar.f8958a == 80000 && (str = this.e) != null) {
                PLog.logW(com.pushsdk.a.d, "\u0005\u000732s\u0005\u0007%s", "0", str);
                Message0 message0 = new Message0("delete_invalid_conversation");
                message0.put("mall_id", this.e);
                MessageCenter.getInstance().send(message0);
            }
            if (chatInfo == null) {
                z = false;
            }
            h(z, chatInfo);
            if (chatInfo == null) {
                return;
            }
            if (chatInfo.getFunctionControl() != null) {
                PLog.logI("ChatInfoService", "onResponse function control:" + chatInfo.getFunctionControl().toString(), "0");
            }
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Chat).post("ChatInfoService#saveLocalMallInfo", new Runnable(chatInfo) { // from class: com.xunmeng.pinduoduo.chat.service.chatInfo.ai

                /* renamed from: a  reason: collision with root package name */
                private final ChatInfo f12798a;

                @Override // java.lang.Runnable
                public void run() {
                    c.a.k(this.f12798a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12798a = chatInfo;
                }
            });
            c.b().c(this.e, chatInfo);
            com.xunmeng.pinduoduo.chat.api.foundation.d.c(b.class, new com.xunmeng.pinduoduo.chat.api.foundation.c(chatInfo) { // from class: com.xunmeng.pinduoduo.chat.service.chatInfo.aj

                /* renamed from: a  reason: collision with root package name */
                private final ChatInfo f12799a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((c.b) obj).ch(this.f12799a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12799a = chatInfo;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void k(ChatInfo chatInfo) {
            MallRecordInfo mallRecord = chatInfo.toMallRecord();
            if (mallRecord != null) {
                com.xunmeng.pinduoduo.chat.mallsdk.i.a(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2).i()).e().h(mallRecord);
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b extends d.a {
        void ch(ChatInfo chatInfo);
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.service.chatInfo.c$c  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0553c {
        void a(List<ChatInfo> list);
    }

    private ChatInfo P(String str) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000732n\u0005\u0007%s", "0", str);
        MallRecordInfo f = com.xunmeng.pinduoduo.chat.mallsdk.i.a(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2).i()).e().f(str);
        if (f == null) {
            return null;
        }
        return ChatInfo.fromMallRecord(f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void H(ChatInfo chatInfo, a aVar) {
        boolean z;
        if (chatInfo != null) {
            z = true;
        } else {
            z = false;
        }
        aVar.h(z, chatInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void I(ChatInfo chatInfo, a aVar) {
        boolean z;
        if (chatInfo != null) {
            z = true;
        } else {
            z = false;
        }
        aVar.h(z, chatInfo);
    }

    private void O(List<String> list, InterfaceC0553c interfaceC0553c) {
        ChatInfoListRequest chatInfoListRequest = new ChatInfoListRequest();
        List k = m.b.i(list).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.service.chatInfo.n

            /* renamed from: a  reason: collision with root package name */
            private final c f12810a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return this.f12810a.q((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12810a = this;
            }
        }).k();
        if (k.isEmpty()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000732l", "0");
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(interfaceC0553c, p.f12812a);
            return;
        }
        chatInfoListRequest.chat_info_list = m.b.i(k).n(q.f12813a).k();
        PLog.logI(com.pushsdk.a.d, "\u0005\u000732m\u0005\u0007%d", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(k)));
        NetworkWrap.d("/api/rainbow/conv/conversation_list", com.xunmeng.pinduoduo.chat.api.foundation.f.e(chatInfoListRequest), new AnonymousClass1(ChatInfoListItem.class, k, interfaceC0553c));
    }

    private void R(String str, JsonObject jsonObject, Object obj, boolean z, a aVar) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000732E", "0");
        if (jsonObject == null) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.b(aVar, u.f12817a);
            return;
        }
        String str2 = com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/rainbow/conv/update_chat_info";
        try {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.add("chat_info", jsonObject);
            jsonObject2.addProperty("mall_id", str);
            jsonObject2.addProperty("is_inquiry", Boolean.valueOf(z));
            PLog.logD("ChatInfoService", com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject2), "0");
            HttpCall.get().tag(obj).method("POST").params(com.xunmeng.pinduoduo.chat.api.foundation.f.e(jsonObject2)).url(str2).header(com.xunmeng.pinduoduo.aj.c.b()).callback(aVar).build().execute();
        } catch (Exception e) {
            PLog.logE("ChatInfoService", "createUpdateChatInfo json error: " + Log.getStackTraceString(e), "0");
            com.xunmeng.pinduoduo.chat.api.foundation.m.b(aVar, v.f12818a);
        }
    }

    public static c b() {
        return (c) com.xunmeng.pinduoduo.chat.api.foundation.o.a(c.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ChatInfoListRequest.ChatInfoListRequestItem j(String str) {
        ChatInfoListRequest.ChatInfoListRequestItem chatInfoListRequestItem = new ChatInfoListRequest.ChatInfoListRequestItem();
        chatInfoListRequestItem.chat_type_id = 1L;
        chatInfoListRequestItem.id = str;
        return chatInfoListRequestItem;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void A(ChatInfo chatInfo) {
        com.xunmeng.pinduoduo.aop_defensor.l.J(this.L, chatInfo.getMallId(), chatInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void C(ChatInfo chatInfo) {
        com.xunmeng.pinduoduo.aop_defensor.l.J(this.L, chatInfo.getMallId(), chatInfo);
    }

    public void c(String str, ChatInfo chatInfo) {
        if (str != null && chatInfo != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.J(this.L, str, chatInfo);
        }
    }

    public void d(final String str, JsonObject jsonObject, Object obj, boolean z, final a aVar) {
        if (str == null) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.b(aVar, d.f12802a);
            return;
        }
        if (this.L.containsKey(str)) {
            final ChatInfo chatInfo = (ChatInfo) com.xunmeng.pinduoduo.aop_defensor.l.g(this.L, str);
            com.xunmeng.pinduoduo.chat.api.foundation.m.b(aVar, new com.xunmeng.pinduoduo.chat.api.foundation.c(chatInfo) { // from class: com.xunmeng.pinduoduo.chat.service.chatInfo.e

                /* renamed from: a  reason: collision with root package name */
                private final ChatInfo f12803a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj2) {
                    c.I(this.f12803a, (c.a) obj2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12803a = chatInfo;
                }
            });
        } else {
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Chat).post("ChatInfoService#getChatInfoFromDB", new Runnable(this, str, aVar) { // from class: com.xunmeng.pinduoduo.chat.service.chatInfo.o

                /* renamed from: a  reason: collision with root package name */
                private final c f12811a;
                private final String b;
                private final c.a c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f12811a.G(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12811a = this;
                    this.b = str;
                    this.c = aVar;
                }
            });
        }
        R(str, jsonObject, obj, z, aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.api.foundation.a
    public void l() {
        this.L = new ConcurrentHashMap<>();
        this.f12801a = new ConcurrentLinkedQueue<>();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean q(String str) {
        return !this.f12801a.contains(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean D(ChatInfo chatInfo) {
        return !TextUtils.isEmpty(chatInfo.getMallId());
    }

    private List<String> M(List<String> list, final List<ChatInfo> list2) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list2) == com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
            return null;
        }
        return m.b.i(list).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(list2) { // from class: com.xunmeng.pinduoduo.chat.service.chatInfo.k

            /* renamed from: a  reason: collision with root package name */
            private final List f12808a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                boolean p;
                p = m.b.i(this.f12808a).p(new com.xunmeng.pinduoduo.arch.foundation.a.d((String) obj) { // from class: com.xunmeng.pinduoduo.chat.service.chatInfo.x

                    /* renamed from: a  reason: collision with root package name */
                    private final String f12820a;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                    public boolean test(Object obj2) {
                        return c.v(this.f12820a, (ChatInfo) obj2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12820a = r1;
                    }
                });
                return p;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12808a = list2;
            }
        }).k();
    }

    private void N(List<String> list, final InterfaceC0553c interfaceC0553c) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 0) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(interfaceC0553c, l.f12809a);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            String str = (String) V.next();
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList2) >= 15) {
                arrayList.add(arrayList2);
                arrayList2 = new ArrayList();
            }
            arrayList2.add(str);
        }
        arrayList.add(arrayList2);
        final int u = com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList);
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007327\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(list)), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList)));
        final AtomicInteger atomicInteger = new AtomicInteger();
        final ArrayList arrayList3 = new ArrayList();
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
        while (V2.hasNext()) {
            O((List) V2.next(), new InterfaceC0553c(atomicInteger, arrayList3, u, interfaceC0553c) { // from class: com.xunmeng.pinduoduo.chat.service.chatInfo.m
                private final AtomicInteger b;
                private final List c;
                private final int d;
                private final c.InterfaceC0553c e;

                @Override // com.xunmeng.pinduoduo.chat.service.chatInfo.c.InterfaceC0553c
                public void a(List list2) {
                    c.r(this.b, this.c, this.d, this.e, list2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = atomicInteger;
                    this.c = arrayList3;
                    this.d = u;
                    this.e = interfaceC0553c;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q */
    public List<ChatInfo> K(Collection<String> collection) {
        return m.b.i(com.xunmeng.pinduoduo.chat.mallsdk.i.a(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2).i()).e().g(m.b.i(collection).n(r.f12814a).k())).n(s.f12815a).o(t.f12816a).k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean h(ChatInfo chatInfo) {
        ChatMallInfo mallInfo = chatInfo.getMallInfo();
        if (mallInfo == null || mallInfo.getLogo() == null || mallInfo.getMallName() == null || mallInfo.getPinyins() == null) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void r(AtomicInteger atomicInteger, final List list, int i, InterfaceC0553c interfaceC0553c, List list2) {
        atomicInteger.getAndIncrement();
        list.addAll(list2);
        if (atomicInteger.get() >= i) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(interfaceC0553c, new com.xunmeng.pinduoduo.chat.api.foundation.c(list) { // from class: com.xunmeng.pinduoduo.chat.service.chatInfo.w

                /* renamed from: a  reason: collision with root package name */
                private final List f12819a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((c.InterfaceC0553c) obj).a(this.f12819a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12819a = list;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean v(String str, ChatInfo chatInfo) {
        return !com.xunmeng.pinduoduo.aop_defensor.l.R(chatInfo.getMallId(), str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void z(ChatInfo chatInfo) {
        MallRecordInfo mallRecord = chatInfo.toMallRecord();
        if (mallRecord != null) {
            com.xunmeng.pinduoduo.chat.mallsdk.i.a(com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2).i()).e().h(mallRecord);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G(String str, a aVar) {
        final ChatInfo P = P(str);
        com.xunmeng.pinduoduo.chat.api.foundation.m.b(aVar, new com.xunmeng.pinduoduo.chat.api.foundation.c(P) { // from class: com.xunmeng.pinduoduo.chat.service.chatInfo.ac

            /* renamed from: a  reason: collision with root package name */
            private final ChatInfo f12793a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                c.H(this.f12793a, (c.a) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12793a = P;
            }
        });
    }

    public void e(List<String> list, final InterfaceC0553c interfaceC0553c) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 0) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(interfaceC0553c, ad.f12794a);
            return;
        }
        m.b i = m.b.i(list);
        ConcurrentHashMap<String, ChatInfo> concurrentHashMap = this.L;
        concurrentHashMap.getClass();
        final List<ChatInfo> k = i.n(ae.a(concurrentHashMap)).k();
        List<String> M = M(list, k);
        if (M == null) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(interfaceC0553c, new com.xunmeng.pinduoduo.chat.api.foundation.c(k) { // from class: com.xunmeng.pinduoduo.chat.service.chatInfo.af

                /* renamed from: a  reason: collision with root package name */
                private final List f12795a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((c.InterfaceC0553c) obj).a(this.f12795a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12795a = k;
                }
            });
            return;
        }
        List list2 = (List) m.b.i(M).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.chat.service.chatInfo.f

            /* renamed from: a  reason: collision with root package name */
            private final c f12804a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f12804a.K((Collection) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12804a = this;
            }
        }).c(new ArrayList());
        m.b.i(list2).o(g.f12805a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.service.chatInfo.h

            /* renamed from: a  reason: collision with root package name */
            private final c f12806a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f12806a.C((ChatInfo) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12806a = this;
            }
        });
        k.addAll(list2);
        List<String> M2 = M(list, k);
        if (M2 == null) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(interfaceC0553c, new com.xunmeng.pinduoduo.chat.api.foundation.c(k) { // from class: com.xunmeng.pinduoduo.chat.service.chatInfo.i

                /* renamed from: a  reason: collision with root package name */
                private final List f12807a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((c.InterfaceC0553c) obj).a(this.f12807a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12807a = k;
                }
            });
        } else {
            N(M2, new InterfaceC0553c(this, k, interfaceC0553c) { // from class: com.xunmeng.pinduoduo.chat.service.chatInfo.j
                private final c b;
                private final List c;
                private final c.InterfaceC0553c d;

                @Override // com.xunmeng.pinduoduo.chat.service.chatInfo.c.InterfaceC0553c
                public void a(List list3) {
                    this.b.w(this.c, this.d, list3);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = k;
                    this.d = interfaceC0553c;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void w(final List list, InterfaceC0553c interfaceC0553c, final List list2) {
        m.b.i(list2).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.service.chatInfo.y

            /* renamed from: a  reason: collision with root package name */
            private final c f12821a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f12821a.A((ChatInfo) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12821a = this;
            }
        });
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Chat).post("ChatInfoService#saveLocalMallInfo2", new Runnable(list2) { // from class: com.xunmeng.pinduoduo.chat.service.chatInfo.z

            /* renamed from: a  reason: collision with root package name */
            private final List f12822a;

            @Override // java.lang.Runnable
            public void run() {
                m.b.i(this.f12822a).m(ab.f12792a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12822a = list2;
            }
        });
        list.addAll(list2);
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(interfaceC0553c, new com.xunmeng.pinduoduo.chat.api.foundation.c(list) { // from class: com.xunmeng.pinduoduo.chat.service.chatInfo.aa

            /* renamed from: a  reason: collision with root package name */
            private final List f12791a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((c.InterfaceC0553c) obj).a(this.f12791a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12791a = list;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String i(String str) {
        return str;
    }
}
