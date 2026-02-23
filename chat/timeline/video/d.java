package com.xunmeng.pinduoduo.chat.timeline.video;

import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    private static final AtomicInteger h = new AtomicInteger(0);
    private com.xunmeng.pinduoduo.av.b f = new com.xunmeng.pinduoduo.av.b(ThreadBiz.Chat);
    private Queue<e> g = new PriorityQueue();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final d f13016a = new d();
    }

    public void b(e eVar) {
        this.g.add(eVar);
        c();
    }

    public void c() {
        if (this.g.size() > 0) {
            AtomicInteger atomicInteger = h;
            if (atomicInteger.get() < 4) {
                atomicInteger.incrementAndGet();
                this.f.a(this.g.poll(), new Object[0]);
            }
        }
    }

    public void d() {
        AtomicInteger atomicInteger = h;
        if (atomicInteger.get() > 0) {
            atomicInteger.decrementAndGet();
        }
        c();
    }

    public void e() {
        this.g.clear();
    }

    public static d a() {
        return a.f13016a;
    }
}
