package com.xunmeng.pinduoduo.m2.core;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.m2.core.af;
import com.xunmeng.pinduoduo.m2.core.ak;
import com.xunmeng.pinduoduo.popup.highlayer.model.CompleteModel;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class at {

    /* renamed from: a  reason: collision with root package name */
    static int[] f17261a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -3, -1, -1, -5, -6, -1, -1, -7, -8, -11, -1, 62, -1, -4, -2, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -9, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -10, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    static int b = 9;
    static int c = 7;
    static int d = 8;
    static int e = 44;
    static int f = 48;
    private static ah[] r = new ah[0];
    private static final int[] s = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -2, -1, -4, -1, -5, -1, -1, -4, -1, -1, -1, 62, -1, -3, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -6, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    private static final double[] t = {1.0d, 10.0d, 100.0d, 1000.0d, 10000.0d, 100000.0d, 1000000.0d, 1.0E7d, 1.0E8d, 1.0E9d, 1.0E10d, 1.0E11d, 1.0E12d, 1.0E13d, 1.0E14d, 1.0E15d, 1.0E16d, 1.0E17d, 1.0E18d, 1.0E19d, 1.0E20d, 1.0E21d, 1.0E22d, 9.999999999999999E22d, 1.0E24d, 1.0E25d, 1.0E26d, 1.0E27d, 1.0E28d, 1.0E29d, 1.0E30d, 1.0E31d, 1.0E32d, 1.0E33d, 1.0E34d, 1.0E35d, 1.0E36d, 1.0E37d, 1.0E38d, 1.0E39d, 1.0E40d, 1.0E41d, 1.0E42d, 1.0E43d, 1.0E44d, 1.0E45d, 1.0E46d, 1.0E47d, 1.0E48d, 1.0E49d, 1.0E50d, 1.0E51d, 1.0E52d, 1.0E53d, 1.0E54d, 1.0E55d, 1.0E56d, 1.0E57d, 1.0E58d, 1.0E59d, 1.0E60d, 1.0E61d, 1.0E62d, 1.0E63d};

    private static int A(char[] cArr, int i, int[] iArr) {
        int i2;
        int i3 = iArr[0];
        int i4 = 0;
        while (i3 < i) {
            char c2 = cArr[i3];
            int i5 = s[c2];
            if (i5 < 0) {
                if (c2 == ' ') {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                iArr[0] = i3 + i2;
                return i4;
            }
            i4 = (i4 << 6) + i5;
            i3++;
        }
        iArr[0] = i3;
        return i4;
    }

    public static void m(af afVar, char[] cArr, int i, int i2, boolean z) {
        boolean z2;
        if (z) {
            while (i < i2 && cArr[i] != '[') {
                i++;
            }
            if (i < i2 && cArr[i] == '[') {
                z2 = true;
            } else {
                z2 = false;
            }
            h(z2, "proto is incomplete, and should start with [");
            ah[] y = y(cArr, i2, new int[]{i});
            afVar.c = y;
            afVar.h = y.length;
            return;
        }
        h(i < i2, "proto is incomplete");
        ah v = v(new a(cArr, i, i2));
        afVar.c = (ah[]) v.bL(r);
        afVar.h = v.aJ;
    }

    public static int q(char[] cArr) {
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= cArr.length) {
                break;
            }
            int i3 = f17261a[cArr[i] & 255];
            if (i3 >= 0) {
                i2 = (i2 << 6) + i3;
                i++;
            } else if (i3 == -3) {
            }
        }
        return i2;
    }

    private static ah x(char[] cArr, int i, int i2) {
        long j;
        int i3 = i;
        while (i3 < i2) {
            try {
                if (cArr[i3] == '.') {
                    break;
                }
                i3++;
            } catch (Exception unused) {
                throw new IllegalStateException("非法base64编码 " + String.valueOf(cArr, i, i2));
            }
        }
        if (i3 == i2) {
            return new ah(w(cArr, i, i3));
        }
        long w = w(cArr, i, i3);
        if (i3 < i2) {
            j = w(cArr, i3 + 1, i2);
        } else {
            j = 0;
        }
        double d2 = w;
        double pow = Math.pow(10.0d, j);
        Double.isNaN(d2);
        return new ah(d2 / pow);
    }

    private static ah[] y(char[] cArr, int i, int[] iArr) {
        int i2;
        boolean z;
        int i3;
        iArr[0] = iArr[0] + 2;
        int A = A(cArr, i, iArr);
        ah[] ahVarArr = new ah[A];
        int i4 = 0;
        while (iArr[0] < i && i4 < A) {
            int[] iArr2 = s;
            switch (iArr2[cArr[iArr[0]]]) {
                case CompleteModel.TYPE_SDK_TOKEN_CHANGE /* -6 */:
                    i2 = i4 + 1;
                    ahVarArr[i4] = new ah(y(cArr, i, iArr), true);
                    break;
                case CompleteModel.TYPE_SDK_HOST_INVISIBLE /* -5 */:
                    iArr[0] = iArr[0] + 1;
                    if (iArr[0] < i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    h(z, "$ literval is not complete");
                    int i5 = iArr2[cArr[iArr[0]]];
                    if (i5 != 0) {
                        if (i5 != 1) {
                            if (i5 != 2) {
                                i3 = i4 + 1;
                                ahVarArr[i4] = ah.bn();
                            } else {
                                i3 = i4 + 1;
                                ahVarArr[i4] = ah.bm();
                            }
                        } else {
                            i3 = i4 + 1;
                            ahVarArr[i4] = ah.bo();
                        }
                    } else {
                        i3 = i4 + 1;
                        ahVarArr[i4] = ah.bp();
                    }
                    i4 = i3;
                    iArr[0] = iArr[0] + 1;
                    continue;
                case CompleteModel.TYPE_SDK_HOST_DESTROY /* -4 */:
                    iArr[0] = iArr[0] + 2;
                    int A2 = A(cArr, i, iArr);
                    ahVarArr[i4] = new ah(new String(cArr, iArr[0], A2));
                    iArr[0] = iArr[0] + A2 + 1;
                    i4++;
                    continue;
                case -3:
                    iArr[0] = iArr[0] + 1;
                    i2 = i4 + 1;
                    ahVarArr[i4] = z(cArr, i, iArr, true);
                    break;
                case -2:
                    iArr[0] = iArr[0] + 1;
                    continue;
                case -1:
                    throw new IllegalStateException("illegal charactor");
                default:
                    i2 = i4 + 1;
                    ahVarArr[i4] = z(cArr, i, iArr, false);
                    break;
            }
            i4 = i2;
        }
        h(i4 >= A, "array literval is not complete");
        return ahVarArr;
    }

    private static ah z(char[] cArr, int i, int[] iArr, boolean z) {
        boolean z2;
        int i2 = iArr[0];
        long j = 0;
        while (i2 < i) {
            char c2 = cArr[i2];
            int[] iArr2 = s;
            int i3 = iArr2[c2];
            if (i3 >= 0) {
                j = (j << 6) + i3;
                i2++;
            } else if (c2 == '.') {
                int i4 = i2 + 1;
                if (i4 < i) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                h(z2, "float literal is not complete");
                if (z) {
                    j = -j;
                }
                double d2 = j;
                double d3 = t[iArr2[cArr[i4]]];
                Double.isNaN(d2);
                iArr[0] = i4 + 1;
                return new ah(d2 / d3);
            } else {
                iArr[0] = i2;
                if (z) {
                    j = -j;
                }
                return new ah(j);
            }
        }
        iArr[0] = i2;
        if (z) {
            j = -j;
        }
        return new ah(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        int f17262a;
        char[] b;
        int c;
        int d;
        int e;

        private a(char[] cArr, int i, int i2) {
            this.b = cArr;
            this.f17262a = i;
            this.c = i2;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public String f17263a;
        public char[] b;
        public int c;
        public int d;
        public int e;
        public af[] f;
        public int[] g;
        public final int h;
        public final String i;

        public b(String str, char[] cArr, int i, String str2) throws Exception {
            boolean z;
            this.f17263a = str;
            this.b = cArr;
            int length = str.length();
            this.c = length;
            this.h = i;
            this.i = str2;
            if (cArr[0] == '[') {
                z = true;
            } else {
                z = false;
            }
            at.h(z, "array should start with [");
            int i2 = 2;
            int i3 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                int i4 = i2 + 1;
                char c = cArr[i2];
                int i5 = at.f17261a[c & 255];
                if (i5 >= 0) {
                    i3 = (i3 << 6) + i5;
                } else if (c == ' ') {
                    i2 = i4;
                    break;
                } else {
                    at.h(false, "illegal number");
                }
                i2 = i4;
            }
            int[] iArr = new int[i3];
            int i6 = 0;
            while (i6 < i3 && i2 < length) {
                int i7 = 0;
                while (true) {
                    if (i2 < length) {
                        int i8 = i2 + 1;
                        char c2 = cArr[i2];
                        int i9 = at.f17261a[c2 & 255];
                        if (i9 >= 0) {
                            i7 = (i7 << 6) + i9;
                        } else if (c2 == ' ') {
                            i2 = i8;
                            break;
                        } else {
                            at.h(false, "illegal number");
                        }
                        i2 = i8;
                    }
                }
                iArr[i6] = i7;
                i6++;
            }
            at.h(i6 == i3, "illegal array size");
            this.g = iArr;
            this.d = i2;
            int length2 = iArr.length;
            this.e = length2;
            this.f = new af[length2];
        }
    }

    public static void g(af afVar, char[] cArr, int i, int i2) {
        boolean z;
        boolean z2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        int ceil;
        boolean z5;
        int i6;
        boolean z6;
        int i7;
        boolean z7;
        int i8;
        afVar.f17252a = new int[(afVar.k * 4) + 4];
        afVar.f17252a[(afVar.k * 4) + 3] = 0;
        afVar.f17252a[(afVar.k * 4) + 2] = 2;
        afVar.f17252a[(afVar.k * 4) + 1] = 0;
        afVar.f17252a[afVar.k * 4] = d;
        int i9 = i + i2;
        int i10 = i;
        int i11 = 0;
        int i12 = 0;
        while (i10 < i9) {
            char c2 = cArr[i10];
            if (c2 != ' ') {
                if (c2 != '(') {
                    if (c2 != '[') {
                        if (c2 != '{') {
                            int min = Math.min(i10 + 11, i9);
                            StringBuilder sb = new StringBuilder();
                            for (int max = Math.max(i10 - 10, i); max < min; max++) {
                                sb.append(cArr[max]);
                            }
                            String format = String.format("illegal character: template label is %s, start at %d, end at %d, illegal at %d, illegal character is %s, chars nearby are:%s", afVar.n.i, Integer.valueOf(i), Integer.valueOf(i9), Integer.valueOf(i10), Character.valueOf(cArr[i10]), sb.toString());
                            com.xunmeng.pinduoduo.lego.v8.utils.k.l(131101, format);
                            throw new RuntimeException(format);
                        }
                        i10++;
                        char c3 = cArr[i10];
                        if (f17261a[c3] >= 0) {
                            afVar.f17252a[i11] = c;
                        } else {
                            if (c3 == '{') {
                                afVar.f17252a[i11] = f;
                            } else if (c3 == '$') {
                                afVar.f17252a[i11] = e;
                            } else {
                                int min2 = Math.min(i10 + 11, i9);
                                StringBuilder sb2 = new StringBuilder();
                                for (int max2 = Math.max(i10 - 10, i); max2 < min2; max2++) {
                                    sb2.append(cArr[max2]);
                                }
                                String format2 = String.format("illegal character when {: template label is %s, start at %d, end at %d, illegal at %d, illegal character is %s, chars nearby are:%s", afVar.n.i, Integer.valueOf(i), Integer.valueOf(i9), Integer.valueOf(i10), Character.valueOf(c3), sb2.toString());
                                com.xunmeng.pinduoduo.lego.v8.utils.k.l(131101, format2);
                                throw new RuntimeException(format2);
                            }
                            i10++;
                        }
                        int i13 = 0;
                        while (true) {
                            if (i10 < i9) {
                                char c4 = cArr[i10];
                                int i14 = f17261a[c4];
                                if (i14 < 0) {
                                    if (c4 == ' ') {
                                        i10++;
                                    }
                                    i7 = i13;
                                    z6 = true;
                                } else {
                                    i13 = (i13 << 6) + i14;
                                    i10++;
                                }
                            } else {
                                z6 = false;
                                i7 = 0;
                                break;
                            }
                        }
                        if (z6) {
                            i13 = i7;
                        }
                        afVar.f17252a[i11 + 1] = i13;
                        int i15 = i11 + 4;
                        while (i10 < i9 && f17261a[cArr[i10]] >= 0) {
                            int i16 = 0;
                            while (true) {
                                if (i10 < i9) {
                                    char c5 = cArr[i10];
                                    int i17 = f17261a[c5];
                                    if (i17 < 0) {
                                        if (c5 == ' ') {
                                            i10++;
                                        }
                                        i8 = i16;
                                        z7 = true;
                                    } else {
                                        i16 = (i16 << 6) + i17;
                                        i10++;
                                    }
                                } else {
                                    z7 = false;
                                    i8 = 0;
                                    break;
                                }
                            }
                            if (z7) {
                                i16 = i8;
                            }
                            afVar.f17252a[i15] = i16;
                            i15++;
                        }
                        int i18 = (i15 - i11) - 4;
                        afVar.f17252a[i11 + 2] = i18;
                        double d2 = i18;
                        Double.isNaN(d2);
                        ceil = (int) Math.ceil(d2 / 4.0d);
                        afVar.f17252a[i11 + 3] = ceil;
                    } else {
                        i10++;
                        afVar.f17252a[i11] = b;
                        int i19 = 0;
                        while (true) {
                            if (i10 < i9) {
                                char c6 = cArr[i10];
                                int i20 = f17261a[c6];
                                if (i20 < 0) {
                                    if (c6 == ' ') {
                                        i10++;
                                    }
                                    i4 = i19;
                                    z3 = true;
                                } else {
                                    i19 = (i19 << 6) + i20;
                                    i10++;
                                }
                            } else {
                                z3 = false;
                                i4 = 0;
                                break;
                            }
                        }
                        if (z3) {
                            i19 = i4;
                        }
                        afVar.f17252a[i11 + 2] = i19;
                        int i21 = 0;
                        while (true) {
                            if (i10 < i9) {
                                char c7 = cArr[i10];
                                int i22 = f17261a[c7];
                                if (i22 < 0) {
                                    if (c7 == ' ') {
                                        i10++;
                                    }
                                    i5 = i21;
                                    z4 = true;
                                } else {
                                    i21 = (i21 << 6) + i22;
                                    i10++;
                                }
                            } else {
                                z4 = false;
                                i5 = 0;
                                break;
                            }
                        }
                        if (z4) {
                            i21 = i5;
                        }
                        afVar.f17252a[i11 + 1] = i21;
                        int i23 = i11 + 5;
                        while (i10 < i9 && f17261a[cArr[i10]] >= 0) {
                            int i24 = 0;
                            while (true) {
                                if (i10 < i9) {
                                    char c8 = cArr[i10];
                                    int i25 = f17261a[c8];
                                    if (i25 < 0) {
                                        if (c8 == ' ') {
                                            i10++;
                                        }
                                        i6 = i24;
                                        z5 = true;
                                    } else {
                                        i24 = (i24 << 6) + i25;
                                        i10++;
                                    }
                                } else {
                                    z5 = false;
                                    i6 = 0;
                                    break;
                                }
                            }
                            if (z5) {
                                i24 = i6;
                            }
                            afVar.f17252a[i23] = i24;
                            i23++;
                        }
                        int i26 = (i23 - i11) - 5;
                        afVar.f17252a[i11 + 3] = i26;
                        double d3 = i26 + 1;
                        Double.isNaN(d3);
                        ceil = (int) Math.ceil(d3 / 4.0d);
                        afVar.f17252a[i11 + 4] = ceil;
                    }
                    i11 += (ceil * 4) + 4;
                } else {
                    i10++;
                    while (i10 < i9) {
                        char c9 = cArr[i10];
                        if (f17261a[c9] < 0) {
                            if (c9 != '-') {
                                break;
                            }
                            i10++;
                            z = true;
                        } else {
                            z = false;
                        }
                        int i27 = 0;
                        while (true) {
                            if (i10 < i9) {
                                char c10 = cArr[i10];
                                int i28 = f17261a[c10];
                                if (i28 < 0) {
                                    if (c10 == ' ') {
                                        i10++;
                                    }
                                    i3 = i27;
                                    z2 = true;
                                } else {
                                    i27 = (i27 << 6) + i28;
                                    i10++;
                                }
                            } else {
                                z2 = false;
                                i3 = 0;
                                break;
                            }
                        }
                        if (z2) {
                            i27 = i3;
                        }
                        int[] iArr = afVar.f17252a;
                        int i29 = i11 + 1;
                        if (z) {
                            i27 = -i27;
                        }
                        iArr[i11] = i27;
                        i11 = i29;
                    }
                    i11 = i12 + 4;
                }
                i12 = i11;
            } else {
                i10++;
            }
        }
        char c11 = cArr[i10];
    }

    public static void h(boolean z, String str) {
        if (z) {
            return;
        }
        throw new RuntimeException(str);
    }

    public static af j(b bVar, int i, com.xunmeng.el.v8.core.f fVar) throws Exception {
        boolean z;
        if (i < bVar.e) {
            z = true;
        } else {
            z = false;
        }
        h(z, "proto idx out of bounds");
        if (bVar.f[i] == null) {
            if (fVar.r.c) {
                bg.g("0", 1032, 2, fVar.r);
            }
            bVar.f[i] = l(bVar, i, true, true);
            if (fVar.k.get(bVar.h)[i] == null) {
                ah ahVar = new ah();
                ak.a aVar = new ak.a();
                aVar.f17258a = fVar.l.get(fVar.d.f17259a.c.f17258a.n.h)[i];
                ahVar.az = aVar;
                ahVar.aF = 8;
                ahVar.f().g = 3;
                ahVar.b.d = 6;
                ahVar.f17245a = fVar.i.s();
                fVar.k.get(bVar.h)[i] = ahVar;
                ((ak.a) ahVar.az).f17258a = bVar.f[i];
            }
            if (fVar.r.c) {
                bg.g("0", 1032, 3, fVar.r);
            }
            ((ak.a) fVar.k.get(bVar.h)[i].az).f17258a = bVar.f[i];
        }
        return bVar.f[i];
    }

    public static af k(b bVar, int i, com.xunmeng.el.v8.core.f fVar) throws Exception {
        boolean z;
        if (i < bVar.e) {
            z = true;
        } else {
            z = false;
        }
        h(z, "proto idx out of bounds");
        if (bVar.f[i] == null) {
            if (fVar.r.c) {
                bg.g("0", 1032, 2, fVar.r);
            }
            bVar.f[i] = l(bVar, i, true, false);
            if (fVar.r.c) {
                bg.g("0", 1032, 3, fVar.r);
            }
        }
        return bVar.f[i];
    }

    public static af l(b bVar, int i, boolean z, boolean z2) throws Exception {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        int i2;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        char c2;
        int i3;
        int i4 = bVar.d + bVar.g[i];
        int i5 = bVar.c;
        if (i4 < i5) {
            z3 = true;
        } else {
            z3 = false;
        }
        h(z3, "proto start out of bounds");
        int i6 = i4 + 1;
        if (bVar.b[i4] == '[') {
            z4 = true;
        } else {
            z4 = false;
        }
        h(z4, "array should start with [");
        int i7 = i6 + 1;
        while (i7 < i5 && bVar.b[i7] != '[') {
            i7++;
        }
        af afVar = new af(bVar);
        if (i7 < i5) {
            z5 = true;
        } else {
            z5 = false;
        }
        h(z5, "proto is incomplete");
        int i8 = i7 + 1;
        if (bVar.b[i7] == '[') {
            z6 = true;
        } else {
            z6 = false;
        }
        h(z6, "array should start with [");
        int i9 = i8 + 1;
        int i10 = 0;
        while (true) {
            if (i9 >= i5) {
                break;
            }
            int i11 = i9 + 1;
            char c3 = bVar.b[i9];
            int i12 = f17261a[c3 & 255];
            if (i12 >= 0) {
                i10 = (i10 << 6) + i12;
            } else if (c3 == ' ') {
                i9 = i11;
                break;
            } else {
                h(false, "illegal number");
            }
            i9 = i11;
        }
        int[] iArr = new int[i10];
        int i13 = 0;
        while (i13 < i10 && i9 < i5) {
            int i14 = 0;
            while (true) {
                if (i9 < i5) {
                    int i15 = i9 + 1;
                    char c4 = bVar.b[i9];
                    int i16 = f17261a[c4 & 255];
                    if (i16 >= 0) {
                        i14 = (i14 << 6) + i16;
                    } else if (c4 == ' ') {
                        i9 = i15;
                        break;
                    } else {
                        h(false, "illegal number");
                    }
                    i9 = i15;
                }
            }
            iArr[i13] = i14;
            i13++;
        }
        if (i13 == i10) {
            z7 = true;
        } else {
            z7 = false;
        }
        h(z7, "illegal array size");
        if (i10 >= 3) {
            z8 = true;
        } else {
            z8 = false;
        }
        h(z8, "illegal meta size");
        afVar.e = iArr[0];
        afVar.k = iArr[1];
        afVar.f = iArr[2];
        afVar.g = 1;
        afVar.b = i;
        if (i9 < i5) {
            z9 = true;
        } else {
            z9 = false;
        }
        h(z9, "proto is incomplete");
        int i17 = i9 + 2;
        int i18 = 0;
        while (true) {
            if (i17 >= i5) {
                break;
            }
            int i19 = i17 + 1;
            char c5 = bVar.b[i17];
            int i20 = f17261a[c5 & 255];
            if (i20 >= 0) {
                i18 = (i18 << 6) + i20;
            } else if (c5 == ' ') {
                i17 = i19;
                break;
            } else {
                h(false, "illegal number");
            }
            i17 = i19;
        }
        if (z2) {
            i2 = 1;
            afVar.o = true;
            afVar.p = bVar.b;
            afVar.q = i17;
            afVar.r = i18;
        } else {
            i2 = 1;
            g(afVar, bVar.b, i17, i18);
        }
        int i21 = i17 + i18 + i2;
        if (i21 < i5) {
            z10 = true;
        } else {
            z10 = false;
        }
        h(z10, "proto is incomplete");
        if (i21 < i5) {
            z11 = true;
        } else {
            z11 = false;
        }
        h(z11, "proto is incomplete");
        int i22 = i21 + 1;
        if (bVar.b[i21] == '[') {
            z12 = true;
        } else {
            z12 = false;
        }
        h(z12, "array should start with [");
        int i23 = i22 + 1;
        int i24 = 0;
        while (true) {
            if (i23 >= i5) {
                break;
            }
            int i25 = i23 + 1;
            char c6 = bVar.b[i23];
            int i26 = f17261a[c6 & 255];
            if (i26 >= 0) {
                i24 = (i24 << 6) + i26;
            } else if (c6 == ' ') {
                i23 = i25;
                break;
            } else {
                h(false, "illegal number");
            }
            i23 = i25;
        }
        int[] iArr2 = new int[i24];
        int i27 = 0;
        while (i27 < i24 && i23 < i5) {
            int i28 = 0;
            while (true) {
                if (i23 < i5) {
                    int i29 = i23 + 1;
                    char c7 = bVar.b[i23];
                    int i30 = f17261a[c7 & 255];
                    if (i30 >= 0) {
                        i28 = (i28 << 6) + i30;
                    } else if (c7 == ' ') {
                        i23 = i29;
                        break;
                    } else {
                        h(false, "illegal number");
                    }
                    i23 = i29;
                }
            }
            iArr2[i27] = i28;
            i27++;
        }
        if (i27 == i24) {
            z13 = true;
        } else {
            z13 = false;
        }
        h(z13, "illegal array size");
        afVar.l = i24;
        afVar.m = iArr2;
        if (i23 < i5) {
            z14 = true;
        } else {
            z14 = false;
        }
        h(z14, "proto is incomplete");
        int i31 = i23 + 1;
        if (bVar.b[i23] == '[') {
            z15 = true;
        } else {
            z15 = false;
        }
        h(z15, "array should start with [");
        int i32 = i31 + 1;
        int i33 = 0;
        while (true) {
            if (i32 >= i5) {
                break;
            }
            int i34 = i32 + 1;
            char c8 = bVar.b[i32];
            int i35 = f17261a[c8 & 255];
            if (i35 >= 0) {
                i33 = (i33 << 6) + i35;
            } else if (c8 == ' ') {
                i32 = i34;
                break;
            } else {
                h(false, "illegal number");
            }
            i32 = i34;
        }
        int[] iArr3 = new int[i33];
        int i36 = i32;
        int i37 = 0;
        while (i37 < i33 && i36 < i5) {
            int i38 = i36;
            int i39 = 0;
            while (true) {
                if (i38 < i5) {
                    i3 = i38 + 1;
                    char c9 = bVar.b[i38];
                    int i40 = f17261a[c9 & 255];
                    if (i40 >= 0) {
                        i39 = (i39 << 6) + i40;
                    } else if (c9 == ' ') {
                        break;
                    } else {
                        h(false, "illegal number");
                    }
                    i38 = i3;
                } else {
                    i3 = i38;
                    break;
                }
            }
            iArr3[i37] = i39;
            i37++;
            i36 = i3;
        }
        h(i37 == i33, "illegal array size");
        int i41 = i33 / 2;
        afVar.i = i41;
        afVar.j = iArr3;
        afVar.d = new af.b[i41];
        for (int i42 = 0; i42 < i33; i42 += 2) {
            afVar.d[i42 / 2] = new af.b(afVar.j[i42], afVar.j[i42 + 1]);
        }
        if (z2) {
            afVar.o = true;
            afVar.s = i36;
            afVar.t = i5;
        } else if (z) {
            while (true) {
                if (i36 < i5) {
                    c2 = '[';
                    if (bVar.b[i36] == '[') {
                        break;
                    }
                    i36++;
                } else {
                    c2 = '[';
                    break;
                }
            }
            h(i36 < i5 && bVar.b[i36] == c2, "proto is incomplete, and should start with [");
            ah[] y = y(bVar.b, i5, new int[]{i36});
            afVar.c = y;
            afVar.h = y.length;
        } else {
            h(i36 < i5, "proto is incomplete");
            ah v = v(new a(bVar.b, i36, i5));
            afVar.c = (ah[]) v.bL(r);
            afVar.h = v.aJ;
        }
        return afVar;
    }

    public static b p(String str, com.xunmeng.el.v8.core.f fVar, String str2) {
        try {
            b i = i(str, fVar.f2822a.size(), str2);
            k(i, 0, fVar);
            fVar.f2822a.add(i);
            return i;
        } catch (Throwable th) {
            PLog.e("M2Parser", "m2 parse_template error", th);
            return null;
        }
    }

    private static void u(a aVar) {
        int i = aVar.f17262a;
        int i2 = aVar.f17262a;
        while (i < aVar.c && aVar.b[i] == ' ') {
            i++;
        }
        int i3 = i;
        while (i3 < aVar.c && aVar.b[i3] != ' ') {
            i3++;
        }
        aVar.f17262a = i3 + 1;
        aVar.d = i;
        aVar.e = i3;
    }

    private static long w(char[] cArr, int i, int i2) {
        boolean z;
        if (cArr[i] == '-') {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i++;
        }
        long j = 0;
        for (int i3 = i; i3 < i2; i3++) {
            int i4 = f17261a[cArr[i3] & 255];
            if (i4 >= 0) {
                j = (j << 6) + i4;
            } else {
                throw new IllegalStateException("非法base64编码" + String.valueOf(cArr, i, i2));
            }
        }
        if (z) {
            return -j;
        }
        return j;
    }

    public static b i(String str, int i, String str2) throws Exception {
        return new b(str, str.toCharArray(), i, str2);
    }

    public static Object[] n(String str) {
        Object aO;
        char[] charArray = str.toCharArray();
        ah v = v(new a(charArray, 0, charArray.length));
        Object[] objArr = new Object[v.aJ];
        for (int i = 0; i < v.aJ; i++) {
            ah ahVar = (ah) v.aE[i];
            if (ahVar.bw()) {
                aO = Integer.valueOf(ahVar.bt());
            } else {
                aO = ahVar.aO();
            }
            objArr[i] = aO;
        }
        return objArr;
    }

    public static ah o(String str) {
        char[] charArray = str.toCharArray();
        return v(new a(charArray, 0, charArray.length));
    }

    private static ah v(a aVar) {
        u(aVar);
        int i = aVar.d;
        int i2 = aVar.e;
        if ((aVar.b[i] == '\'' || aVar.b[i] == '\"') && i2 - i == 1) {
            u(aVar);
            int w = (int) w(aVar.b, aVar.d, aVar.e);
            if (aVar.f17262a + w <= aVar.c) {
                String str = new String(aVar.b, aVar.f17262a, w);
                aVar.f17262a += w;
                return new ah(str);
            }
            throw new IllegalStateException("越界、非法模版 " + aVar.f17262a);
        }
        if (aVar.b[i] == '[' && i2 - i == 1) {
            u(aVar);
            int w2 = (int) w(aVar.b, aVar.d, aVar.e);
            ah[] ahVarArr = new ah[w2];
            for (int i3 = 0; i3 < w2; i3++) {
                if (aVar.f17262a < aVar.c) {
                    ahVarArr[i3] = v(aVar);
                } else {
                    throw new IllegalStateException("越界、非法模版 " + aVar.f17262a);
                }
            }
            return new ah(ahVarArr, true);
        } else if (aVar.b[i] == '$') {
            switch (aVar.b[i + 1]) {
                case 'A':
                    return new ah(false);
                case 'B':
                    return new ah(true);
                case 'C':
                    return ah.bl();
                default:
                    return ah.bk();
            }
        } else {
            return x(aVar.b, i, i2);
        }
    }
}
