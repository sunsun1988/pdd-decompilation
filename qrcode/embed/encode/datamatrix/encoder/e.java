package com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder;

import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    private final CharSequence c;
    private final int d;
    private final int e;
    private final byte[] f;

    public final void b() {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 4;
        while (true) {
            if (i5 == this.d && i3 == 0) {
                k(i4);
                i4++;
            }
            if (i5 == this.d - 2 && i3 == 0 && this.e % 4 != 0) {
                l(i4);
                i4++;
            }
            if (i5 == this.d - 2 && i3 == 0 && this.e % 8 == 4) {
                m(i4);
                i4++;
            }
            if (i5 == this.d + 4 && i3 == 2 && this.e % 8 == 0) {
                n(i4);
                i4++;
            }
            do {
                if (i5 < this.d && i3 >= 0 && !h(i3, i5)) {
                    j(i5, i3, i4);
                    i4++;
                }
                i5 -= 2;
                i3 += 2;
                if (i5 < 0) {
                    break;
                }
            } while (i3 < this.e);
            int i6 = i5 + 1;
            int i7 = i3 + 3;
            do {
                if (i6 >= 0 && i7 < this.e && !h(i7, i6)) {
                    j(i6, i7, i4);
                    i4++;
                }
                i6 += 2;
                i7 -= 2;
                i = this.d;
                if (i6 >= i) {
                    break;
                }
            } while (i7 >= 0);
            i5 = i6 + 3;
            i3 = i7 + 1;
            if (i5 >= i && i3 >= (i2 = this.e)) {
                break;
            }
        }
        if (!h(i2 - 1, i - 1)) {
            g(this.e - 1, this.d - 1, true);
            g(this.e - 2, this.d - 2, true);
        }
    }

    private void g(int i, int i2, boolean z) {
        this.f[(i2 * this.e) + i] = z ? (byte) 1 : (byte) 0;
    }

    private boolean h(int i, int i2) {
        if (this.f[(i2 * this.e) + i] >= 0) {
            return true;
        }
        return false;
    }

    private void i(int i, int i2, int i3, int i4) {
        if (i < 0) {
            int i5 = this.d;
            i += i5;
            i2 += 4 - ((i5 + 4) % 8);
        }
        if (i2 < 0) {
            int i6 = this.e;
            i2 += i6;
            i += 4 - ((i6 + 4) % 8);
        }
        boolean z = true;
        if ((this.c.charAt(i3) & (1 << (8 - i4))) == 0) {
            z = false;
        }
        g(i2, i, z);
    }

    private void j(int i, int i2, int i3) {
        int i4 = i - 2;
        int i5 = i2 - 2;
        i(i4, i5, i3, 1);
        int i6 = i2 - 1;
        i(i4, i6, i3, 2);
        int i7 = i - 1;
        i(i7, i5, i3, 3);
        i(i7, i6, i3, 4);
        i(i7, i2, i3, 5);
        i(i, i5, i3, 6);
        i(i, i6, i3, 7);
        i(i, i2, i3, 8);
    }

    private void k(int i) {
        i(this.d - 1, 0, i, 1);
        i(this.d - 1, 1, i, 2);
        i(this.d - 1, 2, i, 3);
        i(0, this.e - 2, i, 4);
        i(0, this.e - 1, i, 5);
        i(1, this.e - 1, i, 6);
        i(2, this.e - 1, i, 7);
        i(3, this.e - 1, i, 8);
    }

    private void l(int i) {
        i(this.d - 3, 0, i, 1);
        i(this.d - 2, 0, i, 2);
        i(this.d - 1, 0, i, 3);
        i(0, this.e - 4, i, 4);
        i(0, this.e - 3, i, 5);
        i(0, this.e - 2, i, 6);
        i(0, this.e - 1, i, 7);
        i(1, this.e - 1, i, 8);
    }

    private void m(int i) {
        i(this.d - 3, 0, i, 1);
        i(this.d - 2, 0, i, 2);
        i(this.d - 1, 0, i, 3);
        i(0, this.e - 2, i, 4);
        i(0, this.e - 1, i, 5);
        i(1, this.e - 1, i, 6);
        i(2, this.e - 1, i, 7);
        i(3, this.e - 1, i, 8);
    }

    private void n(int i) {
        i(this.d - 1, 0, i, 1);
        i(this.d - 1, this.e - 1, i, 2);
        i(0, this.e - 3, i, 3);
        i(0, this.e - 2, i, 4);
        i(0, this.e - 1, i, 5);
        i(1, this.e - 3, i, 6);
        i(1, this.e - 2, i, 7);
        i(1, this.e - 1, i, 8);
    }

    public final boolean a(int i, int i2) {
        if (this.f[(i2 * this.e) + i] == 1) {
            return true;
        }
        return false;
    }

    public e(CharSequence charSequence, int i, int i2) {
        this.c = charSequence;
        this.e = i;
        this.d = i2;
        byte[] bArr = new byte[i * i2];
        this.f = bArr;
        Arrays.fill(bArr, (byte) -1);
    }
}
