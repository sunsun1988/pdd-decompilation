package com.xunmeng.pinduoduo.arch.vita.fs.a;

import java.util.concurrent.atomic.AtomicLong;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c implements Comparable<c>, Runnable {
    private static AtomicLong d;

    /* renamed from: a  reason: collision with root package name */
    Runnable f8472a;
    private final long e;
    private int f;
    private boolean g;

    @Override // java.lang.Comparable
    /* renamed from: c */
    public int compareTo(c cVar) {
        int i = this.f;
        int i2 = cVar.f;
        if (i == i2) {
            if (cVar.f8472a != this.f8472a) {
                if (this.e < cVar.e) {
                    return -1;
                }
            } else {
                return 0;
            }
        } else if (i > i2) {
            return -1;
        }
        return 1;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f8472a.run();
    }

    public c(Runnable runnable, boolean z, int i, boolean z2) {
        this.g = false;
        this.f8472a = runnable;
        this.g = z2;
        AtomicLong atomicLong = new AtomicLong(2L);
        d = atomicLong;
        if (i == 8) {
            this.e = 0L;
            this.f = (int) atomicLong.getAndIncrement();
        } else if (i == 4) {
            this.e = atomicLong.getAndIncrement();
            this.f = 1;
        } else {
            this.e = atomicLong.getAndIncrement();
            this.f = 0;
        }
    }

    public boolean b() {
        return this.g;
    }
}
