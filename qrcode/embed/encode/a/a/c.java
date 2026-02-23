package com.xunmeng.pinduoduo.qrcode.embed.encode.a.a;

import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class c {
    private static final int[] d = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    private static void e(com.xunmeng.pinduoduo.qrcode.embed.encode.common.b bVar, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    bVar.b(i5, i4);
                    bVar.b(i5, i6);
                    bVar.b(i4, i5);
                    bVar.b(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        bVar.b(i7, i7);
        int i8 = i7 + 1;
        bVar.b(i8, i7);
        bVar.b(i7, i8);
        int i9 = i + i2;
        bVar.b(i9, i7);
        bVar.b(i9, i8);
        bVar.b(i9, i9 - 1);
    }

    private static com.xunmeng.pinduoduo.qrcode.embed.encode.common.reedsolomon.a i(int i) {
        if (i != 4) {
            if (i != 6) {
                if (i != 8) {
                    if (i != 10) {
                        if (i == 12) {
                            return com.xunmeng.pinduoduo.qrcode.embed.encode.common.reedsolomon.a.f19676a;
                        }
                        throw new IllegalArgumentException("Unsupported word size " + i);
                    }
                    return com.xunmeng.pinduoduo.qrcode.embed.encode.common.reedsolomon.a.b;
                }
                return com.xunmeng.pinduoduo.qrcode.embed.encode.common.reedsolomon.a.g;
            }
            return com.xunmeng.pinduoduo.qrcode.embed.encode.common.reedsolomon.a.c;
        }
        return com.xunmeng.pinduoduo.qrcode.embed.encode.common.reedsolomon.a.d;
    }

    public static a a(byte[] bArr, int i, int i2) {
        boolean z;
        int i3;
        com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar;
        int i4;
        boolean z2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        com.xunmeng.pinduoduo.qrcode.embed.encode.common.a d2 = new d(bArr).d();
        int a2 = ((d2.a() * i) / 100) + 11;
        int a3 = d2.a() + a2;
        int i10 = 32;
        int i11 = 0;
        if (i2 != 0) {
            if (i2 < 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            i5 = Math.abs(i2);
            if (z2) {
                i10 = 4;
            }
            if (i5 <= i10) {
                i6 = j(i5, z2);
                i4 = l.b(d, i5);
                int i12 = i6 - (i6 % i4);
                aVar = c(d2, i4);
                if (aVar.a() + a2 <= i12) {
                    if (z2 && aVar.a() > i4 * 64) {
                        throw new IllegalArgumentException("Data to large for user specified layer");
                    }
                } else {
                    throw new IllegalArgumentException("Data to large for user specified layer");
                }
            } else {
                throw new IllegalArgumentException(h.h("Illegal value %s for layers", Integer.valueOf(i2)));
            }
        } else {
            com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar2 = null;
            int i13 = 0;
            int i14 = 0;
            while (i13 <= 32) {
                if (i13 <= 3) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    i3 = i13 + 1;
                } else {
                    i3 = i13;
                }
                int j = j(i3, z);
                if (a3 <= j) {
                    int[] iArr = d;
                    if (i14 != l.b(iArr, i3)) {
                        int b = l.b(iArr, i3);
                        i14 = b;
                        aVar2 = c(d2, b);
                    }
                    int i15 = j - (j % i14);
                    if ((aVar2 == null || !z || aVar2.a() <= i14 * 64) && aVar2 != null && aVar2.a() + a2 <= i15) {
                        aVar = aVar2;
                        i4 = i14;
                        z2 = z;
                        i5 = i3;
                        i6 = j;
                    }
                }
                i13++;
                i11 = 0;
            }
            throw new IllegalArgumentException("Data too large for an Aztec code");
        }
        com.xunmeng.pinduoduo.qrcode.embed.encode.common.a g = g(aVar, i6, i4);
        int a4 = aVar.a() / i4;
        com.xunmeng.pinduoduo.qrcode.embed.encode.common.a b2 = b(z2, i5, a4);
        if (z2) {
            i7 = 11;
        } else {
            i7 = 14;
        }
        int i16 = i7 + (i5 * 4);
        int[] iArr2 = new int[i16];
        int i17 = 2;
        if (z2) {
            for (int i18 = 0; i18 < i16; i18++) {
                iArr2[i18] = i18;
            }
            i8 = i16;
        } else {
            int i19 = i16 / 2;
            i8 = i16 + 1 + (((i19 - 1) / 15) * 2);
            int i20 = i8 / 2;
            for (int i21 = 0; i21 < i19; i21++) {
                int i22 = (i21 / 15) + i21;
                iArr2[(i19 - i21) - 1] = (i20 - i22) - 1;
                iArr2[i19 + i21] = i22 + i20 + 1;
            }
        }
        com.xunmeng.pinduoduo.qrcode.embed.encode.common.b bVar = new com.xunmeng.pinduoduo.qrcode.embed.encode.common.b(i8);
        int i23 = 0;
        int i24 = 0;
        while (i23 < i5) {
            int i25 = (i5 - i23) * 4;
            if (z2) {
                i9 = 9;
            } else {
                i9 = 12;
            }
            int i26 = i25 + i9;
            int i27 = 0;
            while (i27 < i26) {
                int i28 = i27 * 2;
                while (i11 < i17) {
                    if (g.c(i24 + i28 + i11)) {
                        int i29 = i23 * 2;
                        bVar.b(l.b(iArr2, i29 + i11), l.b(iArr2, i29 + i27));
                    }
                    if (g.c((i26 * 2) + i24 + i28 + i11)) {
                        int i30 = i23 * 2;
                        bVar.b(l.b(iArr2, i30 + i27), l.b(iArr2, ((i16 - 1) - i30) - i11));
                    }
                    if (g.c((i26 * 4) + i24 + i28 + i11)) {
                        int i31 = (i16 - 1) - (i23 * 2);
                        bVar.b(l.b(iArr2, i31 - i11), l.b(iArr2, i31 - i27));
                    }
                    if (g.c((i26 * 6) + i24 + i28 + i11)) {
                        int i32 = i23 * 2;
                        bVar.b(l.b(iArr2, ((i16 - 1) - i32) - i27), l.b(iArr2, i32 + i11));
                    }
                    i11++;
                    i17 = 2;
                }
                i27++;
                i11 = 0;
                i17 = 2;
            }
            i24 += i26 * 8;
            i23++;
            i11 = 0;
            i17 = 2;
        }
        f(bVar, z2, i8, b2);
        if (z2) {
            e(bVar, i8 / 2, 5);
        } else {
            int i33 = i8 / 2;
            e(bVar, i33, 7);
            int i34 = 0;
            int i35 = 0;
            while (i34 < (i16 / 2) - 1) {
                for (int i36 = i33 & 1; i36 < i8; i36 += 2) {
                    int i37 = i33 - i35;
                    bVar.b(i37, i36);
                    int i38 = i33 + i35;
                    bVar.b(i38, i36);
                    bVar.b(i36, i37);
                    bVar.b(i36, i38);
                }
                i34 += 15;
                i35 += 16;
            }
        }
        a aVar3 = new a();
        aVar3.a(z2);
        aVar3.b(i8);
        aVar3.c(i5);
        aVar3.d(a4);
        aVar3.f(bVar);
        return aVar3;
    }

    static com.xunmeng.pinduoduo.qrcode.embed.encode.common.a b(boolean z, int i, int i2) {
        com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar = new com.xunmeng.pinduoduo.qrcode.embed.encode.common.a();
        if (z) {
            aVar.e(i - 1, 2);
            aVar.e(i2 - 1, 6);
            return g(aVar, 28, 4);
        }
        aVar.e(i - 1, 5);
        aVar.e(i2 - 1, 11);
        return g(aVar, 40, 4);
    }

    static com.xunmeng.pinduoduo.qrcode.embed.encode.common.a c(com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar, int i) {
        com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar2 = new com.xunmeng.pinduoduo.qrcode.embed.encode.common.a();
        int a2 = aVar.a();
        int i2 = (1 << i) - 2;
        int i3 = 0;
        while (i3 < a2) {
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                int i6 = i3 + i5;
                if (i6 >= a2 || aVar.c(i6)) {
                    i4 |= 1 << ((i - 1) - i5);
                }
            }
            int i7 = i4 & i2;
            if (i7 == i2) {
                aVar2.e(i7, i);
            } else if (i7 == 0) {
                aVar2.e(i4 | 1, i);
            } else {
                aVar2.e(i4, i);
                i3 += i;
            }
            i3--;
            i3 += i;
        }
        return aVar2;
    }

    private static void f(com.xunmeng.pinduoduo.qrcode.embed.encode.common.b bVar, boolean z, int i, com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar) {
        int i2 = i / 2;
        int i3 = 0;
        if (z) {
            while (i3 < 7) {
                int i4 = (i2 - 3) + i3;
                if (aVar.c(i3)) {
                    bVar.b(i4, i2 - 5);
                }
                if (aVar.c(i3 + 7)) {
                    bVar.b(i2 + 5, i4);
                }
                if (aVar.c(20 - i3)) {
                    bVar.b(i4, i2 + 5);
                }
                if (aVar.c(27 - i3)) {
                    bVar.b(i2 - 5, i4);
                }
                i3++;
            }
            return;
        }
        while (i3 < 10) {
            int i5 = (i2 - 5) + i3 + (i3 / 5);
            if (aVar.c(i3)) {
                bVar.b(i5, i2 - 7);
            }
            if (aVar.c(i3 + 10)) {
                bVar.b(i2 + 7, i5);
            }
            if (aVar.c(29 - i3)) {
                bVar.b(i5, i2 + 7);
            }
            if (aVar.c(39 - i3)) {
                bVar.b(i2 - 7, i5);
            }
            i3++;
        }
    }

    private static int[] h(com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar, int i, int i2) {
        int i3;
        int[] iArr = new int[i2];
        int a2 = aVar.a() / i;
        for (int i4 = 0; i4 < a2; i4++) {
            int i5 = 0;
            for (int i6 = 0; i6 < i; i6++) {
                if (aVar.c((i4 * i) + i6)) {
                    i3 = 1 << ((i - i6) - 1);
                } else {
                    i3 = 0;
                }
                i5 |= i3;
            }
            iArr[i4] = i5;
        }
        return iArr;
    }

    private static int j(int i, boolean z) {
        int i2;
        if (z) {
            i2 = 88;
        } else {
            i2 = 112;
        }
        return (i2 + (i * 16)) * i;
    }

    private static com.xunmeng.pinduoduo.qrcode.embed.encode.common.a g(com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar, int i, int i2) {
        com.xunmeng.pinduoduo.qrcode.embed.encode.common.reedsolomon.c cVar = new com.xunmeng.pinduoduo.qrcode.embed.encode.common.reedsolomon.c(i(i2));
        int i3 = i / i2;
        int[] h = h(aVar, i2, i3);
        cVar.a(h, i3 - (aVar.a() / i2));
        com.xunmeng.pinduoduo.qrcode.embed.encode.common.a aVar2 = new com.xunmeng.pinduoduo.qrcode.embed.encode.common.a();
        aVar2.e(0, i % i2);
        int length = h.length;
        for (int i4 = 0; i4 < length; i4++) {
            aVar2.e(l.b(h, i4), i2);
        }
        return aVar2;
    }
}
