package com.xunmeng.pinduoduo.qrcode.embed.encode.common;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class b implements Cloneable {
    private final int i;
    private final int j;
    private final int k;
    private final int[] l;

    private String m(String str, String str2, String str3) {
        String str4;
        StringBuilder sb = new StringBuilder(this.j * (this.i + 1));
        for (int i = 0; i < this.j; i++) {
            for (int i2 = 0; i2 < this.i; i2++) {
                if (a(i2, i)) {
                    str4 = str;
                } else {
                    str4 = str2;
                }
                sb.append(str4);
            }
            sb.append(str3);
        }
        return sb.toString();
    }

    public boolean a(int i, int i2) {
        if (((l.b(this.l, (i2 * this.k) + (i / 32)) >>> (i & 31)) & 1) != 0) {
            return true;
        }
        return false;
    }

    public void b(int i, int i2) {
        int i3 = (i2 * this.k) + (i / 32);
        int[] iArr = this.l;
        iArr[i3] = (1 << (i & 31)) | l.b(iArr, i3);
    }

    public void c() {
        int length = this.l.length;
        for (int i = 0; i < length; i++) {
            this.l[i] = 0;
        }
    }

    public void d(int i, int i2, int i3, int i4) {
        if (i2 >= 0 && i >= 0) {
            if (i4 >= 1 && i3 >= 1) {
                int i5 = i3 + i;
                int i6 = i4 + i2;
                if (i6 <= this.j && i5 <= this.i) {
                    while (i2 < i6) {
                        int i7 = this.k * i2;
                        for (int i8 = i; i8 < i5; i8++) {
                            int[] iArr = this.l;
                            int i9 = (i8 / 32) + i7;
                            iArr[i9] = l.b(iArr, i9) | (1 << (i8 & 31));
                        }
                        i2++;
                    }
                    return;
                }
                throw new IllegalArgumentException("The region must fit inside the matrix");
            }
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        throw new IllegalArgumentException("Left and top must be nonnegative");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.i != bVar.i || this.j != bVar.j || this.k != bVar.k || !Arrays.equals(this.l, bVar.l)) {
            return false;
        }
        return true;
    }

    public String g(String str, String str2) {
        return m(str, str2, "\n");
    }

    /* renamed from: h */
    public b clone() {
        return new b(this.i, this.j, this.k, (int[]) this.l.clone());
    }

    public int hashCode() {
        int i = this.i;
        return (((((((i * 31) + i) * 31) + this.j) * 31) + this.k) * 31) + Arrays.hashCode(this.l);
    }

    public String toString() {
        return g("X ", "  ");
    }

    public b(int i, int i2) {
        if (i >= 1 && i2 >= 1) {
            this.i = i;
            this.j = i2;
            int i3 = (i + 31) / 32;
            this.k = i3;
            this.l = new int[i3 * i2];
            return;
        }
        throw new IllegalArgumentException("Both dimensions must be greater than 0");
    }

    private b(int i, int i2, int i3, int[] iArr) {
        this.i = i;
        this.j = i2;
        this.k = i3;
        this.l = iArr;
    }

    public b(int i) {
        this(i, i);
    }

    public int e() {
        return this.i;
    }

    public int f() {
        return this.j;
    }
}
