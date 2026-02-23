package com.xunmeng.pinduoduo.net_base.hera.a;

import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006a, code lost:
        if (r11 != 3) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] a(java.lang.String r16) {
        /*
            r0 = 4
            byte[] r0 = new byte[r0]
            int r1 = com.xunmeng.pinduoduo.aop_defensor.l.m(r16)
            r2 = 0
            if (r1 == 0) goto L93
            r3 = 15
            if (r1 > r3) goto L93
            r3 = 0
            r9 = r3
            r7 = 0
            r8 = 1
            r11 = 0
        L14:
            r12 = 3
            r13 = 255(0xff, double:1.26E-321)
            if (r7 >= r1) goto L4f
            r15 = r16
            char r5 = r15.charAt(r7)
            r6 = 46
            if (r5 != r6) goto L3c
            if (r8 != 0) goto L3b
            int r5 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r5 < 0) goto L3b
            int r5 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r5 > 0) goto L3b
            if (r11 != r12) goto L30
            goto L3b
        L30:
            int r5 = r11 + 1
            long r9 = r9 & r13
            int r6 = (int) r9
            byte r6 = (byte) r6
            r0[r11] = r6
            r9 = r3
            r11 = r5
            r8 = 1
            goto L4c
        L3b:
            return r2
        L3c:
            r6 = 10
            int r5 = java.lang.Character.digit(r5, r6)
            if (r5 >= 0) goto L45
            return r2
        L45:
            r12 = 10
            long r9 = r9 * r12
            long r5 = (long) r5
            long r9 = r9 + r5
            r8 = 0
        L4c:
            int r7 = r7 + 1
            goto L14
        L4f:
            if (r8 != 0) goto L93
            int r1 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r1 < 0) goto L93
            r3 = 1
            int r1 = 4 - r11
            r5 = 8
            int r1 = r1 * 8
            long r3 = r3 << r1
            int r1 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r1 >= 0) goto L93
            r1 = 2
            if (r11 == 0) goto L6f
            r2 = 1
            if (r11 == r2) goto L79
            if (r11 == r1) goto L83
            if (r11 == r12) goto L6d
            goto L92
        L6d:
            r1 = 0
            goto L8b
        L6f:
            r2 = 24
            long r2 = r9 >> r2
            long r2 = r2 & r13
            int r3 = (int) r2
            byte r2 = (byte) r3
            r3 = 0
            r0[r3] = r2
        L79:
            r2 = 16
            long r2 = r9 >> r2
            long r2 = r2 & r13
            int r3 = (int) r2
            byte r2 = (byte) r3
            r3 = 1
            r0[r3] = r2
        L83:
            long r2 = r9 >> r5
            long r2 = r2 & r13
            int r3 = (int) r2
            byte r2 = (byte) r3
            r0[r1] = r2
            goto L6d
        L8b:
            long r1 = r9 >> r1
            long r1 = r1 & r13
            int r2 = (int) r1
            byte r1 = (byte) r2
            r0[r12] = r1
        L92:
            return r0
        L93:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.net_base.hera.a.d.a(java.lang.String):byte[]");
    }

    private static boolean g(byte[] bArr) {
        if (bArr.length < 16 || bArr[0] != 0 || bArr[1] != 0 || bArr[2] != 0 || bArr[3] != 0 || bArr[4] != 0 || bArr[5] != 0 || bArr[6] != 0 || bArr[7] != 0 || bArr[8] != 0 || bArr[9] != 0 || bArr[10] != -1 || bArr[11] != -1) {
            return false;
        }
        return true;
    }

    public static byte[] b(String str) {
        int i;
        byte[] a2;
        if (l.m(str) < 2) {
            return null;
        }
        char[] p = l.p(str);
        byte[] bArr = new byte[16];
        int length = p.length;
        int indexOf = str.indexOf("%");
        if (indexOf == length - 1) {
            return null;
        }
        if (indexOf != -1) {
            length = indexOf;
        }
        if (l.f(p, 0) == ':') {
            if (l.f(p, 1) != ':') {
                return null;
            }
            i = 1;
        } else {
            i = 0;
        }
        int i2 = i;
        int i3 = 0;
        boolean z = false;
        int i4 = -1;
        int i5 = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            int i6 = i + 1;
            char f = l.f(p, i);
            int digit = Character.digit(f, 16);
            if (digit != -1) {
                i3 = (i3 << 4) | digit;
                if (i3 > 65535) {
                    return null;
                }
                z = true;
            } else if (f != ':') {
                if (f != '.' || i5 + 4 > 16) {
                    return null;
                }
                String b = i.b(str, i2, length);
                int i7 = 0;
                int i8 = 0;
                while (true) {
                    int indexOf2 = b.indexOf(46, i7);
                    if (indexOf2 == -1) {
                        break;
                    }
                    i8++;
                    i7 = indexOf2 + 1;
                }
                if (i8 != 3 || (a2 = a(b)) == null) {
                    return null;
                }
                int i9 = 0;
                while (i9 < 4) {
                    bArr[i5] = a2[i9];
                    i9++;
                    i5++;
                }
                z = false;
            } else if (!z) {
                if (i4 != -1) {
                    return null;
                }
                i2 = i6;
                i4 = i5;
            } else if (i6 == length || i5 + 2 > 16) {
                return null;
            } else {
                int i10 = i5 + 1;
                bArr[i5] = (byte) ((i3 >> 8) & 255);
                i5 = i10 + 1;
                bArr[i10] = (byte) (i3 & 255);
                i2 = i6;
                i3 = 0;
                z = false;
            }
            i = i6;
        }
        if (z) {
            if (i5 + 2 > 16) {
                return null;
            }
            int i11 = i5 + 1;
            bArr[i5] = (byte) ((i3 >> 8) & 255);
            i5 = i11 + 1;
            bArr[i11] = (byte) (i3 & 255);
        }
        if (i4 != -1) {
            int i12 = i5 - i4;
            if (i5 == 16) {
                return null;
            }
            for (int i13 = 1; i13 <= i12; i13++) {
                int i14 = (i4 + i12) - i13;
                bArr[16 - i13] = bArr[i14];
                bArr[i14] = 0;
            }
            i5 = 16;
        }
        if (i5 != 16) {
            return null;
        }
        byte[] f2 = f(bArr);
        if (f2 != null) {
            return f2;
        }
        return bArr;
    }

    public static boolean c(String str) {
        if (str != null && a(str) != null) {
            return true;
        }
        return false;
    }

    public static boolean d(String str) {
        if (str != null && b(str) != null) {
            return true;
        }
        return false;
    }

    public static boolean e(String str) {
        if (!c(str) && !d(str)) {
            return false;
        }
        return true;
    }

    private static byte[] f(byte[] bArr) {
        if (g(bArr)) {
            byte[] bArr2 = new byte[4];
            System.arraycopy(bArr, 12, bArr2, 0, 4);
            return bArr2;
        }
        return null;
    }
}
