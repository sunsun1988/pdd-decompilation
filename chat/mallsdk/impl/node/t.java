package com.xunmeng.pinduoduo.chat.mallsdk.impl.node;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.app_badge.a;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class t {
    private static volatile Map<String, t> m = new ConcurrentHashMap();
    private String n;
    private Map<String, Integer> o = new ConcurrentHashMap();
    private int p = -1;
    private volatile boolean q = false;

    private void r(List<Conversation> list, final boolean z) {
        final boolean[] zArr = {false};
        long realLocalTimeV2 = TimeStamp.getRealLocalTimeV2();
        m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, z, zArr) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.node.y

            /* renamed from: a  reason: collision with root package name */
            private final t f11944a;
            private final boolean b;
            private final boolean[] c;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11944a.h(this.b, this.c, (Conversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11944a = this;
                this.b = z;
                this.c = zArr;
            }
        });
        if (zArr[0]) {
            long realLocalTimeV22 = TimeStamp.getRealLocalTimeV2();
            u();
            long realLocalTimeV23 = TimeStamp.getRealLocalTimeV2() - realLocalTimeV22;
            long j = realLocalTimeV22 - realLocalTimeV2;
            if (j + realLocalTimeV23 > 200) {
                com.xunmeng.pinduoduo.chat.mallsdk.b.a.b("MallConversationUnreadNode", "[putMapAndPostUnread] putCost: %d, postCost: %d", Long.valueOf(j), Long.valueOf(realLocalTimeV23));
            }
        }
    }

    public synchronized void c() {
        if (this.q) {
            return;
        }
        this.q = true;
        this.o.clear();
        com.xunmeng.pinduoduo.chat.mallsdk.b.a.b("MallConversationUnreadNode", "ConversationTotalUnreadNode init %s", this.n);
        List<Conversation> k = com.xunmeng.pinduoduo.chat.mallsdk.i.a(this.n).c().k();
        if (com.xunmeng.pinduoduo.chat.base.c.a.d()) {
            r(k, false);
        } else {
            m.b.i(k).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.node.u

                /* renamed from: a  reason: collision with root package name */
                private final t f11939a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f11939a.l((Conversation) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11939a = this;
                }
            });
            u();
        }
    }

    public static synchronized t a(String str) {
        synchronized (t.class) {
            if (m.containsKey(str)) {
                return (t) com.xunmeng.pinduoduo.aop_defensor.l.h(m, str);
            }
            t tVar = new t(str);
            com.xunmeng.pinduoduo.aop_defensor.l.I(m, str, tVar);
            return tVar;
        }
    }

    public static void b() {
        for (Map.Entry<String, t> entry : m.entrySet()) {
            entry.getValue().g();
        }
    }

    public void g() {
        com.xunmeng.pinduoduo.chat.mallsdk.b.a.a("MallConversationUnreadNode", "logout");
        this.q = false;
        this.p = -1;
    }

    private t(String str) {
        this.n = str;
    }

    private void s(Conversation conversation, String str, int i) {
        if (TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.d("MallConversationUnreadNode", "cid is null %s", com.xunmeng.pinduoduo.chat.api.foundation.f.e(conversation));
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.o, str, Integer.valueOf(i));
        }
    }

    private int t() {
        int i;
        Integer num;
        if (com.xunmeng.pinduoduo.chat.base.c.a.d()) {
            i = 0;
            for (String str : new HashSet(this.o.keySet())) {
                if (!TextUtils.equals(str, com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.a(com.xunmeng.pinduoduo.chat.mallsdk.b.b.a(), com.aimi.android.common.auth.b.g())) && (str == null || str.contains(com.aimi.android.common.auth.b.g()))) {
                    if (str != null) {
                        num = (Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(this.o, str);
                    } else {
                        num = null;
                    }
                    if (num != null) {
                        i += com.xunmeng.pinduoduo.aop_defensor.p.b(num);
                        if (com.xunmeng.pinduoduo.aop_defensor.p.b(num) > 0) {
                            com.xunmeng.pinduoduo.chat.mallsdk.b.a.b("MallConversationUnreadNode", "ConversationTotalUnreadNode mallCid:%s，count:%s", str, num);
                        }
                    }
                }
            }
        } else {
            i = 0;
            for (Map.Entry<String, Integer> entry : this.o.entrySet()) {
                if (!TextUtils.equals(entry.getKey(), com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.a(com.xunmeng.pinduoduo.chat.mallsdk.b.b.a(), com.aimi.android.common.auth.b.g())) && (!com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_filter_not_this_user_5720", true) || entry.getKey() == null || entry.getKey().contains(com.aimi.android.common.auth.b.g()))) {
                    i += com.xunmeng.pinduoduo.aop_defensor.p.b(entry.getValue());
                    if (com.xunmeng.pinduoduo.aop_defensor.p.b(entry.getValue()) > 0) {
                        com.xunmeng.pinduoduo.chat.mallsdk.b.a.b("MallConversationUnreadNode", "ConversationTotalUnreadNode mallCid:%s，count:%s", entry.getKey(), entry.getValue());
                    }
                }
            }
        }
        return i;
    }

    private void u() {
        int t = t();
        com.xunmeng.pinduoduo.chat.mallsdk.b.a.b("MallConversationUnreadNode", "newUnread %s oldUnread %s ", Integer.valueOf(t), Integer.valueOf(this.p));
        if (t != this.p) {
            this.p = t;
            a.C0390a g = com.xunmeng.pinduoduo.app_badge.a.g("badge_mall_message");
            if (g != null) {
                g.c(t);
            }
        }
    }

    public void d(List<Conversation> list) {
        c();
        if (com.xunmeng.pinduoduo.chat.base.c.a.d()) {
            r(list, false);
            return;
        }
        m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.node.v

            /* renamed from: a  reason: collision with root package name */
            private final t f11941a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11941a.k((Conversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11941a = this;
            }
        });
        u();
    }

    public void e(List<Conversation> list) {
        c();
        if (com.xunmeng.pinduoduo.chat.base.c.a.d()) {
            r(list, false);
            return;
        }
        m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.node.w

            /* renamed from: a  reason: collision with root package name */
            private final t f11942a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11942a.j((Conversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11942a = this;
            }
        });
        u();
    }

    public void f(List<Conversation> list) {
        c();
        if (com.xunmeng.pinduoduo.chat.base.c.a.d()) {
            r(list, true);
            return;
        }
        m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.node.x

            /* renamed from: a  reason: collision with root package name */
            private final t f11943a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11943a.i((Conversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11943a = this;
            }
        });
        u();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(boolean z, boolean[] zArr, Conversation conversation) {
        int allUnreadCount;
        String uid = conversation.getUid();
        if (z) {
            allUnreadCount = 0;
        } else {
            allUnreadCount = conversation.getAllUnreadCount();
        }
        if (TextUtils.isEmpty(uid)) {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.d("MallConversationUnreadNode", "cid is null %s", com.xunmeng.pinduoduo.chat.api.foundation.f.e(conversation));
            return;
        }
        Integer num = (Integer) com.xunmeng.pinduoduo.aop_defensor.l.h(this.o, uid);
        if (num == null || com.xunmeng.pinduoduo.aop_defensor.p.b(num) != allUnreadCount) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.o, uid, Integer.valueOf(allUnreadCount));
            zArr[0] = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(Conversation conversation) {
        s(conversation, conversation.getUid(), 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(Conversation conversation) {
        s(conversation, conversation.getUid(), conversation.getAllUnreadCount());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(Conversation conversation) {
        s(conversation, conversation.getUid(), conversation.getAllUnreadCount());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(Conversation conversation) {
        s(conversation, conversation.getUid(), conversation.getAllUnreadCount());
    }
}
