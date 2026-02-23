package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.a;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.api.foundation.t;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.a.d;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public String f10860a;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public volatile Message f10861a;
        public volatile int b;
        public volatile int c;
        public volatile String d;
    }

    private a d(final Message message) {
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.a("msg_queue_msg_auto_resend_queue", "repeat msg id is " + message.getId() + " identifier " + this.f10860a);
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final a aVar = new a();
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "MsgSendToRemote#repeat", new Runnable(this, message, countDownLatch, aVar) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.a.e

            /* renamed from: a  reason: collision with root package name */
            private final d f10862a;
            private final Message b;
            private final CountDownLatch c;
            private final d.a d;

            @Override // java.lang.Runnable
            public void run() {
                this.f10862a.c(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10862a = this;
                this.b = message;
                this.c = countDownLatch;
                this.d = aVar;
            }
        });
        try {
            if (!countDownLatch.await(200000L, TimeUnit.MILLISECONDS)) {
                countDownLatch.countDown();
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("msg_queue_msg_auto_resend_queue", "sendMessage timeout msg localId is " + message.getId());
                t.b(90465, 36);
            }
        } catch (InterruptedException unused) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("msg_queue_msg_auto_resend_queue", "sendMessage InterruptedException error msg localId is " + message.getId());
        }
        return aVar;
    }

    private void e(String str, final Message message, final com.xunmeng.pinduoduo.chat.api.foundation.g<Message> gVar) {
        if (message == null) {
            gVar.b("msg empty", null);
        } else {
            message.prepare(str, new com.xunmeng.pinduoduo.chat.api.foundation.g<Message>() { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.a.d.2
                @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                public void b(String str2, Object obj) {
                    com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.a("msg_queue_msg_auto_resend_queue", "onError prepare msg id is " + message.getId());
                    t.b(90572, 35);
                    gVar.b(str2, obj);
                }

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                /* renamed from: f */
                public void a(Message message2) {
                    com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.a("msg_queue_msg_auto_resend_queue", "onSuccess prepare msg id is " + message2.getId());
                    t.b(90465, 34);
                    gVar.a(message2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(Message message, final CountDownLatch countDownLatch, final a aVar) {
        e(this.f10860a, message, new com.xunmeng.pinduoduo.chat.api.foundation.g<Message>() { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.a.d.1

            /* compiled from: Pdd */
            /* renamed from: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.a.d$1$1  reason: invalid class name and collision with other inner class name */
            /* loaded from: classes3.dex */
            public class C05321 implements com.xunmeng.pinduoduo.chat.api.foundation.g<JsonObject> {
                final /* synthetic */ Message c;

                C05321(Message message) {
                    this.c = message;
                }

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                public void b(String str, Object obj) {
                    int i;
                    if (countDownLatch.getCount() != 1) {
                        return;
                    }
                    a aVar = aVar;
                    if (obj instanceof Integer) {
                        i = p.b((Integer) obj);
                    } else {
                        i = 0;
                    }
                    aVar.b = i;
                    if (obj instanceof JsonObject) {
                        JsonObject jsonObject = (JsonObject) obj;
                        aVar.c = p.b((Integer) m.b.a(jsonObject).g(f.f10863a).g(g.f10864a).c(-1));
                        aVar.d = (String) m.b.a(jsonObject).g(h.f10865a).g(i.f10866a).c(com.pushsdk.a.d);
                    }
                    com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.a("msg_queue_msg_auto_resend_queue", "onError send msg localId is " + this.c.getId() + " errMessage " + str);
                    t.b(90572, 33);
                    com.xunmeng.pinduoduo.chat.datasdk.a.a.a c = com.xunmeng.pinduoduo.chat.datasdk.a.a.b.a().c(p.c(this.c.getId()));
                    if (c != null) {
                        c.l(3);
                    }
                    countDownLatch.countDown();
                }

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
                /* renamed from: e */
                public void a(JsonObject jsonObject) {
                    if (countDownLatch.getCount() != 1) {
                        return;
                    }
                    com.xunmeng.pinduoduo.chat.sync.messagesynchandler.a.b().f12869a.b(0);
                    String asString = jsonObject.get("msgId").getAsString();
                    this.c.setMsgId(asString);
                    long asLong = jsonObject.get("ts").getAsLong();
                    this.c.setTime(asLong);
                    LstMessage lstMessage = (LstMessage) com.xunmeng.pinduoduo.chat.api.foundation.f.a(this.c.getMessageBody(), LstMessage.class);
                    if (lstMessage != null) {
                        lstMessage.setMsg_id(asString);
                        lstMessage.setTs(com.pushsdk.a.d + asLong);
                        lstMessage.setChat_type_id(com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(d.this.f10860a).f().getChatTypeId(d.this.f10860a));
                        if (jsonObject.has("signature") && !TextUtils.isEmpty(jsonObject.get("signature").getAsString())) {
                            lstMessage.setSignature(jsonObject.get("signature").getAsString());
                        }
                    }
                    this.c.setMessageBody(com.xunmeng.pinduoduo.chat.api.foundation.f.e(lstMessage));
                    aVar.f10861a = this.c;
                    com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.a("msg_queue_msg_auto_resend_queue", "onSuccess send msg localId is " + this.c.getId() + " msg msgId is " + this.c.getMsgId());
                    t.b(90465, 32);
                    countDownLatch.countDown();
                }
            }

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            public void b(String str, Object obj) {
                if (countDownLatch.getCount() != 1) {
                    return;
                }
                aVar.b = 2;
                countDownLatch.countDown();
            }

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
            /* renamed from: f */
            public void a(Message message2) {
                if (countDownLatch.getCount() != 1) {
                    return;
                }
                if (com.xunmeng.pinduoduo.chat.datasdk.sdk.a.a(d.this.f10860a).c().k(p.c(message2.getId()), com.pushsdk.a.d) == null) {
                    aVar.b = 3;
                    com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.a("msg_queue_msg_auto_resend_queue", "onError send msg localId is " + message2.getId() + " message deleted ");
                    countDownLatch.countDown();
                    return;
                }
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.i.a(message2, d.this.f10860a, new C05321(message2));
            }
        });
    }

    public d(String str) {
        this.f10860a = str;
    }

    public a b(Message message) {
        a d = d(message);
        if (d.f10861a != null) {
            return d;
        }
        if (d.b != 1) {
            return d;
        }
        a d2 = d(message);
        if (d2.f10861a != null) {
            return d2;
        }
        if (d2.b != 1) {
            return d2;
        }
        return d(message);
    }
}
