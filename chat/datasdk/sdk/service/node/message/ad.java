package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.po.MessagePO;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ad {
    private String r;
    private com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a.g s;

    private void v(Message message) {
        new com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.j(this.r).c(message);
    }

    private List<Message> w(List<Message> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            if (com.xunmeng.pinduoduo.chat.datasdk.sync.b.b(this.r)) {
                list = m.b.i(list).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.ae

                    /* renamed from: a  reason: collision with root package name */
                    private final ad f10951a;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                    public boolean test(Object obj) {
                        return this.f10951a.q((Message) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10951a = this;
                    }
                }).k();
            }
            if (com.xunmeng.pinduoduo.chat.datasdk.sync.b.b(this.r)) {
                list = m.b.i(list).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.af

                    /* renamed from: a  reason: collision with root package name */
                    private final ad f10952a;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                    public boolean test(Object obj) {
                        return this.f10952a.p((Message) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10952a = this;
                    }
                }).k();
            }
            List<MessagePO> y = y(list);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Message message = (Message) V.next();
                if (A(y, message)) {
                    arrayList.add(message);
                } else {
                    arrayList2.add(message);
                }
            }
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.a("MessageUpdateNode", "localList: " + com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) + " newList: " + com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList2));
            d(y, arrayList);
            e(arrayList2);
            List<Message> k = m.b.i(list).o(ai.f10955a).k();
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(k) != com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                m.b.i(list).m(aj.f10956a);
            }
            return k;
        }
        return new ArrayList();
    }

    private List<Message> x(List<Message> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            e(list);
            List<Message> k = m.b.i(list).o(ak.f10957a).k();
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(k) != com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                m.b.i(list).m(al.f10958a);
            }
            return k;
        }
        return new ArrayList();
    }

    private List<MessagePO> y(List<Message> list) {
        ArrayList arrayList = new ArrayList();
        List<MessagePO> k = this.s.k(m.b.i(list).n(am.f10959a).k());
        if (k != null) {
            arrayList.addAll(k);
        }
        List<MessagePO> l = this.s.l(m.b.i(list).n(an.f10960a).k());
        if (l != null) {
            arrayList.addAll(l);
        }
        return arrayList;
    }

    public List<Message> c(List<Message> list) {
        if (com.xunmeng.pinduoduo.chat.datasdk.sync.b.b(this.r)) {
            return w(list);
        }
        return x(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean p(Message message) {
        return !new t(this.r).f(this.r, message.getMsgId());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean q(Message message) {
        return com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.a.d(message.getMsgId(), new r(this.r).c(this.r, com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.a.c(this.r, message)));
    }

    public ad(String str) {
        this.r = str;
        this.s = new com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a.g(str);
    }

    private boolean A(List<MessagePO> list, final Message message) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(m.b.i(list).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(message) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.ap

            /* renamed from: a  reason: collision with root package name */
            private final Message f10962a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return ad.g(this.f10962a, (MessagePO) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10962a = message;
            }
        }).k()) <= 0 && com.xunmeng.pinduoduo.aop_defensor.l.u(m.b.i(list).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(message) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.ag

            /* renamed from: a  reason: collision with root package name */
            private final Message f10953a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return ad.f(this.f10953a, (MessagePO) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10953a = message;
            }
        }).k()) <= 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean f(Message message, MessagePO messagePO) {
        if (!TextUtils.isEmpty(messagePO.getClientMsgId()) && TextUtils.equals(messagePO.getClientMsgId(), message.getClientMsgId())) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean g(Message message, MessagePO messagePO) {
        if (!TextUtils.isEmpty(messagePO.getMsgId()) && TextUtils.equals(messagePO.getMsgId(), message.getMsgId())) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void l(Message message) {
        if (message.getId() == null) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("MessageUpdateNode", "insert failed msgId " + message.getMsgId());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean m(Message message) {
        if (message.getId() != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void n(Message message) {
        if (message.getId() == null) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("MessageUpdateNode", "insert failed msgId " + message.getMsgId());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean o(Message message) {
        if (message.getId() != null) {
            return true;
        }
        return false;
    }

    private Message t(Message message) {
        MessagePO d = com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.i.d(message);
        this.s.c(d);
        Message c = com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.i.c(this.r, d);
        com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.r).c().g(Arrays.asList(c));
        return c;
    }

    private Message u(Message message) {
        long a2 = this.s.a(com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.i.d(message));
        if (a2 > 0) {
            message.setId(Long.valueOf(a2));
        }
        com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.r).c().e(Arrays.asList(message));
        return message;
    }

    private boolean z(MessagePO messagePO, Message message) {
        if ((!TextUtils.isEmpty(messagePO.getMsgId()) && TextUtils.equals(messagePO.getMsgId(), message.getMsgId())) || (!TextUtils.isEmpty(messagePO.getClientMsgId()) && TextUtils.equals(messagePO.getClientMsgId(), message.getClientMsgId()))) {
            return true;
        }
        return false;
    }

    public void a(Message message) {
        v(t(message));
    }

    public void b(Message message) {
        v(u(message));
    }

    public void d(final List<MessagePO> list, List<Message> list2) {
        m.b.i(list2).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, list) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.ao

            /* renamed from: a  reason: collision with root package name */
            private final ad f10961a;
            private final List b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10961a.h(this.b, (Message) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10961a = this;
                this.b = list;
            }
        });
        this.s.d(com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.i.e(list2));
        com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.r).c().g(list2);
    }

    public void e(List<Message> list) {
        List<Long> b = this.s.b(com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a.i.e(list));
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) != com.xunmeng.pinduoduo.aop_defensor.l.u(b)) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("MessageUpdateNode", "insertMessageListFromSync msgList size: " + com.xunmeng.pinduoduo.aop_defensor.l.u(list) + " idList.size() " + com.xunmeng.pinduoduo.aop_defensor.l.u(b));
            return;
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            ((Message) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).setId((Long) com.xunmeng.pinduoduo.aop_defensor.l.y(b, i));
        }
        com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(this.r).c().e(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(List list, final Message message) {
        m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, message) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.ah

            /* renamed from: a  reason: collision with root package name */
            private final ad f10954a;
            private final Message b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f10954a.i(this.b, (MessagePO) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10954a = this;
                this.b = message;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(Message message, MessagePO messagePO) {
        if (z(messagePO, message)) {
            message.setId(messagePO.getId());
            if (!TextUtils.isEmpty(messagePO.getExt())) {
                message.setExt((Map) com.xunmeng.pinduoduo.chat.api.foundation.f.a(messagePO.getExt(), Map.class));
            }
        }
    }
}
