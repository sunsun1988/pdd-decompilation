package com.xunmeng.pinduoduo.basekit.message.c;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements f, Runnable {
    private final e c = new e();
    private final MessageCenter d;

    @Override // java.lang.Runnable
    public void run() {
        d b = this.c.b();
        if (b == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Lk", "0");
        } else {
            b(b);
        }
    }

    public a(MessageCenter messageCenter) {
        this.d = messageCenter;
    }

    public void a(MessageReceiver messageReceiver, Message0 message0) {
        this.c.a(d.d(messageReceiver, message0));
        this.d.getMessagePddExecutor().execute(ThreadBiz.HX, "AsyncPoster#enqueue", this);
    }

    public void b(d dVar) {
        g.a(this, dVar);
    }
}
