package com.xunmeng.pinduoduo.qrcode.embed.encode.common;

import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class a implements Cloneable {
    private int[] j;
    private int k;

    public void h(int i, byte[] bArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = 0;
            for (int i6 = 0; i6 < 8; i6++) {
                if (c(i)) {
                    i5 |= 1 << (7 - i6);
                }
                i++;
            }
            bArr[i2 + i4] = (byte) i5;
        }
    }

    private void l(int i) {
        if (i > this.j.length * 32) {
            int[] m = m(i);
            int[] iArr = this.j;
            System.arraycopy(iArr, 0, m, 0, iArr.length);
            this.j = m;
        }
    }

    private static int[] m(int i) {
        return new int[(i + 31) / 32];
    }

    public int b() {
        return (this.k + 7) / 8;
    }

    public boolean c(int i) {
        if (((1 << (i & 31)) & this.j[i / 32]) != 0) {
            return true;
        }
        return false;
    }

    public void d(boolean z) {
        l(this.k + 1);
        if (z) {
            int[] iArr = this.j;
            int i = this.k;
            int i2 = i / 32;
            iArr[i2] = (1 << (i & 31)) | iArr[i2];
        }
        this.k++;
    }

    public void e(int i, int i2) {
        if (i2 >= 0 && i2 <= 32) {
            l(this.k + i2);
            while (i2 > 0) {
                boolean z = true;
                if (((i >> (i2 - 1)) & 1) != 1) {
                    z = false;
                }
                d(z);
                i2--;
            }
            return;
        }
        throw new IllegalArgumentException("Num bits must be between 0 and 32");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.k != aVar.k || !Arrays.equals(this.j, aVar.j)) {
            return false;
        }
        return true;
    }

    public void f(a aVar) {
        int i = aVar.k;
        l(this.k + i);
        for (int i2 = 0; i2 < i; i2++) {
            d(aVar.c(i2));
        }
    }

    public void g(a aVar) {
        if (this.k == aVar.k) {
            int i = 0;
            while (true) {
                int[] iArr = this.j;
                if (i < iArr.length) {
                    iArr[i] = iArr[i] ^ aVar.j[i];
                    i++;
                } else {
                    return;
                }
            }
        } else {
            throw new IllegalArgumentException("Sizes don't match");
        }
    }

    public int hashCode() {
        return (this.k * 31) + Arrays.hashCode(this.j);
    }

    /* renamed from: i */
    public a clone() {
        return new a((int[]) this.j.clone(), this.k);
    }

    public String toString() {
        char c;
        StringBuilder sb = new StringBuilder(this.k);
        for (int i = 0; i < this.k; i++) {
            if ((i & 7) == 0) {
                sb.append(' ');
            }
            if (c(i)) {
                c = 'X';
            } else {
                c = '.';
            }
            sb.append(c);
        }
        return sb.toString();
    }

    public a() {
        this.k = 0;
        this.j = new int[1];
    }

    a(int[] iArr, int i) {
        this.j = iArr;
        this.k = i;
    }

    public int a() {
        return this.k;
    }
}
