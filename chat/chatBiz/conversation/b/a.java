package com.xunmeng.pinduoduo.chat.chatBiz.conversation.b;

import android.text.TextUtils;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.newChat.daren.IDarenService;
import com.xunmeng.pinduoduo.chat.service.live.f;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.subconv.DarenConversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.MConversation;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f10052a;
    private com.xunmeng.pinduoduo.chat.foundation.a.b<Conversation> i;
    private com.xunmeng.pinduoduo.chat.foundation.a.t<Conversation> j;
    private int k = 0;
    private int l = 0;
    private String h = com.aimi.android.common.auth.b.g();

    private void m(final List<Conversation> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f10052a, false, 21375).f1422a) {
            return;
        }
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "ChatLiveInfoNode#fetchMallLiveInfo", new Runnable(this, list) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.b

                /* renamed from: a  reason: collision with root package name */
                private final a f10111a;
                private final List b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f10111a.e(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10111a = this;
                    this.b = list;
                }
            });
        } else {
            com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("ChatLiveInfoNode", "ops, conversation list is empty");
        }
    }

    public void b() {
        if (com.android.efix.d.c(new Object[0], this, f10052a, false, 21346).f1422a) {
            return;
        }
        this.i.i(this.j);
    }

    public void c() {
        if (com.android.efix.d.c(new Object[0], this, f10052a, false, 21359).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("ChatLiveInfoNode", "clear cache index");
        this.k = 0;
        this.l = 0;
    }

    public void d(List<Integer> list) {
        ArrayList arrayList;
        int u;
        boolean z;
        if (com.android.efix.d.c(new Object[]{list}, this, f10052a, false, 21372).f1422a || com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)) > (u = com.xunmeng.pinduoduo.aop_defensor.l.u((arrayList = new ArrayList(this.i.f()))))) {
            return;
        }
        int max = Math.max(0, com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)) - 100);
        int min = Math.min(u, max + CommandConfig.VIDEO_DUMP);
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.b("ChatLiveInfoNode", "tf: %d, tl: %d, mFirst: %d, mLast: %d", Integer.valueOf(max), Integer.valueOf(min), Integer.valueOf(this.k), Integer.valueOf(this.l));
        int i = this.k;
        if (i == 0 && this.l == 0) {
            this.k = max;
            this.l = min;
        } else if (max < i) {
            this.k = max;
            min = i;
        } else {
            int i2 = this.l;
            if (min > i2) {
                this.l = min;
                max = i2;
            } else {
                z = true;
                if (z && min - max >= 1) {
                    LinkedList linkedList = new LinkedList();
                    for (int i3 = max; i3 < min; i3++) {
                        Conversation conversation = (Conversation) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, i3);
                        if ((conversation instanceof MConversation) || (conversation instanceof DarenConversation)) {
                            linkedList.add(conversation);
                        }
                    }
                    m(linkedList);
                    ((IDarenService) Router.build("chat_daren_inner_service").getModuleService(IDarenService.class)).refreshDarenInfo(linkedList);
                    com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.b("ChatLiveInfoNode", "first: %d, last: %d", Integer.valueOf(max), Integer.valueOf(min));
                    return;
                }
            }
        }
        z = false;
        if (z) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(List list) {
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("ChatLiveInfoNode", "enter fetchMallLiveInfo, userId" + this.h);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            ArrayList arrayList = new ArrayList(com.xunmeng.pinduoduo.aop_defensor.l.u(list));
            arrayList.addAll(list);
            final ArrayList arrayList2 = new ArrayList();
            final ArrayList arrayList3 = new ArrayList();
            m.b.i(arrayList).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, arrayList2, arrayList3) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.c

                /* renamed from: a  reason: collision with root package name */
                private final a f10112a;
                private final List b;
                private final List c;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f10112a.g(this.b, this.c, (Conversation) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10112a = this;
                    this.b = arrayList2;
                    this.c = arrayList3;
                }
            });
            f.a aVar = new f.a(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.d
                private final a b;

                @Override // com.xunmeng.pinduoduo.chat.service.live.f.a
                public void a(List list2) {
                    this.b.f(list2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            };
            com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.b("ChatLiveInfoNode", "fetchMallLiveInfo mallIds: %s, uids: %s", arrayList2, arrayList3);
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList2) == 0 && com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList3) == 0) {
                return;
            }
            com.xunmeng.pinduoduo.chat.service.live.f.b().c(arrayList2, arrayList3, aVar);
            return;
        }
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("ChatLiveInfoNode", "fetchMallLiveInfo, ops conversation list size is 0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(List list) {
        com.xunmeng.pinduoduo.chat.foundation.a.b<Conversation> bVar = this.i;
        bVar.b(bVar.f());
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("ChatLiveInfoNode", "fetchLiveInfo onGetLiveInfoList");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(List list, List list2, Conversation conversation) {
        if (conversation instanceof MConversation) {
            String mallId = ((MConversation) conversation).getMallId(this.h);
            if (!TextUtils.isEmpty(mallId)) {
                list.add(mallId);
            }
        } else if (conversation instanceof DarenConversation) {
            list2.add(conversation.getUid());
        }
    }

    public a(com.xunmeng.pinduoduo.chat.foundation.a.b<Conversation> bVar) {
        this.i = bVar;
        com.xunmeng.pinduoduo.chat.foundation.a.t<Conversation> tVar = new com.xunmeng.pinduoduo.chat.foundation.a.t<Conversation>() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f10053a;

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void c(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10053a, false, 21344).f1422a) {
                    return;
                }
                a.this.c();
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void d(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10053a, false, 21363).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.a(this, collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void e(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10053a, false, 21390).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.c(this, collection);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.a.t
            public void f(Collection<Conversation> collection) {
                if (com.android.efix.d.c(new Object[]{collection}, this, f10053a, false, 21392).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.chat.foundation.a.u.d(this, collection);
            }
        };
        this.j = tVar;
        this.i.h(tVar);
    }
}
