package com.xunmeng.pinduoduo.home.base.e;

import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.LinkedList;
import java.util.Queue;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b implements MessageQueue.IdleHandler {
    private String g;
    private boolean h;
    private Queue<c> i;
    private Queue<c> j;
    private int k;
    private PddHandler l;

    public b(String str, int i) {
        this(str, true);
        this.k = i;
    }

    private void n() {
        if (this.l == null) {
            this.l = ThreadPool.getInstance().newMainHandler(ThreadBiz.Home, new PddHandler.b() { // from class: com.xunmeng.pinduoduo.home.base.e.b.1
                @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
                public void handleMessage(Message message) {
                    if (message.what == 1) {
                        b.this.f();
                    }
                }
            });
        }
        if (!this.l.hasMessages(1) && !this.i.isEmpty()) {
            this.j.addAll(this.i);
            this.l.sendEmptyMessageDelayed("IdleTaskHandler#sendTimeOutMsg", 1, this.k);
        }
    }

    public void c() {
        PLog.logI(this.g, "\u0005\u00073GH", "0");
        Looper.myQueue().removeIdleHandler(this);
    }

    public void d() {
        PLog.logI(this.g, "\u0005\u00073GI", "0");
        this.h = true;
    }

    public void f() {
        String str = this.g;
        PLog.logI(str, "idleTimeOut taskQueueTimeOut:" + this.j.size() + " taskQueue:" + this.i.size(), "0");
        while (!this.j.isEmpty()) {
            c poll = this.j.poll();
            if (poll != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                poll.b();
                this.i.remove(poll);
                String str2 = this.g;
                PLog.logD(str2, "idleTimeOut run task:" + poll + " cost time:" + (SystemClock.uptimeMillis() - uptimeMillis), "0");
            }
        }
        n();
    }

    public b(String str, boolean z) {
        this.i = new LinkedList();
        this.j = new LinkedList();
        this.k = 5000;
        this.g = TextUtils.isEmpty(str) ? "IdleTaskHandler" : str;
        this.h = z;
    }

    private void m() {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        throw new RuntimeException("You can only do this in UI thread!");
    }

    public void a(c cVar) {
        if (Looper.getMainLooper() != Looper.myLooper() && cVar != null) {
            cVar.b();
            return;
        }
        boolean isEmpty = this.i.isEmpty();
        if (cVar != null) {
            this.i.add(cVar);
        }
        if (e() && isEmpty) {
            b();
        }
    }

    public void b() {
        if (NewAppConfig.debuggable()) {
            m();
        }
        PLog.logI(this.g, "\u0005\u00073GG", "0");
        Looper.myQueue().addIdleHandler(this);
        n();
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        if (!e()) {
            PLog.logI(this.g, "\u0005\u00073Gd", "0");
            return false;
        } else if (this.i.isEmpty()) {
            return false;
        } else {
            c poll = this.i.poll();
            if (poll != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                poll.b();
                this.j.remove(poll);
                String str = this.g;
                PLog.logI(str, "run task:" + poll + " cost time:" + (SystemClock.uptimeMillis() - uptimeMillis), "0");
            }
            return !this.i.isEmpty();
        }
    }

    public boolean e() {
        return this.h;
    }
}
