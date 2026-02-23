package com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.ab;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.UserInfo;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.ISDKOpenPoint;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Collection;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ab extends b {
    public static com.android.efix.a i;
    private com.xunmeng.pinduoduo.chat.foundation.a.t r;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.ab$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass2 implements com.xunmeng.pinduoduo.chat.api.foundation.g<List<UserInfo>> {
        public static com.android.efix.a c;
        final /* synthetic */ List d;

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        /* renamed from: f */
        public void a(final List<UserInfo> list) {
            if (!com.android.efix.d.c(new Object[]{list}, this, c, false, 21426).f1422a && list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                m.b.i(this.d).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(list) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.ag

                    /* renamed from: a  reason: collision with root package name */
                    private final List f10061a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        m.b.i(this.f10061a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c((Conversation) obj) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.ai

                            /* renamed from: a  reason: collision with root package name */
                            private final Conversation f10063a;

                            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                            public void accept(Object obj2) {
                                ab.AnonymousClass2.i(this.f10063a, (UserInfo) obj2);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f10063a = r1;
                            }
                        });
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10061a = list;
                    }
                });
                ThreadPool threadPool = ThreadPool.getInstance();
                ThreadBiz threadBiz = ThreadBiz.Chat;
                final List list2 = this.d;
                threadPool.ioTask(threadBiz, "MomentsUserInfoNode#MomentsUserInfoNode", new Runnable(this, list2) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.ah

                    /* renamed from: a  reason: collision with root package name */
                    private final ab.AnonymousClass2 f10062a;
                    private final List b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f10062a.g(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10062a = this;
                        this.b = list2;
                    }
                });
            }
        }

        AnonymousClass2(List list) {
            this.d = list;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void g(List list) {
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.a(ab.this.k).t(list);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void i(Conversation conversation, UserInfo userInfo) {
            if (TextUtils.equals(conversation.getUid(), userInfo.getUid())) {
                conversation.setLogo(userInfo.getAvatar());
                conversation.setNickName(userInfo.getRemarkName());
                com.xunmeng.pinduoduo.aop_defensor.l.I(conversation.getExt(), "app_timeline_display_name_pinyin", userInfo.getPinyin());
            }
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        public void b(String str, Object obj) {
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public void d(Collection<Conversation> collection) {
        if (com.android.efix.d.c(new Object[]{collection}, this, i, false, 21415).f1422a) {
            return;
        }
        final List k = m.b.i(collection).o(ac.f10057a).k();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(k) > 0) {
            ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "MomentsUserInfoNode#MomentsUserInfoNode", new Runnable(this, k) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.ad

                /* renamed from: a  reason: collision with root package name */
                private final ab f10058a;
                private final List b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f10058a.o(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10058a = this;
                    this.b = k;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.b, com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public void h() {
        if (com.android.efix.d.c(new Object[0], this, i, false, 21429).f1422a) {
            return;
        }
        super.h();
        this.l.i(this.r);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(List list) {
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.aa aaVar = (com.xunmeng.pinduoduo.chat.datasdk.sdk.service.aa) m.b.a(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.e(this.k)).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.ae

            /* renamed from: a  reason: collision with root package name */
            private final ab f10059a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f10059a.p((ISDKOpenPoint) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10059a = this;
            }
        }).b();
        if (aaVar != null) {
            aaVar.c(m.b.i(list).n(af.f10060a).k(), new AnonymousClass2(list));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ com.xunmeng.pinduoduo.chat.datasdk.sdk.service.aa p(ISDKOpenPoint iSDKOpenPoint) {
        return iSDKOpenPoint.getUserService(this.k);
    }

    public ab(String str) {
        super(str);
        this.r = new com.xunmeng.pinduoduo.chat.foundation.a.t<Conversation>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.ab.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f10056a;

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void c(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10056a, false, 21423).f1422a) {
                    return;
                }
                ab.this.d(collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void d(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10056a, false, 21441).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.a(this, collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void e(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10056a, false, 21469).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.c(this, collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void f(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10056a, false, 21471).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.d(this, collection);
            }
        };
        this.l.h(this.r);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean q(Conversation conversation) {
        if (!TextUtils.isEmpty(conversation.getNickName()) && !TextUtils.isEmpty(conversation.getLogo()) && !com.xunmeng.pinduoduo.basekit.util.q.f(com.xunmeng.pinduoduo.aop_defensor.l.h(conversation.getExt(), "app_timeline_display_name_pinyin"))) {
            return false;
        }
        return true;
    }
}
