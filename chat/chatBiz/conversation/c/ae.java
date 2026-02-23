package com.xunmeng.pinduoduo.chat.chatBiz.conversation.c;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import com.xunmeng.pinduoduo.app_badge.enitity.BadgeResult;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ae {

    /* renamed from: a  reason: collision with root package name */
    public a f10236a;
    RecyclerView.n b;
    public com.xunmeng.pinduoduo.app_badge.c c = new com.xunmeng.pinduoduo.app_badge.c(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.af
        private final ae b;

        @Override // com.xunmeng.pinduoduo.app_badge.c
        public void a(BadgeResult badgeResult) {
            this.b.f(badgeResult);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.b = this;
        }
    };

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void a();
    }

    private int n(List<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e> list, int i) {
        for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(list) && i2 < i; i2++) {
            if ((((com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i2)).b() instanceof Conversation) && k((Conversation) ((com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i2)).b())) {
                return i2;
            }
        }
        return -1;
    }

    private boolean u(int i, List<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e> list) {
        return i >= 0 && i <= com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1;
    }

    private void l() {
        a aVar = this.f10236a;
        if (aVar != null) {
            aVar.a();
        }
    }

    private int o(List<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e> list, int i) {
        while (true) {
            i++;
            if (i < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                if ((((com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).b() instanceof Conversation) && k((Conversation) ((com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).b())) {
                    return i;
                }
            } else {
                return -1;
            }
        }
    }

    public void d(RecyclerView recyclerView, RecyclerView.LayoutManager layoutManager, List<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e> list, int i, int i2) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0 && layoutManager != null) {
            if (u(i, list) && u(i2, list)) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(r(list)) == 0) {
                    l();
                    return;
                } else if (!s(list)) {
                    l();
                    ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "ScrollPresenter#observe", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.ak

                        /* renamed from: a  reason: collision with root package name */
                        private final ae f10241a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f10241a.g();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f10241a = this;
                        }
                    });
                    return;
                } else if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_conv_double_click_5460", false)) {
                    l();
                    return;
                } else {
                    q(recyclerView, layoutManager, list, i, i2);
                    return;
                }
            }
            l();
            return;
        }
        l();
    }

    public void e() {
        com.xunmeng.pinduoduo.app_badge.a.h(this.c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(BadgeResult badgeResult) {
        if (badgeResult != null && badgeResult.count > 0) {
            com.xunmeng.pinduoduo.chat.api.foundation.t.a(90465, 79, 1);
        }
        e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(int i, RecyclerView.LayoutManager layoutManager) {
        this.b.u(i);
        layoutManager.startSmoothScroll(this.b);
    }

    public ae(Context context) {
        this.b = new android.support.v7.widget.aa(context) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.ae.1
            @Override // android.support.v7.widget.aa
            protected int n() {
                return -1;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Conversation h(com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e eVar) {
        return (Conversation) eVar.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean i(com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e eVar) {
        return eVar.b() instanceof Conversation;
    }

    private void m(RecyclerView recyclerView, final RecyclerView.LayoutManager layoutManager, final int i, int i2) {
        int i3;
        if (Math.abs(i2) > 18) {
            if (i2 > 0) {
                i3 = i - 18;
            } else {
                i3 = i + 18;
            }
            recyclerView.scrollToPosition(i3);
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("ScrollPresenter#scrollToRecyclerViewTarget", new Runnable(this, i, layoutManager) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.ag

                /* renamed from: a  reason: collision with root package name */
                private final ae f10237a;
                private final int b;
                private final RecyclerView.LayoutManager c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f10237a.j(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10237a = this;
                    this.b = i;
                    this.c = layoutManager;
                }
            }, 0L);
            return;
        }
        this.b.u(i);
        layoutManager.startSmoothScroll(this.b);
    }

    private boolean p(List<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e> list, int i) {
        boolean z;
        if ((((com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e) com.xunmeng.pinduoduo.aop_defensor.l.y(list, com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1)).b() instanceof Conversation) && k((Conversation) ((com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e) com.xunmeng.pinduoduo.aop_defensor.l.y(list, com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1)).b())) {
            z = true;
        } else {
            z = false;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 2 <= i && !z) {
            return true;
        }
        return false;
    }

    private void q(RecyclerView recyclerView, RecyclerView.LayoutManager layoutManager, List<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e> list, int i, int i2) {
        boolean p = p(list, i2);
        int o = o(list, i);
        if (!p && o != -1) {
            m(recyclerView, layoutManager, o, o - i);
            return;
        }
        int n = n(list, i);
        if (n != -1) {
            m(recyclerView, layoutManager, n, n - i);
        } else {
            l();
        }
    }

    private List<Conversation> r(List<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e> list) {
        return m.b.i(list).o(ah.f10238a).n(ai.f10239a).k();
    }

    private boolean s(List<com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e> list) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(m.b.i(r(list)).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.aj

            /* renamed from: a  reason: collision with root package name */
            private final ae f10240a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return this.f10240a.k((Conversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10240a = this;
            }
        }).k()) > 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public boolean k(Conversation conversation) {
        if (conversation.getRemindType() == 0 && conversation.getAllUnreadCount() > 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g() {
        com.xunmeng.pinduoduo.app_badge.a.i(com.xunmeng.pinduoduo.chat.newChat.base.msglist.header.a.a.d.b(), null, this.c);
    }
}
