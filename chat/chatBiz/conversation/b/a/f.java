package com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.f;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.UserInfo;
import com.xunmeng.pinduoduo.chat.newChat.maicai.IMaicaiService;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.util.Collection;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f extends b {
    public static com.android.efix.a i;
    private com.xunmeng.pinduoduo.chat.foundation.a.t q;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.f$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass2 implements com.xunmeng.pinduoduo.chat.api.foundation.g<List<UserInfo>> {
        public static com.android.efix.a c;
        final /* synthetic */ List d;

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        /* renamed from: f */
        public void a(final List<UserInfo> list) {
            if (!com.android.efix.d.c(new Object[]{list}, this, c, false, 21394).f1422a && list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                m.b.i(this.d).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(list) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.j

                    /* renamed from: a  reason: collision with root package name */
                    private final List f10082a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        m.b.i(this.f10082a).m(new com.xunmeng.pinduoduo.chat.api.foundation.c((Conversation) obj) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.l

                            /* renamed from: a  reason: collision with root package name */
                            private final Conversation f10084a;

                            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                            public void accept(Object obj2) {
                                f.AnonymousClass2.i(this.f10084a, (UserInfo) obj2);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f10084a = r1;
                            }
                        });
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10082a = list;
                    }
                });
                ThreadPool threadPool = ThreadPool.getInstance();
                ThreadBiz threadBiz = ThreadBiz.Chat;
                final List list2 = this.d;
                threadPool.ioTask(threadBiz, "MaiCaiUserInfoNode#fillUserInfo2", new Runnable(this, list2) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.k

                    /* renamed from: a  reason: collision with root package name */
                    private final f.AnonymousClass2 f10083a;
                    private final List b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f10083a.g(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10083a = this;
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
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.a(f.this.k).t(list);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void i(Conversation conversation, UserInfo userInfo) {
            if (TextUtils.equals(conversation.getUid(), userInfo.getUid())) {
                conversation.setLogo(userInfo.getAvatar());
                conversation.setNickName(userInfo.getRemarkName());
            }
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        public void b(String str, Object obj) {
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public void d(Collection<Conversation> collection) {
        if (com.android.efix.d.c(new Object[]{collection}, this, i, false, 21389).f1422a) {
            return;
        }
        final List k = m.b.i(collection).o(g.f10079a).k();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(k) > 0) {
            ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "MaiCaiUserInfoNode#fillUserInfo", new Runnable(this, k) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.h

                /* renamed from: a  reason: collision with root package name */
                private final f f10080a;
                private final List b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f10080a.o(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10080a = this;
                    this.b = k;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.b, com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d
    public void h() {
        if (com.android.efix.d.c(new Object[0], this, i, false, 21393).f1422a) {
            return;
        }
        super.h();
        this.l.i(this.q);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(List list) {
        IMaicaiService iMaicaiService = (IMaicaiService) Router.build("chat_maicai_inner_service").getModuleService(IMaicaiService.class);
        if (iMaicaiService != null) {
            iMaicaiService.getUserInfoFromRemote(this.k, m.b.i(list).n(i.f10081a).k(), new AnonymousClass2(list));
        }
    }

    public f(String str) {
        super(str);
        this.q = new com.xunmeng.pinduoduo.chat.foundation.a.t<Conversation>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.f.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f10078a;

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void c(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10078a, false, 21391).f1422a) {
                    return;
                }
                f.this.d(collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void d(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10078a, false, 21408).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.a(this, collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void e(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10078a, false, 21407).f1422a) {
                    return;
                }
                f.this.d(collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void f(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10078a, false, 21424).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.d(this, collection);
            }
        };
        this.l.h(this.q);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean p(Conversation conversation) {
        if (!TextUtils.isEmpty(conversation.getNickName()) && !TextUtils.isEmpty(conversation.getLogo())) {
            return false;
        }
        return true;
    }
}
