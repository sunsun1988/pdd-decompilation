package com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.a;

import java.lang.reflect.Array;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class b {
    private final byte[][] h;
    private final int i;
    private final int j;

    public void g(byte b) {
        for (int i = 0; i < this.j; i++) {
            for (int i2 = 0; i2 < this.i; i2++) {
                this.h[i][i2] = b;
            }
        }
    }

    public byte c(int i, int i2) {
        return this.h[i2][i];
    }

    public void e(int i, int i2, int i3) {
        this.h[i2][i] = (byte) i3;
    }

    public void f(int i, int i2, boolean z) {
        this.h[i2][i] = z ? (byte) 1 : (byte) 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((this.i * 2 * this.j) + 2);
        for (int i = 0; i < this.j; i++) {
            for (int i2 = 0; i2 < this.i; i2++) {
                byte b = this.h[i][i2];
                if (b != 0) {
                    if (b != 1) {
                        sb.append("  ");
                    } else {
                        sb.append(" 1");
                    }
                } else {
                    sb.append(" 0");
                }
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    public b(int i, int i2) {
        this.h = (byte[][]) Array.newInstance(byte.class, i2, i);
        this.i = i;
        this.j = i2;
    }

    public int a() {
        return this.j;
    }

    public int b() {
        return this.i;
    }

    public byte[][] d() {
        return this.h;
    }
}
