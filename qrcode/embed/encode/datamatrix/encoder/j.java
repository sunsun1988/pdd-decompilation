package com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder;

import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class j {
    public static String a(String str, SymbolShapeHint symbolShapeHint, com.xunmeng.pinduoduo.qrcode.embed.encode.b bVar, com.xunmeng.pinduoduo.qrcode.embed.encode.b bVar2) {
        int i = 0;
        g[] gVarArr = {new a(), new c(), new l(), new m(), new f(), new b()};
        h hVar = new h(str);
        hVar.b(symbolShapeHint);
        hVar.c(bVar, bVar2);
        if (str.startsWith("[)>\u001e05\u001d") && str.endsWith("\u001e\u0004")) {
            hVar.i((char) 236);
            hVar.e(2);
            hVar.f19677a += com.xunmeng.pinduoduo.aop_defensor.l.m("[)>\u001e05\u001d");
        } else if (str.startsWith("[)>\u001e06\u001d") && str.endsWith("\u001e\u0004")) {
            hVar.i((char) 237);
            hVar.e(2);
            hVar.f19677a += com.xunmeng.pinduoduo.aop_defensor.l.m("[)>\u001e06\u001d");
        }
        while (hVar.n()) {
            gVarArr[i].b(hVar);
            if (hVar.k() >= 0) {
                i = hVar.k();
                hVar.m();
            }
        }
        int j = hVar.j();
        hVar.q();
        int k = hVar.p().k();
        if (j < k && i != 0 && i != 5) {
            hVar.i((char) 254);
        }
        StringBuilder g = hVar.g();
        if (g.length() < k) {
            g.append((char) 129);
        }
        while (g.length() < k) {
            g.append(g((char) 129, g.length() + 1));
        }
        return hVar.g().toString();
    }

    private static int h(float[] fArr, int[] iArr, int i, byte[] bArr) {
        Arrays.fill(bArr, (byte) 0);
        for (int i2 = 0; i2 < 6; i2++) {
            iArr[i2] = (int) Math.ceil(com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, i2));
            int b = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i2);
            if (i > b) {
                Arrays.fill(bArr, (byte) 0);
                i = b;
            }
            if (i == b) {
                bArr[i2] = (byte) (bArr[i2] + 1);
            }
        }
        return i;
    }

    private static int i(byte[] bArr) {
        int i = 0;
        for (int i2 = 0; i2 < 6; i2++) {
            i += bArr[i2];
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(CharSequence charSequence, int i, int i2) {
        float[] fArr;
        int i3;
        if (i >= com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence)) {
            return i2;
        }
        if (i2 == 0) {
            fArr = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.25f};
        } else {
            fArr = new float[]{1.0f, 2.0f, 2.0f, 2.0f, 2.0f, 2.25f};
            fArr[i2] = 0.0f;
        }
        int i4 = 0;
        while (true) {
            int i5 = i + i4;
            if (i5 == com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence)) {
                byte[] bArr = new byte[6];
                int[] iArr = new int[6];
                int h = h(fArr, iArr, Integer.MAX_VALUE, bArr);
                int i6 = i(bArr);
                if (com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0) == h) {
                    return 0;
                }
                if (i6 == 1 && bArr[5] > 0) {
                    return 5;
                }
                if (i6 == 1 && bArr[4] > 0) {
                    return 4;
                }
                if (i6 == 1 && bArr[2] > 0) {
                    return 2;
                }
                if (i6 == 1 && bArr[3] > 0) {
                    return 3;
                }
                return 1;
            }
            char charAt = charSequence.charAt(i5);
            i4++;
            if (c(charAt)) {
                fArr[0] = com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 0) + 0.5f;
            } else if (d(charAt)) {
                fArr[0] = (float) Math.ceil(com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 0));
                fArr[0] = com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 0) + 2.0f;
            } else {
                fArr[0] = (float) Math.ceil(com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 0));
                fArr[0] = com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 0) + 1.0f;
            }
            if (j(charAt)) {
                fArr[1] = com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 1) + 0.6666667f;
            } else if (d(charAt)) {
                fArr[1] = com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 1) + 2.6666667f;
            } else {
                fArr[1] = com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 1) + 1.3333334f;
            }
            if (k(charAt)) {
                fArr[2] = com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 2) + 0.6666667f;
            } else if (d(charAt)) {
                fArr[2] = com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 2) + 2.6666667f;
            } else {
                fArr[2] = com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 2) + 1.3333334f;
            }
            if (l(charAt)) {
                fArr[3] = com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 3) + 0.6666667f;
            } else if (d(charAt)) {
                fArr[3] = com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 3) + 4.3333335f;
            } else {
                fArr[3] = com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 3) + 3.3333333f;
            }
            if (n(charAt)) {
                fArr[4] = com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 4) + 0.75f;
            } else if (d(charAt)) {
                fArr[4] = com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 4) + 4.25f;
            } else {
                fArr[4] = com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 4) + 3.25f;
            }
            if (o(charAt)) {
                i3 = 5;
                fArr[5] = com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 5) + 4.0f;
            } else {
                i3 = 5;
                fArr[5] = com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, 5) + 1.0f;
            }
            if (i4 >= 4) {
                int[] iArr2 = new int[6];
                byte[] bArr2 = new byte[6];
                h(fArr, iArr2, Integer.MAX_VALUE, bArr2);
                int i7 = i(bArr2);
                if (com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 0) < com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, i3) && com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 0) < com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 1) && com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 0) < com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 2) && com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 0) < com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 3) && com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 0) < com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 4)) {
                    return 0;
                }
                if (com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 5) < com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 0) || bArr2[1] + bArr2[2] + bArr2[3] + bArr2[4] == 0) {
                    return 5;
                }
                if (i7 == 1 && bArr2[4] > 0) {
                    return 4;
                }
                if (i7 == 1 && bArr2[2] > 0) {
                    return 2;
                }
                if (i7 == 1 && bArr2[3] > 0) {
                    return 3;
                }
                if (com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 1) + 1 < com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 0) && com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 1) + 1 < com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 5) && com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 1) + 1 < com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 4) && com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 1) + 1 < com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 2)) {
                    if (com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 1) < com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 3)) {
                        return 1;
                    }
                    if (com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 1) == com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 3)) {
                        for (int i8 = i + i4 + 1; i8 < com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence); i8++) {
                            char charAt2 = charSequence.charAt(i8);
                            if (m(charAt2)) {
                                return 3;
                            }
                            if (!l(charAt2)) {
                                break;
                            }
                        }
                        return 1;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c(char c) {
        if (c >= '0' && c <= '9') {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean d(char c) {
        if (c >= 128 && c <= 255) {
            return true;
        }
        return false;
    }

    private static char g(char c, int i) {
        int i2 = c + ((i * 149) % 253) + 1;
        if (i2 > 254) {
            i2 -= 254;
        }
        return (char) i2;
    }

    private static boolean j(char c) {
        if (c != ' ' && ((c < '0' || c > '9') && (c < 'A' || c > 'Z'))) {
            return false;
        }
        return true;
    }

    private static boolean k(char c) {
        if (c != ' ' && ((c < '0' || c > '9') && (c < 'a' || c > 'z'))) {
            return false;
        }
        return true;
    }

    private static boolean m(char c) {
        if (c != '\r' && c != '*' && c != '>') {
            return false;
        }
        return true;
    }

    private static boolean n(char c) {
        if (c >= ' ' && c <= '^') {
            return true;
        }
        return false;
    }

    public static int e(CharSequence charSequence, int i) {
        int t = com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence);
        int i2 = 0;
        if (i < t) {
            char charAt = charSequence.charAt(i);
            while (c(charAt) && i < t) {
                i2++;
                i++;
                if (i < t) {
                    charAt = charSequence.charAt(i);
                }
            }
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void f(char c) {
        String hexString;
        throw new IllegalArgumentException("Illegal character: " + c + " (0x" + (com.xunmeng.pinduoduo.aop_defensor.i.b("0000", 0, 4 - com.xunmeng.pinduoduo.aop_defensor.l.m(hexString)) + Integer.toHexString(c)) + ')');
    }

    private static boolean l(char c) {
        if (!m(c) && c != ' ' && ((c < '0' || c > '9') && (c < 'A' || c > 'Z'))) {
            return false;
        }
        return true;
    }

    private static boolean o(char c) {
        return false;
    }
}
