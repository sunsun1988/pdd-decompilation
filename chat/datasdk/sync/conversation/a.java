package com.xunmeng.pinduoduo.chat.datasdk.sync.conversation;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.i;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a.g;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.po.MessagePO;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private String f;
    private com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a.a g;
    private g h;

    public void a(String str, long j) {
        g gVar = this.h;
        int u = l.u(m.b.i(gVar.r(str, j + com.pushsdk.a.d)).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sync.conversation.b

            /* renamed from: a  reason: collision with root package name */
            private final a f11016a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return this.f11016a.e((MessagePO) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11016a = this;
            }
        }).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sync.conversation.c

            /* renamed from: a  reason: collision with root package name */
            private final a f11017a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return this.f11017a.d((MessagePO) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11017a = this;
            }
        }).k());
        Conversation l = com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.f).b().l(str);
        if (l != null) {
            if (com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.a.d(com.pushsdk.a.d + j, l.getLastReadMsgId())) {
                l.setLastReadMsgId(com.pushsdk.a.d + j);
            }
            l.setUnreadCount(u);
            com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.f).b().s(l);
            e.a("ConversationSyncNode", "ConversationSyncNode  conversationUnread convUid" + str + "  totalUnread " + u);
        }
    }

    public void b(String str, long j, boolean z) {
        Conversation l;
        if (!z && (l = com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.f).b().l(str)) != null && i(j, l)) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.f).b().q(l);
            e.a("ConversationSyncNode", "ConversationSyncNode  conversationMsgDelete deleteConv convUid " + str);
        }
        g gVar = this.h;
        List<MessagePO> p = gVar.p(str, j + com.pushsdk.a.d, true);
        boolean equals = TextUtils.equals(str, com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.f).f().getSelfUserId(this.f));
        if (equals) {
            p = m.b.i(p).o(d.f11018a).k();
        }
        e.b("ConversationSyncNode", "ConversationSyncNode  conversationMsgDelete convUid %s  opMsgId %s isUidSelf %s listSize %s", str, Long.valueOf(j), Boolean.valueOf(equals), Integer.valueOf(l.u(p)));
        this.h.f(p);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean d(MessagePO messagePO) {
        return i.c(this.f, messagePO).showUnread();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean e(MessagePO messagePO) {
        String str = this.f;
        return com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.a.b(str, i.c(str, messagePO));
    }

    public a(String str) {
        this.f = str;
        this.g = new com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a.a(str);
        this.h = new g(str);
    }

    private boolean i(long j, Conversation conversation) {
        if (TextUtils.isEmpty(conversation.getLastMsgId()) || j >= h.d(conversation.getLastMsgId())) {
            return true;
        }
        return false;
    }
}
