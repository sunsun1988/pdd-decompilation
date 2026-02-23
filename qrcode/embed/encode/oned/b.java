package com.xunmeng.pinduoduo.qrcode.embed.encode.oned;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class b extends n {
    private static final char[] c;
    private static final char[] f = {'T', 'N', '*', 'E'};
    private static final char[] g = {'/', ':', '+', '.'};
    private static final char h;

    static {
        char[] cArr = {'A', 'B', 'C', 'D'};
        c = cArr;
        h = com.xunmeng.pinduoduo.aop_defensor.l.f(cArr, 0);
    }

    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.oned.n
    public boolean[] b(String str) {
        int i;
        if (com.xunmeng.pinduoduo.aop_defensor.l.m(str) < 2) {
            StringBuilder sb = new StringBuilder();
            char c2 = h;
            sb.append(c2);
            sb.append(str);
            sb.append(c2);
            str = sb.toString();
        } else {
            char upperCase = Character.toUpperCase(str.charAt(0));
            char upperCase2 = Character.toUpperCase(str.charAt(com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 1));
            char[] cArr = c;
            boolean c3 = a.c(cArr, upperCase);
            boolean c4 = a.c(cArr, upperCase2);
            char[] cArr2 = f;
            boolean c5 = a.c(cArr2, upperCase);
            boolean c6 = a.c(cArr2, upperCase2);
            if (c3) {
                if (!c4) {
                    throw new IllegalArgumentException("Invalid start/end guards: " + str);
                }
            } else if (c5) {
                if (!c6) {
                    throw new IllegalArgumentException("Invalid start/end guards: " + str);
                }
            } else if (!c4 && !c6) {
                StringBuilder sb2 = new StringBuilder();
                char c7 = h;
                sb2.append(c7);
                sb2.append(str);
                sb2.append(c7);
                str = sb2.toString();
            } else {
                throw new IllegalArgumentException("Invalid start/end guards: " + str);
            }
        }
        int i2 = 20;
        for (int i3 = 1; i3 < com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 1; i3++) {
            if (!Character.isDigit(str.charAt(i3)) && str.charAt(i3) != '-' && str.charAt(i3) != '$') {
                if (a.c(g, str.charAt(i3))) {
                    i2 += 10;
                } else {
                    throw new IllegalArgumentException("Cannot encode : '" + str.charAt(i3) + '\'');
                }
            } else {
                i2 += 9;
            }
        }
        boolean[] zArr = new boolean[i2 + (com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 1)];
        int i4 = 0;
        for (int i5 = 0; i5 < com.xunmeng.pinduoduo.aop_defensor.l.m(str); i5++) {
            char upperCase3 = Character.toUpperCase(str.charAt(i5));
            if (i5 == 0 || i5 == com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 1) {
                if (upperCase3 != '*') {
                    if (upperCase3 != 'E') {
                        if (upperCase3 != 'N') {
                            if (upperCase3 == 'T') {
                                upperCase3 = 'A';
                            }
                        } else {
                            upperCase3 = 'B';
                        }
                    } else {
                        upperCase3 = 'D';
                    }
                } else {
                    upperCase3 = 'C';
                }
            }
            int i6 = 0;
            while (true) {
                if (i6 < a.f19678a.length) {
                    if (upperCase3 == com.xunmeng.pinduoduo.aop_defensor.l.f(a.f19678a, i6)) {
                        i = com.xunmeng.pinduoduo.aop_defensor.l.b(a.b, i6);
                        break;
                    }
                    i6++;
                } else {
                    i = 0;
                    break;
                }
            }
            int i7 = 0;
            boolean z = true;
            while (true) {
                int i8 = 0;
                while (i7 < 7) {
                    zArr[i4] = z;
                    i4++;
                    if (((i >> (6 - i7)) & 1) != 0 && i8 != 1) {
                        i8++;
                    } else {
                        z = !z;
                        i7++;
                    }
                }
                break;
            }
            if (i5 < com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 1) {
                zArr[i4] = false;
                i4++;
            }
        }
        return zArr;
    }
}
