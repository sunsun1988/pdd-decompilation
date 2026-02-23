package com.xunmeng.pinduoduo.m2.core.a;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.m2.core.ah;
import com.xunmeng.pinduoduo.m2.core.ar;
import com.xunmeng.pinduoduo.m2.m2function.M2Error;
import java.util.Locale;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class k {
    public static void b(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        ar.n(1, fVar);
        if (n.aF != 10 && n.aF != 7) {
            ah n2 = ar.n(0, fVar);
            ah n3 = ar.n(1, fVar);
            if (n2.aF == 7) {
                ar.k(fVar);
                return;
            }
            String a2 = com.xunmeng.el.v8.c.g.a(n2);
            int bt = n3.bt();
            if (bt < a2.length() && bt >= 0) {
                ar.c(a2.charAt(bt), fVar);
                return;
            } else {
                ar.d(Double.NaN, fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void c(com.xunmeng.el.v8.core.f fVar) {
        String str;
        ah n = ar.n(0, fVar);
        ah n2 = ar.n(1, fVar);
        int m = ar.m(fVar);
        if (n.aF == 7) {
            ar.k(fVar);
            return;
        }
        String a2 = com.xunmeng.el.v8.c.g.a(n);
        if (TextUtils.isEmpty(a2)) {
            ar.c(-1L, fVar);
            return;
        }
        double d = 0.0d;
        if (m >= 3) {
            d = ar.n(2, fVar).br();
            str = com.xunmeng.el.v8.c.g.a(n2);
        } else if (m >= 2) {
            str = com.xunmeng.el.v8.c.g.a(n2);
        } else {
            str = com.pushsdk.a.d;
        }
        if (d > a2.length()) {
            ar.c(-1L, fVar);
        } else {
            ar.c(a2.indexOf(str, (int) d), fVar);
        }
    }

    public static void d(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        ar.n(1, fVar);
        if (n.aF != 10 && n.aF != 7) {
            if (ar.m(fVar) > 2) {
                ar.n(2, fVar);
            }
            ah n2 = ar.n(0, fVar);
            ah n3 = ar.n(1, fVar);
            int m = ar.m(fVar);
            if (m > 2) {
                ar.n(2, fVar);
            }
            if (n2.aF == 7) {
                ar.k(fVar);
                return;
            } else if (m != 2) {
                ar.c(-1L, fVar);
                return;
            } else {
                int c = com.xunmeng.el.v8.c.g.c(com.xunmeng.el.v8.c.g.a(n2), com.xunmeng.el.v8.c.g.a(n3));
                if (c > 0) {
                    ar.c(1L, fVar);
                    return;
                } else if (c < 0) {
                    ar.c(-1L, fVar);
                    return;
                } else {
                    ar.c(0L, fVar);
                    return;
                }
            }
        }
        ar.k(fVar);
    }

    public static void e(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        if (n.aF != 10 && n.aF != 7) {
            ah n2 = ar.n(0, fVar);
            if (n2.aF == 7) {
                ar.k(fVar);
                return;
            } else {
                ar.e(com.xunmeng.el.v8.c.g.a(n2).toLowerCase(), fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void f(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        if (n.aF != 10 && n.aF != 7) {
            if (ar.m(fVar) > 1) {
                ar.n(1, fVar);
            }
            ah n2 = ar.n(0, fVar);
            int m = ar.m(fVar);
            ah ahVar = null;
            if (m > 1) {
                ahVar = ar.n(1, fVar);
            }
            if (n2.aF == 7) {
                ar.k(fVar);
                return;
            }
            String a2 = com.xunmeng.el.v8.c.g.a(n2);
            Locale locale = Locale.getDefault();
            if (m >= 2) {
                locale = new Locale(com.xunmeng.el.v8.c.g.a(ahVar));
            }
            ar.e(a2.toLowerCase(locale), fVar);
            return;
        }
        ar.k(fVar);
    }

    public static void g(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        if (n.aF != 10 && n.aF != 7) {
            ah n2 = ar.n(0, fVar);
            if (n2.aF == 7) {
                ar.k(fVar);
                return;
            } else {
                ar.e(com.xunmeng.el.v8.c.g.a(n2).toUpperCase(), fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void h(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        if (n.aF != 10 && n.aF != 7) {
            if (ar.m(fVar) > 1) {
                ar.n(1, fVar);
            }
            ah n2 = ar.n(0, fVar);
            int m = ar.m(fVar);
            ah ahVar = null;
            if (m > 1) {
                ahVar = ar.n(1, fVar);
            }
            if (n2.aF == 7) {
                ar.k(fVar);
                return;
            }
            String a2 = com.xunmeng.el.v8.c.g.a(n2);
            Locale locale = Locale.getDefault();
            if (m >= 2) {
                locale = new Locale(com.xunmeng.el.v8.c.g.a(ahVar));
            }
            ar.e(a2.toUpperCase(locale), fVar);
            return;
        }
        ar.k(fVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void i(com.xunmeng.el.v8.core.f r12) {
        /*
            r0 = 0
            com.xunmeng.pinduoduo.m2.core.ah r1 = com.xunmeng.pinduoduo.m2.core.ar.n(r0, r12)
            r2 = 1
            com.xunmeng.pinduoduo.m2.core.ar.n(r2, r12)
            int r3 = r1.aF
            r4 = 10
            if (r3 == r4) goto Lb7
            int r1 = r1.aF
            r3 = 7
            if (r1 != r3) goto L16
            goto Lb7
        L16:
            int r1 = com.xunmeng.pinduoduo.m2.core.ar.m(r12)
            r4 = 2
            if (r1 <= r4) goto L20
            com.xunmeng.pinduoduo.m2.core.ar.n(r4, r12)
        L20:
            com.xunmeng.pinduoduo.m2.core.ah r1 = com.xunmeng.pinduoduo.m2.core.ar.n(r0, r12)
            com.xunmeng.pinduoduo.m2.core.ah r2 = com.xunmeng.pinduoduo.m2.core.ar.n(r2, r12)
            int r5 = com.xunmeng.pinduoduo.m2.core.ar.m(r12)
            r6 = 0
            if (r5 <= r4) goto L33
            com.xunmeng.pinduoduo.m2.core.ah r6 = com.xunmeng.pinduoduo.m2.core.ar.n(r4, r12)
        L33:
            int r7 = r1.aF
            if (r7 != r3) goto L3b
            com.xunmeng.pinduoduo.m2.core.ar.k(r12)
            return
        L3b:
            java.lang.String r1 = com.xunmeng.el.v8.c.g.a(r1)
            int r7 = r1.length()
            r8 = 3
            r9 = 2147483647(0x7fffffff, float:NaN)
            r10 = 4746794007244308480(0x41dfffffffc00000, double:2.147483647E9)
            if (r5 < r8) goto L68
            int r8 = r6.aF
            if (r8 == r3) goto L68
            double r6 = r6.br()
            boolean r8 = java.lang.Double.isNaN(r6)
            if (r8 == 0) goto L5e
            r7 = 0
            goto L68
        L5e:
            int r8 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r8 <= 0) goto L66
            r7 = 2147483647(0x7fffffff, float:NaN)
            goto L68
        L66:
            int r6 = (int) r6
            r7 = r6
        L68:
            if (r5 < r4) goto L80
            int r4 = r2.aF
            if (r4 == r3) goto L80
            double r2 = r2.br()
            boolean r4 = java.lang.Double.isNaN(r2)
            if (r4 == 0) goto L79
            goto L80
        L79:
            int r4 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r4 <= 0) goto L7e
            goto L81
        L7e:
            int r9 = (int) r2
            goto L81
        L80:
            r9 = 0
        L81:
            int r2 = java.lang.Math.max(r9, r0)
            int r3 = r1.length()
            int r2 = java.lang.Math.min(r2, r3)
            int r0 = java.lang.Math.max(r7, r0)
            int r3 = r1.length()
            int r0 = java.lang.Math.min(r0, r3)
            int r3 = r1.length()
            if (r3 != 0) goto La5
            java.lang.String r0 = ""
            com.xunmeng.pinduoduo.m2.core.ar.e(r0, r12)
            return
        La5:
            if (r2 <= r0) goto Laf
            java.lang.String r0 = r1.substring(r0, r2)
            com.xunmeng.pinduoduo.m2.core.ar.e(r0, r12)
            return
        Laf:
            java.lang.String r0 = r1.substring(r2, r0)
            com.xunmeng.pinduoduo.m2.core.ar.e(r0, r12)
            return
        Lb7:
            com.xunmeng.pinduoduo.m2.core.ar.k(r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.m2.core.a.k.i(com.xunmeng.el.v8.core.f):void");
    }

    public static void j(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        ar.n(1, fVar);
        if (n.aF != 10 && n.aF != 7) {
            ah n2 = ar.n(0, fVar);
            ah n3 = ar.n(1, fVar);
            if (n2.aF == 7) {
                ar.k(fVar);
                return;
            }
            String a2 = com.xunmeng.el.v8.c.g.a(n2);
            double br = n3.br();
            if (br < a2.length() && br >= 0.0d) {
                ar.c(a2.codePointAt((int) br), fVar);
                return;
            } else {
                ar.k(fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void k(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        int i = n.aJ;
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = ((ah) n.aE[i2]).bt() & 65535;
        }
        ar.e(new String(iArr, 0, i), fVar);
    }

    public static void l(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        int i = n.aJ;
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int bt = ((ah) n.aE[i2]).bt();
            if (Character.isValidCodePoint(bt)) {
                iArr[i2] = bt;
            } else {
                M2Error.f(fVar, 1, "Invalid code point " + bt);
            }
        }
        ar.e(new String(iArr, 0, i), fVar);
    }

    public static void m(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        if (n.aF != 10 && n.aF != 7) {
            ar.c(ar.n(0, fVar).aO().length(), fVar);
        } else {
            ar.k(fVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void n(com.xunmeng.el.v8.core.f r9) {
        /*
            r0 = 0
            com.xunmeng.pinduoduo.m2.core.ah r1 = com.xunmeng.pinduoduo.m2.core.ar.n(r0, r9)
            int r2 = r1.aF
            r3 = 10
            if (r2 == r3) goto Le8
            int r1 = r1.aF
            r2 = 7
            if (r1 != r2) goto L12
            goto Le8
        L12:
            int r1 = com.xunmeng.pinduoduo.m2.core.ar.m(r9)
            r3 = 2
            r4 = 1
            if (r1 <= r4) goto L22
            com.xunmeng.pinduoduo.m2.core.ar.n(r4, r9)
            if (r1 <= r3) goto L22
            com.xunmeng.pinduoduo.m2.core.ar.n(r3, r9)
        L22:
            com.xunmeng.pinduoduo.m2.core.ah r1 = com.xunmeng.pinduoduo.m2.core.ar.n(r0, r9)
            int r5 = com.xunmeng.pinduoduo.m2.core.ar.m(r9)
            r6 = 0
            if (r5 <= r4) goto L3a
            com.xunmeng.pinduoduo.m2.core.ah r7 = com.xunmeng.pinduoduo.m2.core.ar.n(r4, r9)
            if (r5 <= r3) goto L37
            com.xunmeng.pinduoduo.m2.core.ah r6 = com.xunmeng.pinduoduo.m2.core.ar.n(r3, r9)
        L37:
            r3 = r6
            r6 = r7
            goto L3b
        L3a:
            r3 = r6
        L3b:
            int r7 = r1.aF
            if (r7 != r2) goto L43
            com.xunmeng.pinduoduo.m2.core.ar.k(r9)
            return
        L43:
            java.lang.String r1 = com.xunmeng.el.v8.c.g.a(r1)
            if (r5 <= r4) goto Ld8
            int r7 = r6.aF
            if (r7 != r2) goto L4f
            goto Ld8
        L4f:
            java.lang.Object r4 = r6.az
            boolean r4 = r4 instanceof com.xunmeng.el.v8.function.q
            if (r4 == 0) goto L5c
            java.lang.Object r4 = r6.az
            com.xunmeng.el.v8.function.q r4 = (com.xunmeng.el.v8.function.q) r4
            java.util.regex.Pattern r4 = r4.f2874a
            goto L68
        L5c:
            java.lang.String r4 = com.xunmeng.el.v8.c.g.a(r6)
            java.lang.String r4 = com.xunmeng.el.v8.function.j.f(r4)
            java.util.regex.Pattern r4 = java.util.regex.Pattern.compile(r4)
        L68:
            r6 = 3
            r7 = 2147483647(0x7fffffff, float:NaN)
            if (r5 < r6) goto L86
            int r5 = r3.aF
            if (r5 == r2) goto L86
            double r2 = r3.br()
            boolean r5 = java.lang.Double.isNaN(r2)
            if (r5 == 0) goto L7e
            r2 = 0
            goto L89
        L7e:
            r5 = 0
            int r8 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r8 < 0) goto L86
            int r2 = (int) r2
            goto L89
        L86:
            r2 = 2147483647(0x7fffffff, float:NaN)
        L89:
            java.lang.String r3 = r4.pattern()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto Lb8
            int r3 = r1.length()
            int r2 = java.lang.Math.min(r3, r2)
            com.xunmeng.pinduoduo.m2.core.ah r3 = com.xunmeng.pinduoduo.m2.core.ah.bf(r2, r9)
        L9f:
            if (r0 >= r2) goto Lb4
            com.xunmeng.pinduoduo.m2.core.ah r4 = new com.xunmeng.pinduoduo.m2.core.ah
            char r5 = r1.charAt(r0)
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r4.<init>(r5)
            r3.bN(r4)
            int r0 = r0 + 1
            goto L9f
        Lb4:
            com.xunmeng.pinduoduo.m2.core.ar.h(r3, r9)
            goto Ld7
        Lb8:
            java.lang.String[] r1 = r4.split(r1, r7)
            int r3 = r1.length
            int r2 = java.lang.Math.min(r3, r2)
            com.xunmeng.pinduoduo.m2.core.ah r3 = com.xunmeng.pinduoduo.m2.core.ah.bf(r2, r9)
        Lc5:
            if (r0 >= r2) goto Ld4
            com.xunmeng.pinduoduo.m2.core.ah r4 = new com.xunmeng.pinduoduo.m2.core.ah
            r5 = r1[r0]
            r4.<init>(r5)
            r3.bN(r4)
            int r0 = r0 + 1
            goto Lc5
        Ld4:
            com.xunmeng.pinduoduo.m2.core.ar.h(r3, r9)
        Ld7:
            return
        Ld8:
            com.xunmeng.pinduoduo.m2.core.ah r0 = com.xunmeng.pinduoduo.m2.core.ah.bf(r4, r9)
            com.xunmeng.pinduoduo.m2.core.ah r2 = new com.xunmeng.pinduoduo.m2.core.ah
            r2.<init>(r1)
            r0.bN(r2)
            com.xunmeng.pinduoduo.m2.core.ar.h(r0, r9)
            return
        Le8:
            com.xunmeng.pinduoduo.m2.core.ar.k(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.m2.core.a.k.n(com.xunmeng.el.v8.core.f):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b1 A[LOOP:0: B:54:0x00af->B:55:0x00b1, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void o(com.xunmeng.el.v8.core.f r10, com.xunmeng.pinduoduo.lego.v8.core.c r11) {
        /*
            r11 = 0
            com.xunmeng.pinduoduo.m2.core.ah r0 = com.xunmeng.pinduoduo.m2.core.ar.n(r11, r10)
            int r1 = r0.aF
            r2 = 10
            if (r1 == r2) goto Ld2
            int r0 = r0.aF
            r1 = 7
            if (r0 != r1) goto L12
            goto Ld2
        L12:
            int r0 = com.xunmeng.pinduoduo.m2.core.ar.m(r10)
            r2 = 2
            r3 = 1
            if (r0 <= r3) goto L22
            com.xunmeng.pinduoduo.m2.core.ar.n(r3, r10)
            if (r0 <= r2) goto L22
            com.xunmeng.pinduoduo.m2.core.ar.n(r2, r10)
        L22:
            com.xunmeng.pinduoduo.m2.core.ah r0 = com.xunmeng.pinduoduo.m2.core.ar.n(r11, r10)
            int r4 = com.xunmeng.pinduoduo.m2.core.ar.m(r10)
            r5 = 0
            if (r4 <= r3) goto L3a
            com.xunmeng.pinduoduo.m2.core.ah r6 = com.xunmeng.pinduoduo.m2.core.ar.n(r3, r10)
            if (r4 <= r2) goto L37
            com.xunmeng.pinduoduo.m2.core.ah r5 = com.xunmeng.pinduoduo.m2.core.ar.n(r2, r10)
        L37:
            r2 = r5
            r5 = r6
            goto L3b
        L3a:
            r2 = r5
        L3b:
            int r6 = r0.aF
            if (r6 != r1) goto L43
            com.xunmeng.pinduoduo.m2.core.ar.k(r10)
            return
        L43:
            java.lang.String r0 = com.xunmeng.el.v8.c.g.a(r0)
            if (r4 <= r3) goto Lc2
            int r6 = r5.aF
            if (r6 != r1) goto L4f
            goto Lc2
        L4f:
            r6 = 3
            r7 = 2147483647(0x7fffffff, float:NaN)
            if (r4 < r6) goto L6d
            int r4 = r2.aF
            if (r4 == r1) goto L6d
            double r1 = r2.br()
            boolean r4 = java.lang.Double.isNaN(r1)
            if (r4 == 0) goto L65
            r1 = 0
            goto L70
        L65:
            r8 = 0
            int r4 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r4 < 0) goto L6d
            int r1 = (int) r1
            goto L70
        L6d:
            r1 = 2147483647(0x7fffffff, float:NaN)
        L70:
            java.lang.String r2 = r5.aO()
            java.lang.String r2 = com.xunmeng.el.v8.function.j.f(r2)
            java.lang.String r4 = ""
            boolean r4 = r4.equals(r2)
            if (r4 == 0) goto L81
            r7 = 0
        L81:
            java.lang.String[] r0 = r0.split(r2, r7)
            int r2 = r0.length
            int r5 = android.os.Build.VERSION.SDK_INT
            r6 = 28
            if (r5 <= r6) goto L9f
            com.xunmeng.pinduoduo.lego.dependency.j r5 = com.xunmeng.pinduoduo.lego.dependency.a.g()
            android.app.Application r5 = r5.l()
            android.content.pm.ApplicationInfo r5 = r5.getApplicationInfo()
            int r5 = r5.targetSdkVersion
            if (r5 > r6) goto L9d
            goto L9f
        L9d:
            r5 = 0
            goto La0
        L9f:
            r5 = 1
        La0:
            if (r5 == 0) goto La7
            if (r4 == 0) goto La7
            if (r2 <= 0) goto La7
            r11 = 1
        La7:
            int r1 = java.lang.Math.min(r2, r1)
            com.xunmeng.pinduoduo.m2.core.ah r2 = com.xunmeng.pinduoduo.m2.core.ah.bf(r1, r10)
        Laf:
            if (r11 >= r1) goto Lbe
            com.xunmeng.pinduoduo.m2.core.ah r3 = new com.xunmeng.pinduoduo.m2.core.ah
            r4 = r0[r11]
            r3.<init>(r4)
            r2.bN(r3)
            int r11 = r11 + 1
            goto Laf
        Lbe:
            com.xunmeng.pinduoduo.m2.core.ar.h(r2, r10)
            return
        Lc2:
            com.xunmeng.pinduoduo.m2.core.ah r11 = com.xunmeng.pinduoduo.m2.core.ah.bf(r3, r10)
            com.xunmeng.pinduoduo.m2.core.ah r1 = new com.xunmeng.pinduoduo.m2.core.ah
            r1.<init>(r0)
            r11.bN(r1)
            com.xunmeng.pinduoduo.m2.core.ar.h(r11, r10)
            return
        Ld2:
            com.xunmeng.pinduoduo.m2.core.ar.k(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.m2.core.a.k.o(com.xunmeng.el.v8.core.f, com.xunmeng.pinduoduo.lego.v8.core.c):void");
    }

    public static void s(com.xunmeng.el.v8.core.f fVar) {
        ar.e(ar.n(0, fVar).az.toString(), fVar);
    }

    public static void p(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) == 0) {
            ar.e(com.pushsdk.a.d, fVar);
            return;
        }
        ah n = ar.n(0, fVar);
        n.f17245a = fVar.af().l(fVar);
        ar.e(com.xunmeng.el.v8.c.g.a(n), fVar);
    }

    public static void q(com.xunmeng.el.v8.core.f fVar) {
        ar.h(fVar.af().l(fVar), fVar);
    }

    public static void r(com.xunmeng.el.v8.core.f fVar) {
        ar.h(fVar.af().m(fVar), fVar);
    }

    public static void a() {
    }
}
