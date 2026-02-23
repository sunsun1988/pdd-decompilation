package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.base.b.c;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.e;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {
    private String g;

    /* renamed from: a  reason: collision with root package name */
    public Map<String, Integer> f10898a = new ConcurrentHashMap();
    private int h = -1;
    private volatile boolean i = false;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.e$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 implements c.a<Conversation> {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b(Conversation conversation) {
            e.this.f(conversation);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(Conversation conversation) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(e.this.f10898a, conversation.getUid(), 0);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(Conversation conversation) {
            e.this.f(conversation);
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onAdd(List<Conversation> list) {
            m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.g

                /* renamed from: a  reason: collision with root package name */
                private final e.AnonymousClass1 f10901a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f10901a.d((Conversation) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10901a = this;
                }
            });
            e.this.d();
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onChange(List<Conversation> list) {
            m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.i

                /* renamed from: a  reason: collision with root package name */
                private final e.AnonymousClass1 f10943a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f10943a.b((Conversation) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10943a = this;
                }
            });
            e.this.d();
        }

        @Override // com.xunmeng.pinduoduo.chat.base.b.c.a
        public void onDelete(List<Conversation> list) {
            m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.h

                /* renamed from: a  reason: collision with root package name */
                private final e.AnonymousClass1 f10942a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f10942a.c((Conversation) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10942a = this;
                }
            });
            e.this.d();
        }
    }

    public synchronized void b() {
        if (this.i) {
            return;
        }
        this.i = true;
        this.f10898a.clear();
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.b("ConversationTotalUnreadNode", "ConversationTotalUnreadNode init %s", this.g);
        m.b.i(com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.g).b().k()).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.f

            /* renamed from: a  reason: collision with root package name */
            private final e f10900a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10900a.f((Conversation) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10900a = this;
            }
        });
        d();
        com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.g).b().h(new AnonymousClass1());
    }

    public void e() {
        this.i = false;
        this.h = -1;
    }

    private int j() {
        int i = 0;
        for (Map.Entry<String, Integer> entry : this.f10898a.entrySet()) {
            i += com.xunmeng.pinduoduo.aop_defensor.p.b(entry.getValue());
        }
        return i;
    }

    /* renamed from: c */
    public void f(Conversation conversation) {
        if (conversation == null) {
            return;
        }
        if (k(conversation)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.f10898a, conversation.getUid(), 0);
        } else if (conversation.getRemindType() == 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.f10898a, conversation.getUid(), Integer.valueOf(conversation.getAllUnreadCount()));
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.f10898a, conversation.getUid(), 0);
        }
    }

    public e(String str) {
        this.g = str;
    }

    private boolean k(Conversation conversation) {
        return TextUtils.equals("1", String.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.h(conversation.getExt(), "group_message_frequence_control")));
    }

    public void d() {
        int j = j();
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.b("ConversationTotalUnreadNode", "%s newUnread %s oldUnread %s ", this.g, Integer.valueOf(j), Integer.valueOf(this.h));
        if (j != this.h) {
            this.h = j;
            com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.g).b().a(j);
        }
    }
}
