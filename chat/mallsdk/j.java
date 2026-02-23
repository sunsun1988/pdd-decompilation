package com.xunmeng.pinduoduo.chat.mallsdk;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.z;
import com.xunmeng.pinduoduo.chat.datasdk.sync.MsgSyncItem;
import com.xunmeng.pinduoduo.chat.mallsdk.interfaces.IMallSDKOpenPoint;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MMessage;
import com.xunmeng.router.Router;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j extends z {
    private String I;
    private IMallSDKOpenPoint J = (IMallSDKOpenPoint) Router.build("chat_mall_sdk_open_point_service").getModuleService(IMallSDKOpenPoint.class);

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public Message n(String str) {
        List<Message> o = o(str, null, 1);
        if (o == null || l.u(o) == 0) {
            return null;
        }
        return (Message) l.y(o, 0);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public void x(Message message) {
        ((MMessage) message).getMessageExt().identifier = this.I;
        com.xunmeng.pinduoduo.chat.mallsdk.a.c.a().b(message);
    }

    private long K(String str, Message message) {
        Message M;
        if (message == null) {
            return 0L;
        }
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_sdk_fix_duplicated_msgId_6100", true) && !TextUtils.isEmpty(str)) {
            M = L(str, message.getLstMessage());
        } else {
            M = M(message.getLstMessage());
        }
        if (M != null) {
            return 0L;
        }
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_use_new_add_message_6090", true)) {
            return new com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.e().i(message);
        }
        com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.e eVar = new com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.e();
        LstMessage lstMessage = message.getLstMessage();
        int status = message.getStatus();
        MMessage mMessage = (MMessage) message;
        return eVar.h(lstMessage, status, mMessage.getRequestId(), mMessage.getCmd());
    }

    /* renamed from: D */
    public long H(String str, Message message) {
        if (message == null) {
            return 0L;
        }
        long K = K(str, message);
        if (K > 0) {
            message.setId(Long.valueOf(K));
            e(Collections.singletonList(message));
            new com.xunmeng.pinduoduo.chat.mallsdk.impl.node.b(this.I, new com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.a()).b(message.getLstMessage());
        }
        return K;
    }

    protected Message E(String str) {
        return new com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.e().l(str);
    }

    protected Message F(String str, String str2) {
        return new com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.e().o(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.base.b.c
    public String d() {
        return this.I + "_message_";
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public Message k(long j, String str) {
        return new com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.e().e(j);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public List<Message> l(List<Long> list) {
        return new com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.e().f(list);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public Message m(String str, String str2) {
        return new com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.e().l(str);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public List<Message> o(String str, Message message, int i) {
        long c;
        com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.e eVar = new com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.e();
        if (message == null) {
            c = Long.MAX_VALUE;
        } else {
            c = p.c(message.getId());
        }
        return eVar.c(str, c, i);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public List<Message> q(String str, int i, int i2) {
        return new com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.e().b(i, str, i2);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public List<Message> s(String str, String str2) {
        return new com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.e().d(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public void t(Message message) {
        if (message != null && new com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.e().p(message)) {
            g(Collections.singletonList(message));
            new com.xunmeng.pinduoduo.chat.mallsdk.impl.node.b(this.I, new com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.a()).b(message.getLstMessage());
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public void v(Message message, com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        Message g = new com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.e().g(p.c(message.getId()));
        if (g != null) {
            f(Collections.singletonList(g));
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public void w(Message message, com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        new com.xunmeng.pinduoduo.chat.mallsdk.impl.node.z(this.I, com.aimi.android.common.auth.b.g()).b(message, gVar);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public void y(final String str, final Message message) {
        Runnable runnable = new Runnable(this, str, message) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.k

            /* renamed from: a  reason: collision with root package name */
            private final j f11956a;
            private final String b;
            private final Message c;

            @Override // java.lang.Runnable
            public void run() {
                this.f11956a.H(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11956a = this;
                this.b = str;
                this.c = message;
            }
        };
        if (com.xunmeng.pinduoduo.chat.sync.a.a.b().f12866a == Thread.currentThread().getId()) {
            runnable.run();
        } else {
            com.xunmeng.pinduoduo.chat.sync.a.a.b().c(runnable);
        }
    }

    public j(String str) {
        this.I = str;
    }

    private Message L(String str, LstMessage lstMessage) {
        return new com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.a.e().k(com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.a(str, com.aimi.android.common.auth.b.g()), lstMessage.getMsg_id());
    }

    private Message M(LstMessage lstMessage) {
        if (G(lstMessage) && !TextUtils.isEmpty(lstMessage.getClientMsgId())) {
            return F(lstMessage.getMsg_id(), lstMessage.getClientMsgId());
        }
        return E(lstMessage.getMsg_id());
    }

    protected boolean G(LstMessage lstMessage) {
        if (lstMessage.getFrom() != null && TextUtils.equals(com.aimi.android.common.auth.b.g(), lstMessage.getFrom().getUid())) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.z
    public void A(List<MsgSyncItem> list) {
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public boolean u(String str) {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public void z(Message message) {
        x(message);
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.z
    public void B() {
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.z
    public void C() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.base.b.c
    public String c() {
        return "MallSDK";
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public List<Message> p(String str, String str2, String str3, int i) {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.service.x
    public List<Message> r(String str, Message message, int i) {
        return null;
    }
}
