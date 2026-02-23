package com.xunmeng.pinduoduo.chat.chatBiz.conversation.c;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.component.ConversationListComponent;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.FoldingConversation;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.WeakReference;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f10256a;
    private final WeakReference<ConversationListComponent> l;
    private volatile List<Conversation> m;
    private boolean n = true;

    public List<Conversation> b() {
        int i;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f10256a, false, 5100);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_switch_folding_conversation_6560", true) && this.m != null && com.xunmeng.pinduoduo.aop_defensor.l.u(this.m) > 0) {
            boolean equals = TextUtils.equals(com.xunmeng.pinduoduo.arch.config.m.j().y("app_chat_enable_folding_conversation_list", "false"), "true");
            JsonObject jsonObject = null;
            if (!equals) {
                try {
                    jsonObject = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.arch.config.m.j().y("app_chat_folding_conversation_list_config", com.pushsdk.a.d), JsonObject.class);
                } catch (Exception unused) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072Vt", "0");
                }
                equals = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) m.b.a(jsonObject).g(q.f10257a).g(r.f10258a).c(false));
            }
            if (equals) {
                final long b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) m.b.a(jsonObject).g(t.f10260a).g(u.f10261a).c(14)) * 24 * 3600;
                final List<Conversation> k = m.b.i(this.m).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(b) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.v

                    /* renamed from: a  reason: collision with root package name */
                    private final long f10262a;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                    public boolean test(Object obj) {
                        return p.i(this.f10262a, (Conversation) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10262a = b;
                    }
                }).k();
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(k) > 0) {
                    List<Conversation> k2 = m.b.i(this.m).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(k) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.w

                        /* renamed from: a  reason: collision with root package name */
                        private final List f10263a;

                        @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                        public boolean test(Object obj) {
                            return p.h(this.f10263a, (Conversation) obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f10263a = k;
                        }
                    }).k();
                    if (com.xunmeng.pinduoduo.aop_defensor.l.u(k2) == 0) {
                        k2.add(k.remove(0));
                        if (com.xunmeng.pinduoduo.aop_defensor.l.u(k) > 0) {
                            k2.add(k.remove(0));
                        }
                        if (com.xunmeng.pinduoduo.aop_defensor.l.u(k) > 0) {
                            k2.add(k.remove(0));
                        }
                    } else if (com.xunmeng.pinduoduo.aop_defensor.l.u(k2) == 1) {
                        k2.add(k.remove(0));
                        if (com.xunmeng.pinduoduo.aop_defensor.l.u(k) > 0) {
                            k2.add(k.remove(0));
                        }
                    } else if (com.xunmeng.pinduoduo.aop_defensor.l.u(k2) == 2) {
                        k2.add(k.remove(0));
                    }
                    String str = (String) m.b.a(jsonObject).g(x.f10264a).g(y.f10265a).c("两周");
                    FoldingConversation foldingConversation = new FoldingConversation();
                    foldingConversation.setFolded(this.n);
                    if (this.n) {
                        i = Conversation.RemindTypeConstant.type_no_shield;
                    } else {
                        i = Conversation.RemindTypeConstant.type_shield;
                    }
                    foldingConversation.setRemindType(i);
                    foldingConversation.setChildConv(k);
                    foldingConversation.setFoldName(str);
                    k2.add(foldingConversation);
                    if (!this.n) {
                        k2.addAll(k);
                    }
                    return k2;
                }
            }
        }
        return this.m;
    }

    public void c() {
        if (com.android.efix.d.c(new Object[0], this, f10256a, false, 5101).f1422a) {
            return;
        }
        this.n = !this.n;
        ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "FoldingConversationPresenter#clickFoldingConv", new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.z

            /* renamed from: a  reason: collision with root package name */
            private final p f10266a;

            @Override // java.lang.Runnable
            public void run() {
                this.f10266a.e();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10266a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean h(List list, Conversation conversation) {
        if (!(conversation instanceof FoldingConversation) && !list.contains(conversation)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean i(long j, Conversation conversation) {
        if (!(conversation instanceof FoldingConversation) && (com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) - DateUtil.getMills(conversation.getDisplayTime())) / 1000 > j && !conversation.isTop() && TextUtils.isEmpty(conversation.getDraft())) {
            return true;
        }
        return false;
    }

    public p(WeakReference<ConversationListComponent> weakReference) {
        this.l = weakReference;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e() {
        final List<Conversation> b = b();
        final ConversationListComponent conversationListComponent = (ConversationListComponent) m.a.a(this.l).g(aa.f10232a).b();
        if (conversationListComponent != null) {
            ThreadPool.getInstance().uiTask(ThreadBiz.Chat, "FoldingConversationPresenter#clickFoldingConv", new Runnable(conversationListComponent, b) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.s

                /* renamed from: a  reason: collision with root package name */
                private final ConversationListComponent f10259a;
                private final List b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f10259a.showAllConversationView(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10259a = conversationListComponent;
                    this.b = b;
                }
            });
        }
    }

    public void d(List<Conversation> list) {
        this.m = list;
    }
}
