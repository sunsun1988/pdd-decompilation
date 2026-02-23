package com.xunmeng.pinduoduo.chat.newChat.base.a;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.api.service.message.IMsgExternalService;
import com.xunmeng.pinduoduo.chat.base.b.a;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.af;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.newChat.liaoliao.MessageExternalServiceImpl;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static volatile Map<String, Boolean> d = new ConcurrentHashMap();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.newChat.base.a.a$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements a.InterfaceC0513a<Conversation> {
        public static com.android.efix.a b;
        final /* synthetic */ String c;

        @Override // com.xunmeng.pinduoduo.chat.base.b.a.InterfaceC0513a
        public void a(int i) {
            if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 21645).f1422a) {
                return;
            }
            com.xunmeng.pinduoduo.chat.base.b.b.a(this, i);
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onAdd(final List<Conversation> list) {
            if (com.android.efix.d.c(new Object[]{list}, this, b, false, 21638).f1422a) {
                return;
            }
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.Chat;
            final String str = this.c;
            threadPool.computeTask(threadBiz, "ConversationChange#init", new Runnable(str, list) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.a.b

                /* renamed from: a  reason: collision with root package name */
                private final String f12022a;
                private final List b;

                @Override // java.lang.Runnable
                public void run() {
                    m.a.a(af.b(this.f12022a)).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(this.b) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.a.g

                        /* renamed from: a  reason: collision with root package name */
                        private final List f12027a;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            ((com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d) obj).d(this.f12027a);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f12027a = r1;
                        }
                    });
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12022a = str;
                    this.b = list;
                }
            });
            ThreadPool threadPool2 = ThreadPool.getInstance();
            ThreadBiz threadBiz2 = ThreadBiz.Chat;
            final String str2 = this.c;
            threadPool2.computeTask(threadBiz2, "ConversationChange#init", new Runnable(str2, list) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.a.c

                /* renamed from: a  reason: collision with root package name */
                private final String f12023a;
                private final List b;

                @Override // java.lang.Runnable
                public void run() {
                    com.xunmeng.pinduoduo.chat.api.foundation.d.c(IMsgExternalService.a.class, new com.xunmeng.pinduoduo.chat.api.foundation.c(this.f12023a, this.b) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.a.f

                        /* renamed from: a  reason: collision with root package name */
                        private final String f12026a;
                        private final List b;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            ((IMsgExternalService.a) obj).a(a.b(this.f12026a), MessageExternalServiceImpl.toConvEntityList(this.b));
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f12026a = r1;
                            this.b = r2;
                        }
                    });
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12023a = str2;
                    this.b = list;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onChange(final List<Conversation> list) {
            if (com.android.efix.d.c(new Object[]{list}, this, b, false, 21639).f1422a) {
                return;
            }
            ThreadPool threadPool = ThreadPool.getInstance();
            ThreadBiz threadBiz = ThreadBiz.Chat;
            final String str = this.c;
            threadPool.computeTask(threadBiz, "ConversationChange#onChange", new Runnable(str, list) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.a.d

                /* renamed from: a  reason: collision with root package name */
                private final String f12024a;
                private final List b;

                @Override // java.lang.Runnable
                public void run() {
                    com.xunmeng.pinduoduo.chat.api.foundation.d.c(IMsgExternalService.a.class, new com.xunmeng.pinduoduo.chat.api.foundation.c(this.f12024a, this.b) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.a.e

                        /* renamed from: a  reason: collision with root package name */
                        private final String f12025a;
                        private final List b;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            ((IMsgExternalService.a) obj).a(a.b(this.f12025a), MessageExternalServiceImpl.toConvEntityList(this.b));
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f12025a = r1;
                            this.b = r2;
                        }
                    });
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12024a = str;
                    this.b = list;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onDelete(List list) {
            if (com.android.efix.d.c(new Object[]{list}, this, b, false, 21652).f1422a) {
                return;
            }
            com.xunmeng.pinduoduo.chat.base.b.d.b(this, list);
        }

        AnonymousClass1(String str) {
            this.c = str;
        }
    }

    public static synchronized void a(String str) {
        synchronized (a.class) {
            if (d.containsKey(str) && p.g((Boolean) l.h(d, str))) {
                return;
            }
            l.I(d, str, true);
            PLog.logI("ConversationChange", "ConversationChange#init " + str, "0");
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(str).h(new AnonymousClass1(str));
        }
    }

    public static synchronized void c() {
        synchronized (a.class) {
            d.clear();
        }
    }

    public static int b(String str) {
        int g = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(str);
        if (g == 1) {
            return 0;
        }
        if (g == 6) {
            return 1;
        }
        return -1;
    }
}
