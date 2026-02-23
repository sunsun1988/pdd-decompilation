package com.xunmeng.pinduoduo.upload_base.a;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class c implements com.xunmeng.pinduoduo.upload_base.interfaces.c {
    boolean g;
    long h = 0;
    long i = 0;
    int j = 1;

    @Override // com.xunmeng.pinduoduo.upload_base.interfaces.c
    public void b(long j, long j2, float f) {
        if (!this.g) {
            k(j2);
            this.g = true;
        }
        if (j == -1 && j2 == -1 && f == -1.0f) {
            d(-1L, -1L, -1.0f, -1.0f);
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j3 = this.h;
        if (currentTimeMillis - j3 >= this.j || j == j2 || f >= 1.0f) {
            long j4 = currentTimeMillis - j3;
            if (j4 == 0) {
                j4++;
            }
            d(j, j2, f, (float) ((j - this.i) / j4));
            this.h = System.currentTimeMillis();
            this.i = j;
        }
        if (j == j2 || f >= 1.0f) {
            l();
        }
    }

    public abstract void d(long j, long j2, float f, float f2);

    public void k(long j) {
    }

    public void l() {
    }
}
