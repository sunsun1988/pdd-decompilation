package com.xunmeng.pinduoduo.traffic.monitor;

import android.net.TrafficStats;
import android.os.Process;
import com.xunmeng.basiccomponent.connectivity.a.f;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.traffic.monitor.constant.EventType;
import com.xunmeng.pinduoduo.traffic.monitor.entity.Event;
import com.xunmeng.pinduoduo.traffic.monitor.entity.TrafficInfo;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public final com.xunmeng.pinduoduo.traffic.monitor.a.a f25089a;
    public long b;
    public boolean c;
    private long j;
    private long k;
    private long m;
    private Runnable n;
    private final int l = Process.myUid();
    public final AtomicBoolean d = new AtomicBoolean(false);

    private void o() {
        this.k = TrafficStats.getUidTxBytes(this.l);
        this.j = TrafficStats.getUidRxBytes(this.l);
        this.m = System.currentTimeMillis();
        this.d.set(true);
        this.n = new Runnable() { // from class: com.xunmeng.pinduoduo.traffic.monitor.e.1
            @Override // java.lang.Runnable
            public void run() {
                if (e.this.f25089a != null && e.this.d.get()) {
                    e.this.f25089a.j(e.this.g(new Event(EventType.TIMER, "timer")));
                    ThreadPool.getInstance().getWorkerHandler(ThreadBiz.BC).postDelayed("TrafficStatsManager#timer", this, e.this.b);
                }
            }
        };
    }

    private long p() {
        long uidRxBytes = TrafficStats.getUidRxBytes(this.l);
        long j = uidRxBytes - this.j;
        this.j = uidRxBytes;
        return j;
    }

    private long q() {
        long uidTxBytes = TrafficStats.getUidTxBytes(this.l);
        long j = uidTxBytes - this.k;
        this.k = uidTxBytes;
        return j;
    }

    public TrafficInfo g(Event event) {
        TrafficInfo o = new TrafficInfo.a().h(p()).i(q()).j(f.w()).k(this.c).l(System.currentTimeMillis()).m(System.currentTimeMillis() - this.m).n(event).o();
        this.m = System.currentTimeMillis();
        return o;
    }

    public void h() {
        this.d.set(false);
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.BC).removeCallbacks(this.n);
    }

    public e(com.xunmeng.pinduoduo.traffic.monitor.a.a aVar, long j, boolean z) {
        this.f25089a = aVar;
        this.b = j;
        this.c = z;
    }

    public void e(final Event event) {
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.BC).post("TrafficStatsManager#eventRecord", new Runnable() { // from class: com.xunmeng.pinduoduo.traffic.monitor.e.2
            @Override // java.lang.Runnable
            public void run() {
                if (e.this.f25089a == null) {
                    return;
                }
                e.this.f25089a.j(e.this.g(event));
                if (event.eventType == EventType.FOREGROUND) {
                    e.this.c = true;
                } else if (event.eventType == EventType.BACKGROUND) {
                    e.this.c = false;
                }
            }
        });
    }

    public void f() {
        o();
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.BC).postDelayed("TrafficStatsManager#startTrafficStats", this.n, this.b);
    }

    public void i(Long l) {
        this.b = p.c(l);
    }
}
