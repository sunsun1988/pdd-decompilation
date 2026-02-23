package com.xunmeng.pinduoduo.chat.mallsdk.impl.node.a;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.e n = new com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.e();
    private String o;

    private List<Message> p(List<Message> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            List<Message> r = r(list);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Message message = (Message) V.next();
                if (t(r, message)) {
                    arrayList.add(message);
                } else {
                    arrayList2.add(message);
                }
            }
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.a("MessageUpdateNode", "localList: " + com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) + " newList: " + com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList2));
            b(r, arrayList);
            c(arrayList2);
            List<Message> k = m.b.i(list).o(c.f11886a).k();
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(k) != com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                m.b.i(list).m(d.f11887a);
            }
            return k;
        }
        return new ArrayList();
    }

    private List<Message> q(List<Message> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            c(list);
            List<Message> k = m.b.i(list).o(f.f11889a).k();
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(k) != com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                m.b.i(list).m(g.f11890a);
            }
            return k;
        }
        return new ArrayList();
    }

    private List<Message> r(List<Message> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.n.m(m.b.i(list).n(h.f11891a).k()));
        arrayList.addAll(this.n.n(m.b.i(list).n(i.f11892a).k()));
        return arrayList;
    }

    public void c(List<Message> list) {
        List<Long> j = this.n.j(list);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) != com.xunmeng.pinduoduo.aop_defensor.l.u(j)) {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.c("MessageUpdateNode", "insertMessageListFromSync msgList size: " + com.xunmeng.pinduoduo.aop_defensor.l.u(list) + " idList.size() " + com.xunmeng.pinduoduo.aop_defensor.l.u(j));
            return;
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            ((Message) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).setId((Long) com.xunmeng.pinduoduo.aop_defensor.l.y(j, i));
        }
        com.xunmeng.pinduoduo.chat.mallsdk.i.a(this.o).d().e(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(Message message) {
        this.n.p(message);
    }

    public b(String str) {
        this.o = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean d(Message message, Message message2) {
        if (!TextUtils.isEmpty(message2.getLstMessage().getClientMsgId()) && TextUtils.equals(message2.getLstMessage().getClientMsgId(), message.getLstMessage().getClientMsgId())) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean e(Message message, Message message2) {
        if (!TextUtils.isEmpty(message2.getMsgId()) && TextUtils.equals(message2.getMsgId(), message.getMsgId())) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void j(Message message) {
        if (com.xunmeng.pinduoduo.aop_defensor.p.c(message.getId()) == 0) {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.c("MessageUpdateNode", "insert failed msgId " + message.getMsgId());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean k(Message message) {
        if (com.xunmeng.pinduoduo.aop_defensor.p.c(message.getId()) != 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void l(Message message) {
        if (com.xunmeng.pinduoduo.aop_defensor.p.c(message.getId()) == 0) {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.c("MessageUpdateNode", "insert failed msgId " + message.getMsgId());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean m(Message message) {
        if (com.xunmeng.pinduoduo.aop_defensor.p.c(message.getId()) != 0) {
            return true;
        }
        return false;
    }

    private boolean s(Message message, Message message2) {
        if ((!TextUtils.isEmpty(message.getMsgId()) && TextUtils.equals(message.getMsgId(), message2.getMsgId())) || (!TextUtils.isEmpty(message.getLstMessage().getClientMsgId()) && TextUtils.equals(message.getLstMessage().getClientMsgId(), message2.getLstMessage().getClientMsgId()))) {
            return true;
        }
        return false;
    }

    private boolean t(List<Message> list, final Message message) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(m.b.i(list).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(message) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.node.a.l

            /* renamed from: a  reason: collision with root package name */
            private final Message f11895a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return b.e(this.f11895a, (Message) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11895a = message;
            }
        }).k()) <= 0 && com.xunmeng.pinduoduo.aop_defensor.l.u(m.b.i(list).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(message) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.node.a.m

            /* renamed from: a  reason: collision with root package name */
            private final Message f11896a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return b.d(this.f11896a, (Message) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11896a = message;
            }
        }).k()) <= 0) {
            return false;
        }
        return true;
    }

    public List<Message> a(List<Message> list) {
        if (com.xunmeng.pinduoduo.chat.mallsdk.g.a().c()) {
            return p(list);
        }
        return q(list);
    }

    public void b(final List<Message> list, List<Message> list2) {
        m.b.i(list2).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, list) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.node.a.j

            /* renamed from: a  reason: collision with root package name */
            private final b f11893a;
            private final List b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11893a.g(this.b, (Message) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11893a = this;
                this.b = list;
            }
        });
        m.b.i(list2).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.node.a.k

            /* renamed from: a  reason: collision with root package name */
            private final b f11894a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11894a.f((Message) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11894a = this;
            }
        });
        com.xunmeng.pinduoduo.chat.mallsdk.i.a(this.o).d().g(list2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(List list, final Message message) {
        m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, message) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.node.a.e

            /* renamed from: a  reason: collision with root package name */
            private final b f11888a;
            private final Message b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11888a.h(this.b, (Message) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11888a = this;
                this.b = message;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(Message message, Message message2) {
        if (s(message2, message)) {
            message.setId(message2.getId());
            MMessage mMessage = (MMessage) message2;
            if (mMessage.getMessageExt() != null) {
                ((MMessage) message).setMessageExt(mMessage.getMessageExt());
            }
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_save_ext_6350", true) && message2.getExt() != null) {
                message.setExt(message2.getExt());
            }
        }
    }
}
