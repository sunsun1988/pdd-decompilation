package com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.a;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public long f12881a;
    public long b;
    public long c;
    public long d = 0;
    public long e = 0;
    public long f = 0;
    public long g = 0;
    public long h = 0;
    public Map<Integer, Boolean> i = new HashMap();
    public Map<Integer, C0558a> j = new HashMap();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.sync.messagesynchandler.task.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0558a {

        /* renamed from: a  reason: collision with root package name */
        public long f12882a = 0;
        public long b = 0;
        public long c = 0;
        public long d = 0;
        public long e = 0;
        public long f = 0;
        public long g = 0;

        public String toString() {
            long j = this.e;
            if (j <= 0) {
                j = 1;
            }
            return "CommonStat{loopSize=" + this.f12882a + ", totalRequestCost=" + this.b + ", totalQueueCost=" + this.c + ", totalConsumeCost=" + this.d + ", totalCost=" + this.e + ", firstSeqId=" + this.f + ", finalSeqId=" + this.g + ", requestPercent=" + ((this.b * 100) / j) + ", queuePercent=" + ((this.c * 100) / j) + ", consumePercent=" + ((this.d * 100) / j) + '}';
        }
    }

    public void m(c cVar) {
        long min;
        this.d++;
        this.e += cVar.b - cVar.f12883a;
        this.f += cVar.c - cVar.b;
        this.g += cVar.d;
        this.h += cVar.e - cVar.f12883a;
        for (Map.Entry<Integer, Long> entry : cVar.n().entrySet()) {
            int b = p.b(entry.getKey());
            long c = p.c(entry.getValue());
            Long l = (Long) l.h(cVar.o(), Integer.valueOf(b));
            if (c == 0) {
                l.I(this.i, Integer.valueOf(b), true);
            } else if (!this.i.containsKey(Integer.valueOf(b))) {
                l.I(this.i, Integer.valueOf(b), false);
            }
            if (l != null) {
                C0558a c0558a = (C0558a) l.h(this.j, Integer.valueOf(b));
                if (c0558a == null) {
                    c0558a = new C0558a();
                    l.I(this.j, Integer.valueOf(b), c0558a);
                }
                c0558a.f12882a++;
                if (c0558a.f == 0) {
                    min = p.c(l);
                } else {
                    min = Math.min(c0558a.f, p.c(l));
                }
                c0558a.f = min;
                c0558a.g = Math.max(c0558a.g, p.c(l));
                c0558a.b += cVar.b - cVar.f12883a;
                c0558a.c += cVar.c - cVar.b;
                c0558a.d += cVar.d;
                c0558a.e += cVar.e - cVar.f12883a;
            }
        }
    }

    public boolean n() {
        boolean z = true;
        for (Boolean bool : this.i.values()) {
            if (!p.g(bool)) {
                z = false;
            }
        }
        return z;
    }

    public String toString() {
        long j = this.h;
        if (j <= 0) {
            j = 1;
        }
        return "SyncStat{syncStartTs=" + this.f12881a + ", syncEndTs=" + this.b + ", maxTaskSize=" + this.c + ", loopSize=" + this.d + ", totalRequestCost=" + this.e + ", totalQueueCost=" + this.f + ", totalConsumeCost=" + this.g + ", totalLoopCost=" + this.h + ", totalCost=" + (this.b - this.f12881a) + ", requestPercent=" + ((this.e * 100) / j) + ", queuePercent=" + ((this.f * 100) / j) + ", consumePercent=" + ((this.g * 100) / j) + '}';
    }

    public void k() {
        this.f12881a = TimeStamp.getRealLocalTimeV2();
    }

    public void l(int i) {
        this.b = TimeStamp.getRealLocalTimeV2();
        this.c = i;
    }
}
