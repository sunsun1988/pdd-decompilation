package com.xunmeng.pinduoduo.qrcode.embed.encode.common.reedsolomon;

import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f19676a = new a(4201, 4096, 1);
    public static final a b = new a(1033, 1024, 1);
    public static final a c;
    public static final a d;
    public static final a e;
    public static final a f;
    public static final a g;
    public static final a h;
    private final int[] q;
    private final int[] r;
    private final b s;
    private final b t;
    private final int u;
    private final int v;
    private final int w;

    static {
        a aVar = new a(67, 64, 1);
        c = aVar;
        d = new a(19, 16, 1);
        e = new a(285, TDnsSourceType.kDSourceProxy, 0);
        a aVar2 = new a(301, TDnsSourceType.kDSourceProxy, 1);
        f = aVar2;
        g = aVar2;
        h = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b j(int i, int i2) {
        if (i >= 0) {
            if (i2 == 0) {
                return this.s;
            }
            int[] iArr = new int[i + 1];
            iArr[0] = i2;
            return new b(this, iArr);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int l(int i) {
        return this.q[i];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int m(int i) {
        if (i != 0) {
            return this.r[i];
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int n(int i) {
        if (i != 0) {
            return this.q[(this.u - this.r[i]) - 1];
        }
        throw new ArithmeticException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int o(int i, int i2) {
        if (i != 0 && i2 != 0) {
            int[] iArr = this.q;
            int[] iArr2 = this.r;
            return iArr[(iArr2[i] + iArr2[i2]) % (this.u - 1)];
        }
        return 0;
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.v) + ',' + this.u + ')';
    }

    public a(int i, int i2, int i3) {
        this.v = i;
        this.u = i2;
        this.w = i3;
        this.q = new int[i2];
        this.r = new int[i2];
        int i4 = 1;
        for (int i5 = 0; i5 < i2; i5++) {
            this.q[i5] = i4;
            i4 *= 2;
            if (i4 >= i2) {
                i4 = (i4 ^ i) & (i2 - 1);
            }
        }
        for (int i6 = 0; i6 < i2 - 1; i6++) {
            this.r[this.q[i6]] = i6;
        }
        this.s = new b(this, new int[]{0});
        this.t = new b(this, new int[]{1});
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int k(int i, int i2) {
        return i ^ i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b i() {
        return this.s;
    }

    public int p() {
        return this.w;
    }
}
