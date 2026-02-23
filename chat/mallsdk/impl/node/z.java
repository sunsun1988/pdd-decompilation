package com.xunmeng.pinduoduo.chat.mallsdk.impl.node;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MMessage;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class z {

    /* renamed from: a  reason: collision with root package name */
    public String f11945a;
    private String g;
    private com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.h h;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void f(String str, final String str2) {
        m.b.i(com.xunmeng.pinduoduo.chat.mallsdk.i.a(this.g).d().s(str, str2)).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, str2) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.node.ab

            /* renamed from: a  reason: collision with root package name */
            private final z f11905a;
            private final String b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f11905a.d(this.b, (Message) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11905a = this;
                this.b = str2;
            }
        });
    }

    public void b(final Message message, final com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar) {
        if (message != null && message.getMsgId() != null) {
            this.h.a(message.getLstMessage().getMallId(), message.getMsgId(), new com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean>() { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.node.z.1
                @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                public void b(String str, Object obj) {
                    gVar.b(str, obj);
                    com.xunmeng.pinduoduo.chat.mallsdk.b.a.a("MessageRevokeNode", "MessageRevokeNode revoke msg  " + message.getMsgId() + " onError " + str);
                }

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                /* renamed from: f */
                public void a(Boolean bool) {
                    LstMessage lstMessage = message.getLstMessage();
                    af.c(af.a(z.this.f11945a, lstMessage.getMsg_id()), com.xunmeng.pinduoduo.chat.api.foundation.f.e(lstMessage));
                    z.this.c(message, true);
                    gVar.a(true);
                    com.xunmeng.pinduoduo.chat.mallsdk.b.a.a("MessageRevokeNode", "MessageRevokeNode revoke msg  " + message.getMsgId());
                }
            }, 1);
        } else {
            gVar.b("message msgId empty", null);
        }
    }

    public z(String str, String str2) {
        this.g = str;
        this.f11945a = str2;
        this.h = new com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.h(this.g);
    }

    public void c(Message message, boolean z) {
        LstMessage d = com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.t.d(message.getLstMessage(), z, null);
        message.setLstMessage(d);
        message.setType(d.getType());
        com.xunmeng.pinduoduo.chat.mallsdk.i.a(this.g).d().t(message);
        final String cid = d.getCid();
        final String msg_id = d.getMsg_id();
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_modify_all_msg_contains_revoke_5770", true)) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "MessageRevokeNode#revokeMsgLocal", new Runnable(this, cid, msg_id) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.node.aa

                /* renamed from: a  reason: collision with root package name */
                private final z f11904a;
                private final String b;
                private final String c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f11904a.f(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11904a = this;
                    this.b = cid;
                    this.c = msg_id;
                }
            });
        }
        com.xunmeng.pinduoduo.chat.mallsdk.b.a.a("MessageRevokeNode", " revokeMsgLocal msg  " + message.getMsgId() + " revokeBySelf " + z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(String str, Message message) {
        if ((!com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_message_revoke_5990", true) || message.getLstMessage().getQuoteMsg() != null) && TextUtils.equals((String) m.b.a(message.getLstMessage()).g(ac.f11906a).g(ad.f11907a).g(ae.f11908a).c(com.pushsdk.a.d), str) && (message instanceof MMessage)) {
            MMessage mMessage = (MMessage) message;
            if (!mMessage.getMessageExt().quoteMsgRevoked) {
                mMessage.getMessageExt().quoteMsgRevoked = true;
                com.xunmeng.pinduoduo.chat.mallsdk.i.a(this.g).d().t(message);
            }
        }
    }
}
