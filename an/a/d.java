package com.xunmeng.pinduoduo.an.a;

import android.os.SystemClock;
import com.xunmeng.core.log.Logger;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    private final AtomicInteger d = new AtomicInteger();
    private final c e;
    private final String f;
    private long g;
    private long h;
    private long i;

    public void a() {
        this.d.getAndIncrement();
        if (this.h == 0) {
            this.h = SystemClock.elapsedRealtime();
        }
    }

    public void c(long j) {
        long j2;
        if (this.d.get() > 0 && j > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j3 = this.h;
            if (j3 > 0) {
                j2 = elapsedRealtime - j3;
            } else {
                j2 = 0;
            }
            this.h = elapsedRealtime;
            if (j > 0 && j2 > j) {
                this.g += j;
            } else {
                this.g += j2;
            }
            if (this.g >= this.e.b + 1000) {
                this.e.b = this.g;
                this.e.c = this.d.get();
                String cVar = this.e.toString();
                f.a().e(4, this.f, cVar);
                if (elapsedRealtime > this.i + 30000) {
                    this.i = elapsedRealtime;
                    Logger.logI("PowerTracer.ATS", cVar, "0");
                }
            }
        }
    }

    public d(String str) {
        this.f = str;
        c l = f.a().l(str);
        l = l == null ? new c(str) : l;
        this.e = l;
        this.g = l.b;
        Logger.logI("PowerTracer.ATS", "init " + l.toString(), "0");
    }

    public void b(long j) {
        c(j);
        if (this.d.decrementAndGet() < 0) {
            this.d.set(0);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074As", "0");
        }
        if (this.d.get() == 0) {
            this.h = 0L;
        }
    }
}
