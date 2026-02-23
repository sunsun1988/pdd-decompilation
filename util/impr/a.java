package com.xunmeng.pinduoduo.util.impr;

import android.os.Message;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class a {
    private long f;
    private PddHandler.b g = new PddHandler.b() { // from class: com.xunmeng.pinduoduo.util.impr.a.1
        @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
        public void handleMessage(Message message) {
            if (message.what == 0) {
                a.this.a();
                a.this.b();
            }
        }
    };
    private PddHandler h = ThreadPool.getInstance().newMainHandler(ThreadBiz.PddUI, this.g, true);

    public abstract void b();

    public void a() {
        if (this.h.hasMessages(0)) {
            return;
        }
        this.h.sendEmptyMessageDelayed("HandlerTimer#scheduleNext", 0, this.f);
    }

    public void d() {
        this.h.removeMessages(0);
    }

    public void e() {
        this.h.sendEmptyMessageDelayed("HandlerTimer#sendMessageDelayed", 0, this.f);
    }

    public a(long j) {
        this.f = 0L;
        this.f = j < 100 ? 100L : j;
    }

    public void c() {
        a();
    }
}
