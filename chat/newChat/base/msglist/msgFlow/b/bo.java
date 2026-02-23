package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.b;

import android.arch.lifecycle.ViewModelProviders;
import android.os.Handler;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.b.c;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.MsgFlowComponent;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.b.bo;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgListPage.model.ChatViewModel;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class bo {

    /* renamed from: a  reason: collision with root package name */
    public MsgPageProps f12347a;
    public Handler b = ThreadPool.getInstance().getMainHandler2(ThreadBiz.Chat);
    public MsgFlowComponent c;
    public Conversation d;
    private com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.ab m;
    private a n;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.b.bo$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.chat.foundation.baseComponent.a<Conversation> {
        AnonymousClass1() {
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
        /* renamed from: b */
        public void e(final Conversation conversation) {
            if (conversation == null) {
                return;
            }
            bo.this.d = conversation;
            bo.this.b.postDelayed(new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.b.bv

                /* renamed from: a  reason: collision with root package name */
                private final bo.AnonymousClass1 f12355a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f12355a.h();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12355a = this;
                }
            }, 200L);
            m.b.a(bo.this.f12347a).g(bw.f12356a).g(bx.f12357a).g(by.f12358a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(conversation) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.b.bz

                /* renamed from: a  reason: collision with root package name */
                private final Conversation f12359a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    bo.AnonymousClass1.c(this.f12359a, (ChatViewModel) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12359a = conversation;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void h() {
            if (bo.this.c != null) {
                bo.this.c.conversationChange(bo.this.d);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void c(Conversation conversation, ChatViewModel chatViewModel) {
            chatViewModel.c(conversation);
            chatViewModel.d(conversation.getAllUnreadCount());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ ChatViewModel f(FragmentActivity fragmentActivity) {
            return (ChatViewModel) ViewModelProviders.of(fragmentActivity).get(ChatViewModel.class);
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
        public void d(String str, Object obj) {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class a implements c.a<Conversation> {
        private com.xunmeng.pinduoduo.arch.foundation.a.a<Conversation> b;

        public a(com.xunmeng.pinduoduo.arch.foundation.a.a<Conversation> aVar) {
            this.b = aVar;
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onAdd(List<Conversation> list) {
            if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    Conversation conversation = (Conversation) V.next();
                    if (!TextUtils.isEmpty(conversation.getUid()) && com.xunmeng.pinduoduo.aop_defensor.l.R(conversation.getUid(), bo.this.f12347a.uid)) {
                        bo.this.d = conversation;
                        this.b.a(bo.this.d);
                        return;
                    }
                }
            }
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onChange(List<Conversation> list) {
            if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    Conversation conversation = (Conversation) V.next();
                    if (!TextUtils.isEmpty(conversation.getUid()) && bo.this.d != null && com.xunmeng.pinduoduo.aop_defensor.l.R(conversation.getUid(), bo.this.d.getUid())) {
                        bo boVar = bo.this;
                        if (boVar.g(conversation, boVar.d)) {
                            bo.this.d = conversation;
                            this.b.a(bo.this.d);
                            return;
                        }
                    }
                }
            }
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onDelete(List<Conversation> list) {
        }
    }

    private boolean s(Conversation conversation, Conversation conversation2) {
        if (conversation2 == null || conversation == null) {
            return true;
        }
        return !TextUtils.equals((String) com.xunmeng.pinduoduo.aop_defensor.l.h(conversation2.getExt(), "last_Opposite_Read_MsgId"), (String) com.xunmeng.pinduoduo.aop_defensor.l.h(conversation.getExt(), "last_Opposite_Read_MsgId"));
    }

    private void o(com.xunmeng.pinduoduo.arch.foundation.a.a<Conversation> aVar) {
        this.n = new a(aVar);
        com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.f12347a.identifier).h(this.n);
    }

    public void e() {
        if (this.n != null) {
            com.xunmeng.pinduoduo.chat.unifylayer.dcenter.a.a().c(this.f12347a.identifier).i(this.n);
        }
    }

    public void f() {
        this.m.d(this.f12347a.uid, new AnonymousClass1());
        o(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.b.bp
            private final bo b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.h((Conversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(final Conversation conversation) {
        this.b.post(new Runnable(this, conversation) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.b.bq

            /* renamed from: a  reason: collision with root package name */
            private final bo f12350a;
            private final Conversation b;

            @Override // java.lang.Runnable
            public void run() {
                this.f12350a.l(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12350a = this;
                this.b = conversation;
            }
        });
        m.b.a(this.f12347a).g(br.f12351a).g(bs.f12352a).g(bt.f12353a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(conversation) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.b.bu

            /* renamed from: a  reason: collision with root package name */
            private final Conversation f12354a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((ChatViewModel) obj).c(this.f12354a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12354a = conversation;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(Conversation conversation) {
        MsgFlowComponent msgFlowComponent = this.c;
        if (msgFlowComponent != null) {
            msgFlowComponent.conversationChange(conversation);
        }
    }

    public bo(MsgFlowComponent msgFlowComponent, com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model.ab abVar, MsgPageProps msgPageProps) {
        this.f12347a = msgPageProps;
        this.c = msgFlowComponent;
        this.m = abVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ChatViewModel j(FragmentActivity fragmentActivity) {
        return (ChatViewModel) ViewModelProviders.of(fragmentActivity).get(ChatViewModel.class);
    }

    private boolean p(Conversation conversation, Conversation conversation2) {
        if (!TextUtils.isEmpty(conversation.getNickName()) && !com.xunmeng.pinduoduo.aop_defensor.l.R(conversation.getNickName(), conversation2.getNickName())) {
            return true;
        }
        return false;
    }

    private boolean q(Conversation conversation, Conversation conversation2) {
        if (!TextUtils.isEmpty(conversation.getLogo()) && !com.xunmeng.pinduoduo.aop_defensor.l.R(conversation.getLogo(), conversation2.getLogo())) {
            return true;
        }
        return false;
    }

    private boolean r(Conversation conversation, Conversation conversation2) {
        return s(conversation, conversation2);
    }

    public boolean g(Conversation conversation, Conversation conversation2) {
        if (!p(conversation, conversation2) && !q(conversation, conversation2) && !r(conversation, conversation2)) {
            return false;
        }
        return true;
    }
}
