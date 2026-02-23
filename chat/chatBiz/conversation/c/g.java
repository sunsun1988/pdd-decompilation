package com.xunmeng.pinduoduo.chat.chatBiz.conversation.c;

import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.chat.base.lego.aq;
import com.xunmeng.pinduoduo.chat.base.lego.av;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.ConvPageProps;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.component.ConversationListComponent;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.report.SyncTSRecord;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.FoldingConversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.MConversation;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g implements com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.f {
    public static com.android.efix.a f;
    private boolean A = true;
    private Comparator<Conversation> B = com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.p.e();
    private ConversationListComponent u;
    private WeakReference<ConversationListComponent> v;
    private final ConvPageProps w;
    private final com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.m x;
    private final com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.f y;
    private final p z;

    private void C() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 21513).f1422a) {
            return;
        }
        this.y.b();
    }

    private void D() {
        if (!com.android.efix.d.c(new Object[0], this, f, false, 21523).f1422a && this.w.isLogin()) {
            this.x.d();
        }
    }

    private void E(List<Integer> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, f, false, 21525).f1422a && this.w.isLogin()) {
            this.x.e(list);
        }
    }

    private void F() {
        if (!com.android.efix.d.c(new Object[0], this, f, false, 21528).f1422a && com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_invoke_recommend_5910", true)) {
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Chat, "ConversationListPresenter#requestGoodsRecommend", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.l

                /* renamed from: a  reason: collision with root package name */
                private final g f10252a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f10252a.r();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10252a = this;
                }
            }, 2000L);
        }
    }

    private void G() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 21529).f1422a) {
            return;
        }
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Chat, "ConversationListPresenter#doWhenConversationLoad", m.f10253a, 100L);
    }

    private void H(Message0 message0) {
        if (com.android.efix.d.c(new Object[]{message0}, this, f, false, 21538).f1422a || message0 == null) {
            return;
        }
        final String optString = message0.payload.optString("mall_id");
        if (TextUtils.isEmpty(optString) || !com.xunmeng.pinduoduo.apollo.a.l().s(ImString.getString((int) R.string.ab_chat_auto_delete_conversation_4580), true)) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "ConversationListPresenter#deleteConversationByMallId", new Runnable() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.g.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f10248a;

            @Override // java.lang.Runnable
            public void run() {
                if (com.android.efix.d.c(new Object[0], this, f10248a, false, 21487).f1422a) {
                    return;
                }
                String a2 = com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.a(optString, com.aimi.android.common.auth.b.g());
                String i = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().f(2).i();
                MConversation mConversation = new MConversation();
                mConversation.setUid(a2);
                if (com.xunmeng.pinduoduo.chat.mallsdk.i.a(i).c().q(mConversation)) {
                    com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.b("ConversationListPresenter", "deleteConversationByMallId, mallId: %s", optString);
                    HashMap hashMap = new HashMap(2);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mall_id", optString);
                    com.xunmeng.pinduoduo.common.track.a.a().c(NewBaseApplication.getContext()).e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30007")).g(hashMap).d(11).f("conversation_delete").l();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public void t(com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e<String> eVar) {
        ConversationListComponent p;
        if (!com.android.efix.d.c(new Object[]{eVar}, this, f, false, 21539).f1422a && (p = p()) != null) {
            p.showHeadBanner(eVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.f
    public void a(Collection<Conversation> collection) {
        if (com.android.efix.d.c(new Object[]{collection}, this, f, false, 21511).f1422a) {
            return;
        }
        final ArrayList arrayList = new ArrayList(collection);
        if (com.xunmeng.pinduoduo.chat.foundation.utils.z.z()) {
            Collections.sort(arrayList, this.B);
        }
        this.z.d(arrayList);
        final List<Conversation> b = this.z.b();
        Runnable runnable = new Runnable(this, arrayList, b) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.j

            /* renamed from: a  reason: collision with root package name */
            private final g f10251a;
            private final List b;
            private final List c;

            @Override // java.lang.Runnable
            public void run() {
                this.f10251a.s(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10251a = this;
                this.b = arrayList;
                this.c = b;
            }
        };
        if (ThreadPool.isMainThread() && com.xunmeng.pinduoduo.chat.foundation.utils.z.A()) {
            runnable.run();
        } else {
            ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "ConversationListPresenter#convUiTask", k.a(runnable));
        }
        G();
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.f
    public void b(int i, Object obj) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), obj}, this, f, false, 21505).f1422a || !(obj instanceof Conversation)) {
            return;
        }
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.b("ConversationListPresenter", "remove conversation:%s At Position:%s", com.xunmeng.pinduoduo.chat.api.foundation.f.e(obj), Integer.valueOf(i));
        Conversation conversation = (Conversation) obj;
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.i.a(this.w.getFragment(), conversation);
        NewEventTrackerUtils.with(this.w.getFragment()).pageElSn(5304622).append(com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.r.c(conversation)).click().track();
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.f
    public void c(Conversation conversation, boolean z) {
        int i;
        if (com.android.efix.d.c(new Object[]{conversation, new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 21506).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.b("ConversationListPresenter", "markReadUnread conversation:%s ", com.xunmeng.pinduoduo.chat.api.foundation.f.e(conversation));
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.z.a(conversation, z);
        if (z) {
            i = 5304624;
        } else {
            i = 5304625;
        }
        NewEventTrackerUtils.with(this.w.getFragment()).pageElSn(i).append(com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.r.c(conversation)).click().track();
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.f
    public void d(Conversation conversation, boolean z) {
        int i;
        if (com.android.efix.d.c(new Object[]{conversation, new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 21507).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.b("ConversationListPresenter", "markConversationTop conversation:%s ", com.xunmeng.pinduoduo.chat.api.foundation.f.e(conversation));
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.x.a(conversation, z);
        if (z) {
            i = 5304623;
        } else {
            i = 5304865;
        }
        NewEventTrackerUtils.with(this.w.getFragment()).pageElSn(i).append(com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.r.c(conversation)).click().track();
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.f
    public void e(View view, Object obj) {
        if (com.android.efix.d.c(new Object[]{view, obj}, this, f, false, 21510).f1422a || !(obj instanceof Conversation)) {
            return;
        }
        if (obj instanceof FoldingConversation) {
            this.z.c();
        } else {
            com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.h.a(view, (Conversation) obj);
        }
    }

    public void g() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 21475).f1422a) {
            return;
        }
        if (this.A) {
            o(true);
        }
        if (!this.A && this.w.isLogin()) {
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Chat, "ConversationListPresenter#onStart", new Runnable() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.g.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f10246a;

                @Override // java.lang.Runnable
                public void run() {
                    if (com.android.efix.d.c(new Object[0], this, f10246a, false, 21479).f1422a) {
                        return;
                    }
                    g.this.o(false);
                }
            }, 1000L);
        }
        this.A = false;
    }

    public void h() {
        if (!com.android.efix.d.c(new Object[0], this, f, false, 21478).f1422a && com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_chat_add_init_task_5370", true)) {
            ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "ConversationListPresenter#onResume", i.f10250a);
        }
    }

    public void i() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 21480).f1422a) {
            return;
        }
        this.x.b();
    }

    public void j(Message0 message0) {
        char c = 0;
        if (com.android.efix.d.c(new Object[]{message0}, this, f, false, 21490).f1422a) {
            return;
        }
        String str = message0.name;
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("ConversationListPresenter", "onReceive " + str);
        if (((com.xunmeng.pinduoduo.aop_defensor.l.i(str) == 662690783 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "delete_invalid_conversation")) ? (char) 65535 : (char) 65535) == 0) {
            H(message0);
        }
    }

    public void k() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 21496).f1422a) {
            return;
        }
        D();
    }

    public void l() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 21497).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.d.b.c();
        o(false);
        D();
        if (!com.xunmeng.pinduoduo.chat.sync.b.c.a("key_chat_sync", "conv_pull_refresh")) {
            com.xunmeng.pinduoduo.chat.sync.messagesynchandler.a.b().f(new SyncTSRecord("scene_refresh_convlist", com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.report.a.i()));
        }
    }

    public boolean m(Event event) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{event}, this, f, false, 21498);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (event == null) {
            return false;
        }
        if (TextUtils.equals(event.name, "refresh_header_banner")) {
            C();
            return true;
        } else if (!TextUtils.equals(event.name, "list_check_fetch_live")) {
            return false;
        } else {
            E((List) event.object);
            return true;
        }
    }

    public void n() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 21504).f1422a) {
            return;
        }
        ((aq) com.xunmeng.pinduoduo.chat.api.foundation.o.a(aq.class)).a();
        av.b().c();
        com.xunmeng.pinduoduo.chat.base.legoBuiltIn.a.b().c();
    }

    public void o(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f, false, 21512).f1422a) {
            return;
        }
        if (z) {
            a(new ArrayList());
        }
        if (com.aimi.android.common.auth.b.K()) {
            C();
            this.x.c(z);
        }
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Chat, "ConversationListPresenter#refresh", new Runnable() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.g.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f10247a;

            @Override // java.lang.Runnable
            public void run() {
                if (com.android.efix.d.c(new Object[0], this, f10247a, false, 21481).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.api.foundation.m.a(g.this.p(), o.f10255a);
            }
        }, 500L);
        F();
    }

    public ConversationListComponent p() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 21543);
        if (c.f1422a) {
            return (ConversationListComponent) c.b;
        }
        ConversationListComponent conversationListComponent = this.u;
        if (conversationListComponent != null) {
            return conversationListComponent;
        }
        WeakReference<ConversationListComponent> weakReference = this.v;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public g(ConversationListComponent conversationListComponent, ConvPageProps convPageProps) {
        if (com.xunmeng.pinduoduo.chat.foundation.utils.z.u()) {
            this.v = new WeakReference<>(conversationListComponent);
        } else {
            this.u = conversationListComponent;
        }
        this.w = convPageProps;
        this.z = new p(this.v);
        this.x = new com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.m(convPageProps, this);
        this.y = new com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.f(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.h

            /* renamed from: a  reason: collision with root package name */
            private final g f10249a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10249a.t((com.xunmeng.pinduoduo.chat.chatBiz.conversation.bean.e) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10249a = this;
            }
        });
        if (!convPageProps.isLogin()) {
            com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.p.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r() {
        ConversationListComponent p = p();
        if (p != null && com.xunmeng.pinduoduo.aop_defensor.l.u(p.getUIConversationList()) == 0) {
            G();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(List list, List list2) {
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.b.i(list);
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.b("ConversationListPresenter", "ConversationSize %s", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(list2)));
        ConversationListComponent p = p();
        if (p != null) {
            p.showAllConversationView(list2);
        }
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.b.j(list);
    }
}
