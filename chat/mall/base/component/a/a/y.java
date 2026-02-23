package com.xunmeng.pinduoduo.chat.mall.base.component.a.a;

import android.arch.lifecycle.ViewModelProviders;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.b.c;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.model.MallChatViewModel;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class y {
    private MsgPageProps k;
    private com.xunmeng.pinduoduo.deprecated.chat.b l;
    private Conversation m;
    private a n;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class a implements c.a<Conversation> {
        public a() {
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onAdd(List<Conversation> list) {
            y.this.b(list);
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onChange(List<Conversation> list) {
            y.this.b(list);
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onDelete(List<Conversation> list) {
            com.xunmeng.pinduoduo.chat.base.b.d.b(this, list);
        }
    }

    private boolean o(Conversation conversation, Conversation conversation2) {
        if (conversation2 == null || conversation == null) {
            return true;
        }
        return !TextUtils.equals((String) com.xunmeng.pinduoduo.aop_defensor.l.h(conversation2.getExt(), "last_Opposite_Read_MsgId"), (String) com.xunmeng.pinduoduo.aop_defensor.l.h(conversation.getExt(), "last_Opposite_Read_MsgId"));
    }

    public void b(List<Conversation> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                final Conversation conversation = (Conversation) V.next();
                if (TextUtils.equals(conversation.getUid(), this.k.uid)) {
                    m.b.a(this.k.fragment).g(aa.f11509a).g(ab.f11510a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(conversation) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.a.a.ac

                        /* renamed from: a  reason: collision with root package name */
                        private final Conversation f11511a;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            ((MallChatViewModel) obj).f(this.f11511a);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f11511a = conversation;
                        }
                    });
                    if (o(conversation, this.m)) {
                        this.l.ak(Event.obtain("msg_flow_notify_dataset_changed", null));
                        com.xunmeng.pinduoduo.chat.mall.mall.component.aa.a().c(this.k.mallExtInfo.mallId);
                    }
                    this.m = conversation;
                }
            }
        }
    }

    public void c() {
        if (this.n != null) {
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.k.identifier).i(this.n);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g() {
        this.l.ak(Event.obtain("msg_flow_notify_dataset_changed", null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h() {
        this.l.ak(Event.obtain("msg_flow_notify_dataset_changed", null));
    }

    public y(MsgPageProps msgPageProps, com.xunmeng.pinduoduo.deprecated.chat.b bVar) {
        this.k = msgPageProps;
        this.l = bVar;
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_enter_chat_get_mall_conversation_5860", true)) {
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ MallChatViewModel e(FragmentActivity fragmentActivity) {
        return (MallChatViewModel) ViewModelProviders.of(fragmentActivity).get(MallChatViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ MallChatViewModel j(FragmentActivity fragmentActivity) {
        return (MallChatViewModel) ViewModelProviders.of(fragmentActivity).get(MallChatViewModel.class);
    }

    public void a() {
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "MallConversationPresenter#conversationChangeListener", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.a.a.z

            /* renamed from: a  reason: collision with root package name */
            private final y f11543a;

            @Override // java.lang.Runnable
            public void run() {
                this.f11543a.f();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11543a = this;
            }
        });
        this.n = new a();
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.k.identifier).h(this.n);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f() {
        final Conversation l = com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.k.identifier).l(this.k.uid);
        if (l == null) {
            return;
        }
        this.m = l;
        m.b.a(this.k.fragment).g(ad.f11512a).g(ae.f11513a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(l) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.a.a.af

            /* renamed from: a  reason: collision with root package name */
            private final Conversation f11514a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((MallChatViewModel) obj).f(this.f11514a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11514a = l;
            }
        });
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_refresh_unread_6020", true)) {
            ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "MallConversationPresenter#conversationChangeListener", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.a.a.ag

                /* renamed from: a  reason: collision with root package name */
                private final y f11515a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f11515a.h();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11515a = this;
                }
            });
        } else {
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Chat, "MallConversationPresenter#conversationChangeListener", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.mall.base.component.a.a.ah

                /* renamed from: a  reason: collision with root package name */
                private final y f11516a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f11516a.g();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11516a = this;
                }
            }, 50L);
        }
    }
}
