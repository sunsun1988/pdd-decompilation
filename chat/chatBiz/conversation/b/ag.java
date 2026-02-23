package com.xunmeng.pinduoduo.chat.chatBiz.conversation.b;

import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.an;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ag extends com.xunmeng.pinduoduo.chat.api.foundation.a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f10104a;
    private Map<String, com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d> e = new ConcurrentHashMap();

    public static ag b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f10104a, true, 21362);
        if (c.f1422a) {
            return (ag) c.b;
        }
        return (ag) com.xunmeng.pinduoduo.chat.api.foundation.o.a(ag.class);
    }

    public synchronized com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d c(String str) {
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d fVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f10104a, false, 21368);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d) c.b;
        }
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d dVar = null;
        if (this.e.containsKey(str)) {
            dVar = (com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.d) com.xunmeng.pinduoduo.aop_defensor.l.h(this.e, str);
        }
        if (dVar == null) {
            int g = com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(str);
            if (g == 2) {
                fVar = new com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.m(str);
            } else if (g == 8) {
                fVar = new an(str);
            } else if (g == 0) {
                fVar = new com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.a(str);
            } else if (g == 1) {
                fVar = new com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.ab(str);
            } else if (g == 6) {
                fVar = new com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.aj(str);
            } else if (g == 7) {
                fVar = new com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.e(str);
            } else {
                if (g == 9) {
                    fVar = new com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.a.f(str);
                }
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.e, str, dVar);
            }
            dVar = fVar;
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.e, str, dVar);
        }
        return dVar;
    }

    @Override // com.xunmeng.pinduoduo.chat.api.foundation.a
    public void m() {
        if (com.android.efix.d.c(new Object[0], this, f10104a, false, 21366).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.a.a("ConversationViewModelService", "onUserLogout");
        final ArrayList arrayList = new ArrayList(this.e.values());
        this.e.clear();
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "ConversationViewModelService#onUserLogout", new Runnable(arrayList) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.ah

            /* renamed from: a  reason: collision with root package name */
            private final List f10105a;

            @Override // java.lang.Runnable
            public void run() {
                m.b.i(this.f10105a).m(ai.f10106a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10105a = arrayList;
            }
        });
    }
}
