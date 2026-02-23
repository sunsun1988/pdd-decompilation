package com.xunmeng.pinduoduo.pddplaycontrol.b;

import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class m {
    private boolean B;
    private boolean C;
    private boolean D;
    private int E;
    private int F;
    private int H;
    private int I;
    private int J;
    private int K;
    private long L;
    private int y;
    private int z;
    private int A = 1;
    private int[] G = new int[1];

    public void l(int i) {
        if (i < 1) {
            return;
        }
        this.E = i;
        int i2 = this.z;
        int[] iArr = this.G;
        if (i2 > iArr.length - 1) {
            return;
        }
        int i3 = iArr[i2];
        iArr[i2] = i;
        this.F = (this.F - i3) + i;
    }

    public void d(int i) {
        this.y = i;
        if (i == 2) {
            this.A = 1;
            this.H = 0;
            this.I = 0;
            int[] iArr = this.G;
            int i2 = iArr[0];
            this.E = i2;
            if (iArr.length > 1) {
                this.G = new int[1];
            }
            this.G[0] = i2;
            this.F = i2;
        }
    }

    public void p(int i) {
        this.H = i;
        this.I = i;
        for (int i2 = 0; i2 < this.z; i2++) {
            this.I += this.G[i2];
        }
    }

    public void w(int i) {
        if (i >= this.G.length) {
            PLog.logE("PddVideoState", "invalid index, index=" + i + ", durationList.length=" + this.G.length, "0");
        }
        this.z = i;
    }

    public void b(long j) {
        this.L = j;
    }

    public void f(boolean z) {
        this.B = z;
    }

    public void h(boolean z) {
        this.C = z;
    }

    public void j(boolean z) {
        this.D = z;
    }

    public void s(int i) {
        this.J = i;
    }

    public void u(int i) {
        this.K = i;
    }

    public long a() {
        return this.L;
    }

    public int c() {
        return this.y;
    }

    public boolean e() {
        return this.B;
    }

    public boolean g() {
        return this.C;
    }

    public boolean i() {
        return this.D;
    }

    public int k() {
        return this.E;
    }

    public int m() {
        return this.F;
    }

    public int[] n() {
        return this.G;
    }

    public int o() {
        return this.H;
    }

    public int q() {
        return this.I;
    }

    public int r() {
        return this.J;
    }

    public int t() {
        return this.K;
    }

    public int v() {
        return this.z;
    }

    public int x() {
        return this.A;
    }
}
