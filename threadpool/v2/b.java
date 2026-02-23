package com.xunmeng.pinduoduo.threadpool.v2;

import android.os.SystemClock;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadType;
import com.xunmeng.pinduoduo.threadpool.ab;
import com.xunmeng.pinduoduo.threadpool.bb;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b extends f {
    private static a c = new a(11);
    private Runnable d;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    private static class a extends com.xunmeng.pinduoduo.threadpool.b.a<b> {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.xunmeng.pinduoduo.threadpool.b.a
        /* renamed from: a */
        public b b() {
            return new b();
        }

        a(int i) {
            super(i);
        }
    }

    public static b b(ThreadBiz threadBiz, String str, Runnable runnable, ThreadType threadType) {
        b c2 = c.c();
        c2.A(threadBiz, str, runnable, threadType);
        return c2;
    }

    public b(ThreadBiz threadBiz, String str, Runnable runnable, ThreadType threadType) {
        A(threadBiz, str, runnable, threadType);
    }

    private void A(ThreadBiz threadBiz, String str, Runnable runnable, ThreadType threadType) {
        super.f(threadBiz, str, threadType);
        this.d = runnable;
        if (runnable instanceof ab) {
            this.p = true;
            this.k = ((ab) this.d).f22805a;
        }
        this.r = bb.k(runnable);
        this.t = bb.l(runnable);
        if (this.n != null) {
            this.n.c = this.t;
            this.n.r = this.r;
        }
        if (!this.r) {
            this.q = bb.e(this.h, this.l, this.g);
        }
    }

    @Override // com.xunmeng.pinduoduo.threadpool.v2.g, com.xunmeng.pinduoduo.threadpool.b.a.AbstractC0898a
    public void j() {
        super.j();
        this.d = null;
    }

    @Override // java.lang.Runnable
    public void run() {
        long uptimeMillis = SystemClock.uptimeMillis();
        y();
        this.d.run();
        z(uptimeMillis);
    }

    private b() {
    }

    @Override // com.xunmeng.pinduoduo.threadpool.v2.g
    public Object a() {
        return this.d;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.v2.g
    Object e() {
        return this.d;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.v2.g, com.xunmeng.pinduoduo.threadpool.b.a.AbstractC0898a
    public com.xunmeng.pinduoduo.threadpool.b.a i() {
        return c;
    }
}
