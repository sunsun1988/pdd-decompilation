package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b;

import com.xunmeng.pinduoduo.chat.api.foundation.t;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a.h;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.a.d;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.ad;
import com.xunmeng.pinduoduo.threadpool.SubThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.a.a c;
    private volatile boolean d = false;
    private volatile String e;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.a.a f10867a;
        private ad b;
        private h c;
        private d d;
        private String e;

        private void f(Message message, boolean z) {
            if (message != null) {
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.b.b.a().d(message, z);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x00b0  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00b1 A[SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                r7 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "sendMessage start identifier "
                r0.append(r1)
                java.lang.String r1 = r7.e
                r0.append(r1)
                java.lang.String r0 = r0.toString()
                java.lang.String r1 = "msg_queue_msg_auto_resend_queue"
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.a(r1, r0)
            L18:
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.a.a r0 = r7.f10867a
                com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message r0 = r0.c()
                r1 = 90465(0x16161, float:1.26768E-40)
                r2 = 31
                com.xunmeng.pinduoduo.chat.api.foundation.t.b(r1, r2)
                if (r0 == 0) goto Lb6
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.a.d r1 = r7.d
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.a.d$a r1 = r1.b(r0)
                r2 = 0
                int r3 = r1.b
                r4 = 3
                r5 = 0
                r6 = 1
                if (r3 != r4) goto L38
            L36:
                r3 = 0
                goto L8a
            L38:
                com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message r2 = r1.f10861a
                if (r2 == 0) goto L4c
                com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message r2 = r1.f10861a
                r2.setStatus(r6)
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.ad r2 = r7.b
                com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message r3 = r1.f10861a
                r2.a(r3)
                com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message r2 = r1.f10861a
                r3 = 1
                goto L8a
            L4c:
                r2 = 2
                r0.setStatus(r2)
                int r2 = r1.c
                if (r2 <= 0) goto L70
                java.util.Map r2 = r0.getTempExt()
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                int r4 = r1.c
                r3.append(r4)
                java.lang.String r4 = ""
                r3.append(r4)
                java.lang.String r3 = r3.toString()
                java.lang.String r4 = "errorCode"
                com.xunmeng.pinduoduo.aop_defensor.l.I(r2, r4, r3)
            L70:
                java.lang.String r2 = r1.d
                boolean r2 = android.text.TextUtils.isEmpty(r2)
                if (r2 != 0) goto L83
                java.util.Map r2 = r0.getTempExt()
                java.lang.String r3 = r1.d
                java.lang.String r4 = "errorMsg"
                com.xunmeng.pinduoduo.aop_defensor.l.I(r2, r4, r3)
            L83:
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message.ad r2 = r7.b
                r2.a(r0)
                r2 = r0
                goto L36
            L8a:
                r7.f(r2, r3)
                com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a.h r2 = r7.c
                java.lang.Long r3 = r0.getId()
                long r3 = com.xunmeng.pinduoduo.aop_defensor.p.c(r3)
                com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.po.TempMessagePO r2 = r2.c(r3)
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.a.a r3 = r7.f10867a
                r3.d(r2)
                com.xunmeng.pinduoduo.chat.datasdk.a.a.b r2 = com.xunmeng.pinduoduo.chat.datasdk.a.a.b.a()
                java.lang.Long r0 = r0.getId()
                long r3 = com.xunmeng.pinduoduo.aop_defensor.p.c(r0)
                com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message r0 = r1.f10861a
                if (r0 == 0) goto Lb1
                r5 = 1
            Lb1:
                r2.d(r3, r5)
                goto L18
            Lb6:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.b.a.run():void");
        }

        public a(com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.a.a aVar, String str) {
            this.f10867a = aVar;
            this.b = new ad(str);
            this.c = new h(str);
            this.d = new d(str);
            this.e = str;
        }
    }

    public void a() {
        synchronized (this) {
            if (!this.d) {
                this.d = true;
                f();
            }
        }
    }

    public boolean b(Message message) {
        synchronized (this) {
            this.c.b(message);
            ThreadPool.getInstance().runNonBlockTask(SubThreadBiz.ChatMSQueue, "MsgResendTask#putTaskToQueue", new a(this.c, this.e));
            t.b(90465, 30);
        }
        return false;
    }

    private void f() {
        this.c.a();
        e.a("msg_queue_msg_auto_resend_queue", "MsgResendTask startTasks identifier " + this.e);
        ThreadPool.getInstance().runNonBlockTask(SubThreadBiz.ChatMSQueue, "MsgResendTask#startTasks", new a(this.c, this.e));
    }

    public b(String str) {
        this.e = com.pushsdk.a.d;
        this.e = str;
        this.c = new com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b.a.a(str);
    }
}
