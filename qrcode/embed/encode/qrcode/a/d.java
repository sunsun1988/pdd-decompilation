package com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.a;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class d {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(b bVar) {
        return h(bVar, true) + h(bVar, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static boolean e(int i, int i2, int i3) {
        int i4;
        int i5;
        switch (i) {
            case 0:
                i3 += i2;
                i4 = i3 & 1;
                break;
            case 1:
                i4 = i3 & 1;
                break;
            case 2:
                i4 = i2 % 3;
                break;
            case 3:
                i4 = (i3 + i2) % 3;
                break;
            case 4:
                i3 /= 2;
                i2 /= 3;
                i3 += i2;
                i4 = i3 & 1;
                break;
            case 5:
                int i6 = i3 * i2;
                i4 = (i6 & 1) + (i6 % 3);
                break;
            case 6:
                int i7 = i3 * i2;
                i5 = (i7 & 1) + (i7 % 3);
                i4 = i5 & 1;
                break;
            case 7:
                i5 = ((i3 * i2) % 3) + ((i3 + i2) & 1);
                i4 = i5 & 1;
                break;
            default:
                throw new IllegalArgumentException("Invalid mask pattern: " + i);
        }
        return i4 == 0;
    }

    private static boolean f(byte[] bArr, int i, int i2) {
        int min = Math.min(i2, bArr.length);
        for (int max = Math.max(i, 0); max < min; max++) {
            if (bArr[max] == 1) {
                return false;
            }
        }
        return true;
    }

    private static boolean g(byte[][] bArr, int i, int i2, int i3) {
        int min = Math.min(i3, bArr.length);
        for (int max = Math.max(i2, 0); max < min; max++) {
            if (bArr[max][i] == 1) {
                return false;
            }
        }
        return true;
    }

    private static int h(b bVar, boolean z) {
        int b;
        int a2;
        byte b2;
        if (z) {
            b = bVar.a();
        } else {
            b = bVar.b();
        }
        if (z) {
            a2 = bVar.b();
        } else {
            a2 = bVar.a();
        }
        byte[][] d = bVar.d();
        int i = 0;
        for (int i2 = 0; i2 < b; i2++) {
            byte b3 = -1;
            int i3 = 0;
            for (int i4 = 0; i4 < a2; i4++) {
                if (z) {
                    b2 = d[i2][i4];
                } else {
                    b2 = d[i4][i2];
                }
                if (b2 == b3) {
                    i3++;
                } else {
                    if (i3 >= 5) {
                        i += (i3 - 5) + 3;
                    }
                    b3 = b2;
                    i3 = 1;
                }
            }
            if (i3 >= 5) {
                i += (i3 - 5) + 3;
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(b bVar) {
        byte[][] d = bVar.d();
        int b = bVar.b();
        int a2 = bVar.a();
        int i = 0;
        for (int i2 = 0; i2 < a2 - 1; i2++) {
            int i3 = 0;
            while (i3 < b - 1) {
                byte b2 = d[i2][i3];
                int i4 = i3 + 1;
                if (b2 == d[i2][i4]) {
                    int i5 = i2 + 1;
                    if (b2 == d[i5][i3] && b2 == d[i5][i4]) {
                        i++;
                    }
                }
                i3 = i4;
            }
        }
        return i * 3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int c(b bVar) {
        byte[][] d = bVar.d();
        int b = bVar.b();
        int a2 = bVar.a();
        int i = 0;
        for (int i2 = 0; i2 < a2; i2++) {
            for (int i3 = 0; i3 < b; i3++) {
                byte[] bArr = d[i2];
                int i4 = i3 + 6;
                if (i4 < b && bArr[i3] == 1 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 1 && bArr[i3 + 3] == 1 && bArr[i3 + 4] == 1 && bArr[i3 + 5] == 0 && bArr[i4] == 1 && (f(bArr, i3 - 4, i3) || f(bArr, i3 + 7, i3 + 11))) {
                    i++;
                }
                int i5 = i2 + 6;
                if (i5 < a2 && d[i2][i3] == 1 && d[i2 + 1][i3] == 0 && d[i2 + 2][i3] == 1 && d[i2 + 3][i3] == 1 && d[i2 + 4][i3] == 1 && d[i2 + 5][i3] == 0 && d[i5][i3] == 1 && (g(d, i3, i2 - 4, i2) || g(d, i3, i2 + 7, i2 + 11))) {
                    i++;
                }
            }
        }
        return i * 40;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int d(b bVar) {
        byte[][] d = bVar.d();
        int b = bVar.b();
        int a2 = bVar.a();
        int i = 0;
        for (int i2 = 0; i2 < a2; i2++) {
            byte[] bArr = d[i2];
            for (int i3 = 0; i3 < b; i3++) {
                if (bArr[i3] == 1) {
                    i++;
                }
            }
        }
        int a3 = bVar.a() * bVar.b();
        return ((Math.abs((i * 2) - a3) * 10) / a3) * 10;
    }
}
