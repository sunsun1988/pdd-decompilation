package com.xunmeng.pinduoduo.basekit.commonutil;

import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public final class a {
    private static char c = '=';
    private static byte[] d = new byte[TDnsSourceType.kDSourceSession];
    private static char[] e = new char[64];

    public static byte[] b(String str) {
        if (str == null) {
            return null;
        }
        char[] charArray = str.toCharArray();
        int i = i(charArray);
        if (i % 4 != 0) {
            return null;
        }
        int i2 = i / 4;
        if (i2 == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i2 * 3];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < i2 - 1) {
            int i6 = i4 + 1;
            char c2 = charArray[i4];
            if (h(c2)) {
                int i7 = i6 + 1;
                char c3 = charArray[i6];
                if (h(c3)) {
                    int i8 = i7 + 1;
                    char c4 = charArray[i7];
                    if (h(c4)) {
                        int i9 = i8 + 1;
                        char c5 = charArray[i8];
                        if (h(c5)) {
                            byte[] bArr2 = d;
                            byte b = bArr2[c2];
                            byte b2 = bArr2[c3];
                            byte b3 = bArr2[c4];
                            byte b4 = bArr2[c5];
                            int i10 = i5 + 1;
                            bArr[i5] = (byte) ((b << 2) | (b2 >> 4));
                            int i11 = i10 + 1;
                            bArr[i10] = (byte) (((b2 & 15) << 4) | ((b3 >> 2) & 15));
                            i5 = i11 + 1;
                            bArr[i11] = (byte) ((b3 << 6) | b4);
                            i3++;
                            i4 = i9;
                        }
                    }
                }
            }
            return null;
        }
        int i12 = i4 + 1;
        char c6 = charArray[i4];
        if (h(c6)) {
            int i13 = i12 + 1;
            char c7 = charArray[i12];
            if (h(c7)) {
                byte[] bArr3 = d;
                byte b5 = bArr3[c6];
                byte b6 = bArr3[c7];
                int i14 = i13 + 1;
                char c8 = charArray[i13];
                char c9 = charArray[i14];
                if (h(c8) && h(c9)) {
                    byte[] bArr4 = d;
                    byte b7 = bArr4[c8];
                    byte b8 = bArr4[c9];
                    int i15 = i5 + 1;
                    bArr[i5] = (byte) ((b5 << 2) | (b6 >> 4));
                    bArr[i15] = (byte) (((b6 & 15) << 4) | ((b7 >> 2) & 15));
                    bArr[i15 + 1] = (byte) (b8 | (b7 << 6));
                    return bArr;
                } else if (g(c8) && g(c9)) {
                    if ((b6 & 15) != 0) {
                        return null;
                    }
                    int i16 = i3 * 3;
                    byte[] bArr5 = new byte[i16 + 1];
                    System.arraycopy(bArr, 0, bArr5, 0, i16);
                    bArr5[i5] = (byte) ((b5 << 2) | (b6 >> 4));
                    return bArr5;
                } else if (g(c8) || !g(c9)) {
                    return null;
                } else {
                    byte b9 = d[c8];
                    if ((b9 & 3) != 0) {
                        return null;
                    }
                    int i17 = i3 * 3;
                    byte[] bArr6 = new byte[i17 + 2];
                    System.arraycopy(bArr, 0, bArr6, 0, i17);
                    bArr6[i5] = (byte) ((b5 << 2) | (b6 >> 4));
                    bArr6[i5 + 1] = (byte) (((b9 >> 2) & 15) | ((b6 & 15) << 4));
                    return bArr6;
                }
            }
            return null;
        }
        return null;
    }

    private static int i(char[] cArr) {
        if (cArr == null) {
            return 0;
        }
        int length = cArr.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (!f(cArr[i2])) {
                cArr[i] = cArr[i2];
                i++;
            }
        }
        return i;
    }

    static {
        int i;
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < 128; i4++) {
            d[i4] = -1;
        }
        for (int i5 = 90; i5 >= 65; i5--) {
            d[i5] = (byte) (i5 - 65);
        }
        int i6 = 122;
        while (true) {
            i = 26;
            if (i6 < 97) {
                break;
            }
            d[i6] = (byte) ((i6 - 97) + 26);
            i6--;
        }
        int i7 = 57;
        while (true) {
            i2 = 52;
            if (i7 < 48) {
                break;
            }
            d[i7] = (byte) ((i7 - 48) + 52);
            i7--;
        }
        byte[] bArr = d;
        bArr[43] = 62;
        bArr[47] = 63;
        for (int i8 = 0; i8 <= 25; i8++) {
            e[i8] = (char) (i8 + 65);
        }
        int i9 = 0;
        while (i <= 51) {
            e[i] = (char) (i9 + 97);
            i++;
            i9++;
        }
        while (i2 <= 61) {
            e[i2] = (char) (i3 + 48);
            i2++;
            i3++;
        }
        char[] cArr = e;
        cArr[62] = '+';
        cArr[63] = '/';
    }

    public static String a(byte[] bArr) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (bArr == null) {
            return null;
        }
        int length = bArr.length * 8;
        if (length == 0) {
            return com.pushsdk.a.d;
        }
        int i8 = length % 24;
        int i9 = length / 24;
        if (i8 != 0) {
            i = i9 + 1;
        } else {
            i = i9;
        }
        char[] cArr = new char[i * 4];
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < i9) {
            int i13 = i11 + 1;
            byte b = bArr[i11];
            int i14 = i13 + 1;
            byte b2 = bArr[i13];
            int i15 = i14 + 1;
            byte b3 = bArr[i14];
            byte b4 = (byte) (b2 & 15);
            byte b5 = (byte) (b & 3);
            if ((b & Byte.MIN_VALUE) == 0) {
                i5 = b >> 2;
            } else {
                i5 = (b >> 2) ^ 192;
            }
            byte b6 = (byte) i5;
            if ((b2 & Byte.MIN_VALUE) == 0) {
                i6 = b2 >> 4;
            } else {
                i6 = (b2 >> 4) ^ 240;
            }
            byte b7 = (byte) i6;
            if ((b3 & Byte.MIN_VALUE) == 0) {
                i7 = b3 >> 6;
            } else {
                i7 = (b3 >> 6) ^ 252;
            }
            int i16 = i12 + 1;
            char[] cArr2 = e;
            cArr[i12] = cArr2[b6];
            int i17 = i16 + 1;
            cArr[i16] = cArr2[(b5 << 4) | b7];
            int i18 = i17 + 1;
            cArr[i17] = cArr2[(b4 << 2) | ((byte) i7)];
            cArr[i18] = cArr2[b3 & 63];
            i10++;
            i12 = i18 + 1;
            i11 = i15;
        }
        if (i8 == 8) {
            byte b8 = bArr[i11];
            byte b9 = (byte) (b8 & 3);
            if ((b8 & Byte.MIN_VALUE) == 0) {
                i4 = b8 >> 2;
            } else {
                i4 = (b8 >> 2) ^ 192;
            }
            int i19 = i12 + 1;
            char[] cArr3 = e;
            cArr[i12] = cArr3[(byte) i4];
            int i20 = i19 + 1;
            cArr[i19] = cArr3[b9 << 4];
            char c2 = c;
            cArr[i20] = c2;
            cArr[i20 + 1] = c2;
        } else if (i8 == 16) {
            byte b10 = bArr[i11];
            byte b11 = bArr[i11 + 1];
            byte b12 = (byte) (b11 & 15);
            byte b13 = (byte) (b10 & 3);
            if ((b10 & Byte.MIN_VALUE) == 0) {
                i2 = b10 >> 2;
            } else {
                i2 = (b10 >> 2) ^ 192;
            }
            byte b14 = (byte) i2;
            if ((b11 & Byte.MIN_VALUE) == 0) {
                i3 = b11 >> 4;
            } else {
                i3 = (b11 >> 4) ^ 240;
            }
            int i21 = i12 + 1;
            char[] cArr4 = e;
            cArr[i12] = cArr4[b14];
            int i22 = i21 + 1;
            cArr[i21] = cArr4[((byte) i3) | (b13 << 4)];
            cArr[i22] = cArr4[b12 << 2];
            cArr[i22 + 1] = c;
        }
        return new String(cArr);
    }

    private static boolean f(char c2) {
        if (c2 != ' ' && c2 != '\r' && c2 != '\n' && c2 != '\t') {
            return false;
        }
        return true;
    }

    private static boolean g(char c2) {
        if (c2 == c) {
            return true;
        }
        return false;
    }

    private static boolean h(char c2) {
        if (c2 < 128 && d[c2] != -1) {
            return true;
        }
        return false;
    }
}
