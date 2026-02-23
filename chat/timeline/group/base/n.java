package com.xunmeng.pinduoduo.chat.timeline.group.base;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.timeline.group.a.a;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    public MomentsBaseSettingFragment f12958a;
    private a.C0562a g;

    public void c(final boolean z, final com.xunmeng.pinduoduo.chat.foundation.baseComponent.a<Boolean> aVar) {
        this.f12958a.n();
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.a(this.g.c).v(this.g.b, z, new com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean>() { // from class: com.xunmeng.pinduoduo.chat.timeline.group.base.n.1
            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            public void b(String str, Object obj) {
                n.this.f12958a.o();
                if (!com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.e.c(str)) {
                    com.xunmeng.pinduoduo.chat.timeline.group.a.a.a(n.this.f12958a.getActivity());
                }
                com.xunmeng.pinduoduo.chat.foundation.baseComponent.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.e(Boolean.valueOf(!z));
                }
            }

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            /* renamed from: f */
            public void a(Boolean bool) {
                com.xunmeng.pinduoduo.chat.foundation.baseComponent.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.e(Boolean.valueOf(z));
                }
                n.this.f12958a.o();
            }
        });
    }

    public void d(final boolean z, final com.xunmeng.pinduoduo.chat.foundation.baseComponent.a<Boolean> aVar) {
        this.f12958a.n();
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.c.a(this.g.c).w(this.g.b, z, new com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean>() { // from class: com.xunmeng.pinduoduo.chat.timeline.group.base.n.2
            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            public void b(String str, Object obj) {
                n.this.f12958a.o();
                if (!com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.e.c(str)) {
                    com.xunmeng.pinduoduo.chat.timeline.group.a.a.a(n.this.f12958a.getActivity());
                }
                com.xunmeng.pinduoduo.chat.foundation.baseComponent.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.e(Boolean.valueOf(!z));
                }
            }

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            /* renamed from: f */
            public void a(Boolean bool) {
                com.xunmeng.pinduoduo.chat.foundation.baseComponent.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.e(Boolean.valueOf(z));
                }
                n.this.f12958a.o();
            }
        });
    }

    public n(MomentsBaseSettingFragment momentsBaseSettingFragment, a.C0562a c0562a) {
        this.f12958a = momentsBaseSettingFragment;
        this.g = c0562a;
    }

    private void h() {
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "MomentsBaseSettingPresenter#initSwitch", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.timeline.group.base.o

            /* renamed from: a  reason: collision with root package name */
            private final n f12959a;

            @Override // java.lang.Runnable
            public void run() {
                this.f12959a.e();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12959a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e() {
        final Conversation l = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.g.c).l(this.g.b);
        if (l != null) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("MomentsBaseSettingPresenter#initSwitch2", new Runnable(this, l) { // from class: com.xunmeng.pinduoduo.chat.timeline.group.base.p

                /* renamed from: a  reason: collision with root package name */
                private final n f12960a;
                private final Conversation b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f12960a.f(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12960a = this;
                    this.b = l;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(Conversation conversation) {
        if (conversation.getRemindType() == Conversation.RemindTypeConstant.type_shield) {
            this.f12958a.i(true);
        } else {
            this.f12958a.i(false);
        }
        this.f12958a.j(conversation.isTop());
    }

    public void b() {
        h();
    }
}
