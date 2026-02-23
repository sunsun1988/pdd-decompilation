package com.xunmeng.pinduoduo.qrcode.embed.encode.common.reedsolomon;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class b {
    private final a i;
    private final int[] j;

    int b() {
        return this.j.length - 1;
    }

    boolean c() {
        if (this.j[0] != 0) {
            return false;
        }
        return true;
    }

    int d(int i) {
        int[] iArr = this.j;
        return iArr[(iArr.length - 1) - i];
    }

    b e(b bVar) {
        if (this.i.equals(bVar.i)) {
            if (c()) {
                return bVar;
            }
            if (bVar.c()) {
                return this;
            }
            int[] iArr = this.j;
            int[] iArr2 = bVar.j;
            if (iArr.length <= iArr2.length) {
                iArr = iArr2;
                iArr2 = iArr;
            }
            int[] iArr3 = new int[iArr.length];
            int length = iArr.length - iArr2.length;
            System.arraycopy(iArr, 0, iArr3, 0, length);
            for (int i = length; i < iArr.length; i++) {
                iArr3[i] = a.k(iArr2[i - length], iArr[i]);
            }
            return new b(this.i, iArr3);
        }
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b f(b bVar) {
        if (this.i.equals(bVar.i)) {
            if (!c() && !bVar.c()) {
                int[] iArr = this.j;
                int length = iArr.length;
                int[] iArr2 = bVar.j;
                int length2 = iArr2.length;
                int[] iArr3 = new int[(length + length2) - 1];
                for (int i = 0; i < length; i++) {
                    int i2 = iArr[i];
                    for (int i3 = 0; i3 < length2; i3++) {
                        int i4 = i + i3;
                        iArr3[i4] = a.k(iArr3[i4], this.i.o(i2, iArr2[i3]));
                    }
                }
                return new b(this.i, iArr3);
            }
            return this.i.i();
        }
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b g(int i, int i2) {
        if (i >= 0) {
            if (i2 == 0) {
                return this.i.i();
            }
            int length = this.j.length;
            int[] iArr = new int[i + length];
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = this.i.o(this.j[i3], i2);
            }
            return new b(this.i, iArr);
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b[] h(b bVar) {
        if (this.i.equals(bVar.i)) {
            if (!bVar.c()) {
                b i = this.i.i();
                int n = this.i.n(bVar.d(bVar.b()));
                b bVar2 = this;
                while (bVar2.b() >= bVar.b() && !bVar2.c()) {
                    int b = bVar2.b() - bVar.b();
                    int o = this.i.o(bVar2.d(bVar2.b()), n);
                    b g = bVar.g(b, o);
                    i = i.e(this.i.j(b, o));
                    bVar2 = bVar2.e(g);
                }
                return new b[]{i, bVar2};
            }
            throw new IllegalArgumentException("Divide by 0");
        }
        throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(b() * 8);
        for (int b = b(); b >= 0; b--) {
            int d = d(b);
            if (d != 0) {
                if (d < 0) {
                    sb.append(" - ");
                    d = -d;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (b == 0 || d != 1) {
                    int m = this.i.m(d);
                    if (m == 0) {
                        sb.append('1');
                    } else if (m == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(m);
                    }
                }
                if (b != 0) {
                    if (b == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(b);
                    }
                }
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(a aVar, int[] iArr) {
        if (iArr.length != 0) {
            this.i = aVar;
            int length = iArr.length;
            if (length > 1 && iArr[0] == 0) {
                int i = 1;
                while (i < length && iArr[i] == 0) {
                    i++;
                }
                if (i == length) {
                    this.j = new int[]{0};
                    return;
                }
                int[] iArr2 = new int[length - i];
                this.j = iArr2;
                System.arraycopy(iArr, i, iArr2, 0, iArr2.length);
                return;
            }
            this.j = iArr;
            return;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int[] a() {
        return this.j;
    }
}
