package com.xunmeng.pinduoduo.m2.core.a;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.m2.core.ah;
import com.xunmeng.pinduoduo.m2.core.ar;
import com.xunmeng.pinduoduo.m2.m2function.M2Error;
import java.math.RoundingMode;
import java.text.DecimalFormat;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h {
    public static void A(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        if (n.aF != 10 && n.aF != 7) {
            if (ar.m(fVar) > 1) {
                ar.n(1, fVar);
            }
            double br = ar.n(0, fVar).br();
            if (Double.isNaN(br)) {
                ar.e("NaN", fVar);
                return;
            } else if (br == Double.POSITIVE_INFINITY) {
                ar.e("Infinity", fVar);
                return;
            } else if (br == Double.NEGATIVE_INFINITY) {
                ar.e("-Infinity", fVar);
                return;
            } else {
                if (ar.m(fVar) > 1) {
                    ah n2 = ar.n(1, fVar);
                    if (n2.aF != 7) {
                        int bt = n2.bt();
                        if (bt > 100 || bt < 0) {
                            M2Error.f(fVar, 1, "toFixed() fractionDigits argument must be between 0 and 100");
                        }
                        if (bt > 0) {
                            StringBuilder sb = new StringBuilder("0.");
                            for (int i = 0; i < bt; i++) {
                                sb.append("0");
                            }
                            ar.e(new DecimalFormat(sb.toString()).format(br), fVar);
                            return;
                        }
                    }
                }
                ar.e(Math.round(br) + com.pushsdk.a.d, fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void B(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        int i = 10;
        if (n.aF != 10 && n.aF != 7) {
            if (ar.m(fVar) > 1) {
                ar.n(1, fVar);
            }
            ah n2 = ar.n(0, fVar);
            double br = n2.br();
            if (ar.m(fVar) >= 2) {
                ah n3 = ar.n(1, fVar);
                if (n3.aF != 7) {
                    i = n3.bt();
                }
            }
            if (i > 36 || i < 2) {
                M2Error.f(fVar, 1, "toString() radix argument must be between 2 and 36");
            }
            if (n2.aF == 4) {
                ar.e(Long.toString(n2.aC, i), fVar);
                return;
            } else if (Double.isNaN(br)) {
                ar.e("NaN", fVar);
                return;
            } else if (br == Double.POSITIVE_INFINITY) {
                ar.e("Infinity", fVar);
                return;
            } else if (br == Double.NEGATIVE_INFINITY) {
                ar.e("-Infinity", fVar);
                return;
            } else if (br % 1.0d == 0.0d) {
                ar.e(Long.toString((long) br, i), fVar);
                return;
            } else {
                ar.e(Double.toString(br), fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void C(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        if (n.aF != 10 && n.aF != 7) {
            if (ar.m(fVar) > 1) {
                ar.n(1, fVar);
            }
            double br = ar.n(0, fVar).br();
            if (Double.isNaN(br)) {
                ar.e("NaN", fVar);
                return;
            } else if (br == Double.POSITIVE_INFINITY) {
                ar.e("Infinity", fVar);
                return;
            } else if (br == Double.NEGATIVE_INFINITY) {
                ar.e("-Infinity", fVar);
                return;
            } else {
                D(br);
                if (ar.m(fVar) >= 2) {
                    ah n2 = ar.n(1, fVar);
                    if (n2.aF != 7) {
                        int bt = n2.bt();
                        if (bt < 1 || bt > 100) {
                            M2Error.f(fVar, 1, "toPrecision() precision argument must be between 1 and 100");
                        }
                        if (br == 0.0d) {
                            ar.e(String.format("%." + (bt - 1) + com.xunmeng.pinduoduo.app_album.album.adapter.f.j, Double.valueOf(br)), fVar);
                            return;
                        }
                        StringBuilder sb = new StringBuilder("0");
                        if (bt != 1) {
                            sb.append(".");
                            for (int i = 0; i < bt - 1; i++) {
                                sb.append("0");
                            }
                        }
                        sb.append("E0");
                        String format = new DecimalFormat(sb.toString()).format(br);
                        if (Math.abs(br) < Math.pow(10.0d, bt) && (br <= -1.0E-6d || br >= 1.0E-6d)) {
                            int parseInt = (bt - Integer.parseInt(format.split("E")[1])) - 1;
                            StringBuilder sb2 = new StringBuilder("0");
                            if (parseInt != 0) {
                                sb2.append(".");
                                for (int i2 = 0; i2 < parseInt; i2++) {
                                    sb2.append("0");
                                }
                            }
                            ar.e(new DecimalFormat(sb2.toString()).format(br), fVar);
                            return;
                        }
                        StringBuilder sb3 = new StringBuilder(format.replace("E", "e"));
                        if (sb3.indexOf("e-") == -1) {
                            sb3.insert(sb3.indexOf("e") + 1, "+");
                        }
                        ar.e(sb3.toString(), fVar);
                        return;
                    }
                }
                ar.e(D(br), fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void n(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        if (n.aF != 4 && n.aF != 3) {
            try {
                ar.d(Double.parseDouble(n.toString()), fVar);
                return;
            } catch (Exception unused) {
                ar.d(Double.NaN, fVar);
                return;
            }
        }
        ar.d(n.br(), fVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x004b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void p(com.xunmeng.el.v8.core.f r8) {
        /*
            r0 = 0
            com.xunmeng.pinduoduo.m2.core.ah r1 = com.xunmeng.pinduoduo.m2.core.ar.n(r0, r8)
            int r2 = r1.aF
            r3 = 4
            if (r2 == r3) goto L7c
            int r2 = r1.aF
            r3 = 3
            if (r2 != r3) goto L11
            goto L7c
        L11:
            java.lang.String r1 = r1.toString()
            int r2 = com.xunmeng.pinduoduo.m2.core.ar.m(r8)
            r3 = 2
            r4 = 16
            r5 = 1
            r6 = 10
            if (r2 < r3) goto L30
            com.xunmeng.pinduoduo.m2.core.ah r2 = com.xunmeng.pinduoduo.m2.core.ar.n(r5, r8)
            int r2 = com.xunmeng.el.v8.core.d.b(r2)
            if (r2 == 0) goto L30
            if (r2 == r4) goto L2e
            goto L33
        L2e:
            r0 = 1
            goto L33
        L30:
            r0 = 1
            r2 = 10
        L33:
            if (r0 == 0) goto L46
            java.lang.String r0 = "^[\\+\\-]?0[xX]"
            java.lang.String r3 = ""
            java.lang.String r0 = r1.replaceAll(r0, r3)
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L45
            r1 = r0
            goto L47
        L45:
            r1 = r0
        L46:
            r4 = r2
        L47:
            r2 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            if (r4 != r6) goto L70
            double r4 = java.lang.Double.parseDouble(r1)     // Catch: java.lang.Exception -> L6c
            r6 = 4890909195324358656(0x43e0000000000000, double:9.223372036854776E18)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 >= 0) goto L68
            double r4 = java.lang.Double.parseDouble(r1)     // Catch: java.lang.Exception -> L6c
            r6 = -4332462841530417152(0xc3e0000000000000, double:-9.223372036854776E18)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 <= 0) goto L68
            double r0 = java.lang.Double.parseDouble(r1)     // Catch: java.lang.Exception -> L6c
            long r0 = (long) r0     // Catch: java.lang.Exception -> L6c
            com.xunmeng.pinduoduo.m2.core.ar.c(r0, r8)     // Catch: java.lang.Exception -> L6c
            goto L6b
        L68:
            com.xunmeng.pinduoduo.m2.core.ar.d(r2, r8)     // Catch: java.lang.Exception -> L6c
        L6b:
            return
        L6c:
            com.xunmeng.pinduoduo.m2.core.ar.d(r2, r8)
            return
        L70:
            long r0 = java.lang.Long.parseLong(r1, r4)     // Catch: java.lang.Exception -> L78
            com.xunmeng.pinduoduo.m2.core.ar.c(r0, r8)     // Catch: java.lang.Exception -> L78
            goto L7b
        L78:
            com.xunmeng.pinduoduo.m2.core.ar.d(r2, r8)
        L7b:
            return
        L7c:
            int r0 = r1.bt()
            long r0 = (long) r0
            com.xunmeng.pinduoduo.m2.core.ar.c(r0, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.m2.core.a.h.p(com.xunmeng.el.v8.core.f):void");
    }

    public static void q(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        if (n.aF != 10 && n.aF != 7) {
            if (ar.m(fVar) > 1) {
                ar.n(1, fVar);
            }
            double br = ar.n(0, fVar).br();
            if (Double.isNaN(br)) {
                ar.e("NaN", fVar);
                return;
            } else if (br == Double.POSITIVE_INFINITY) {
                ar.e("Infinity", fVar);
                return;
            } else if (br == Double.NEGATIVE_INFINITY) {
                ar.e("-Infinity", fVar);
                return;
            } else {
                StringBuilder sb = new StringBuilder("0");
                if (ar.m(fVar) >= 2) {
                    ah n2 = ar.n(1, fVar);
                    if (n2.aF != 7) {
                        int bt = n2.bt();
                        if (bt >= 0) {
                            if (bt != 0) {
                                sb.append(".");
                                for (int i = 0; i < bt; i++) {
                                    sb.append("0");
                                }
                            }
                            sb.append("E0");
                        }
                    } else {
                        sb.append(".####################E0");
                    }
                }
                DecimalFormat decimalFormat = new DecimalFormat(sb.toString());
                decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
                StringBuilder sb2 = new StringBuilder(decimalFormat.format(br).replace("E", "e"));
                if (sb2.indexOf("e-") == -1) {
                    sb2.insert(sb2.indexOf("e") + 1, "+");
                }
                ar.e(sb2.toString(), fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void r(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        if (n.aF != 10 && n.aF != 7) {
            if (ar.m(fVar) > 1) {
                ar.n(1, fVar);
            }
            double br = ar.n(0, fVar).br();
            if (Double.isNaN(br)) {
                ar.e("NaN", fVar);
                return;
            } else if (br == Double.POSITIVE_INFINITY) {
                ar.e("Infinity", fVar);
                return;
            } else if (br == Double.NEGATIVE_INFINITY) {
                ar.e("-Infinity", fVar);
                return;
            } else {
                String D = D(br);
                if (ar.m(fVar) >= 2) {
                    ah n2 = ar.n(1, fVar);
                    if (n2.aF != 7) {
                        int bt = n2.bt();
                        if (bt >= 1 && bt <= 100) {
                            if (br == 0.0d) {
                                ar.e(String.format("%." + (bt - 1) + com.xunmeng.pinduoduo.app_album.album.adapter.f.j, Double.valueOf(br)), fVar);
                                return;
                            }
                            StringBuilder sb = new StringBuilder("0");
                            if (bt != 1) {
                                sb.append(".");
                                for (int i = 0; i < bt - 1; i++) {
                                    sb.append("0");
                                }
                            }
                            sb.append("E0");
                            String format = new DecimalFormat(sb.toString()).format(br);
                            if (Math.abs(br) < Math.pow(10.0d, bt) && (br <= -1.0E-6d || br >= 1.0E-6d)) {
                                int parseInt = (bt - Integer.parseInt(format.split("E")[1])) - 1;
                                StringBuilder sb2 = new StringBuilder("0");
                                if (parseInt != 0) {
                                    sb2.append(".");
                                    for (int i2 = 0; i2 < parseInt; i2++) {
                                        sb2.append("0");
                                    }
                                }
                                ar.e(new DecimalFormat(sb2.toString()).format(br), fVar);
                                return;
                            }
                            StringBuilder sb3 = new StringBuilder(format.replace("E", "e"));
                            if (sb3.indexOf("e-") == -1) {
                                sb3.insert(sb3.indexOf("e") + 1, "+");
                            }
                            ar.e(sb3.toString(), fVar);
                            return;
                        }
                        ar.e(D, fVar);
                        return;
                    }
                }
                ar.e(D(br), fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void s(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        int i = 10;
        if (n.aF != 10 && n.aF != 7) {
            if (ar.m(fVar) > 1) {
                ar.n(1, fVar);
            }
            ah n2 = ar.n(0, fVar);
            if (ar.m(fVar) >= 2) {
                ah n3 = ar.n(1, fVar);
                if (n3.aF != 7) {
                    i = n3.bt();
                }
            }
            if (n2.aF == 4) {
                ar.e(Long.toString(n2.aC, i), fVar);
                return;
            }
            double br = n2.br();
            if (Double.isNaN(br)) {
                ar.e("NaN", fVar);
                return;
            } else if (br == Double.POSITIVE_INFINITY) {
                ar.e("Infinity", fVar);
                return;
            } else if (br == Double.NEGATIVE_INFINITY) {
                ar.e("-Infinity", fVar);
                return;
            } else if (br % 1.0d == 0.0d) {
                ar.e(Long.toString((long) br, i), fVar);
                return;
            } else {
                ar.e(Double.toString(br), fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void t(com.xunmeng.el.v8.core.f fVar) {
        int bt;
        ah n = ar.n(0, fVar);
        if (n.aF != 10 && n.aF != 7) {
            if (ar.m(fVar) > 1) {
                ar.n(1, fVar);
            }
            double br = ar.n(0, fVar).br();
            if (Double.isNaN(br)) {
                ar.e("NaN", fVar);
                return;
            } else if (br == Double.POSITIVE_INFINITY) {
                ar.e("Infinity", fVar);
                return;
            } else if (br == Double.NEGATIVE_INFINITY) {
                ar.e("-Infinity", fVar);
                return;
            } else {
                if (ar.m(fVar) > 1) {
                    ah n2 = ar.n(1, fVar);
                    if (n2.aF != 7 && (bt = n2.bt()) > 0) {
                        StringBuilder sb = new StringBuilder("0.");
                        for (int i = 0; i < bt; i++) {
                            sb.append("0");
                        }
                        ar.e(new DecimalFormat(sb.toString()).format(br), fVar);
                        return;
                    }
                }
                ar.e(Math.round(br) + com.pushsdk.a.d, fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void u(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        if (n.aF == 2) {
            double d = 0.0d;
            try {
                d = Double.valueOf(n.aO()).doubleValue();
            } catch (Exception unused) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073Sr", "0");
            }
            ar.d(d, fVar);
            return;
        }
        ar.d(n.br(), fVar);
    }

    public static void w(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        if (n.az instanceof Double) {
            ar.d(((Double) n.az).doubleValue(), fVar);
        } else if (n.az instanceof Long) {
            ar.c(((Long) n.az).longValue(), fVar);
        }
    }

    public static void z(com.xunmeng.el.v8.core.f fVar) {
        ah n = ar.n(0, fVar);
        if (n.aF != 10 && n.aF != 7) {
            if (ar.m(fVar) > 1) {
                ar.n(1, fVar);
            }
            double br = ar.n(0, fVar).br();
            if (Double.isNaN(br)) {
                ar.e("NaN", fVar);
                return;
            } else if (br == Double.POSITIVE_INFINITY) {
                ar.e("Infinity", fVar);
                return;
            } else if (br == Double.NEGATIVE_INFINITY) {
                ar.e("-Infinity", fVar);
                return;
            } else {
                StringBuilder sb = new StringBuilder("0");
                if (ar.m(fVar) >= 2) {
                    ah n2 = ar.n(1, fVar);
                    if (n2.aF != 7) {
                        int bt = n2.bt();
                        if (bt > 100 || bt < 0) {
                            M2Error.f(fVar, 1, "toExponential() fractionDigits argument must be between 0 and 100");
                        }
                        if (bt >= 0) {
                            if (bt != 0) {
                                sb.append(".");
                                for (int i = 0; i < bt; i++) {
                                    sb.append("0");
                                }
                            }
                            sb.append("E0");
                        }
                    } else {
                        sb.append(".####################E0");
                    }
                }
                DecimalFormat decimalFormat = new DecimalFormat(sb.toString());
                decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
                StringBuilder sb2 = new StringBuilder(decimalFormat.format(br).replace("E", "e"));
                if (sb2.indexOf("e-") == -1) {
                    sb2.insert(sb2.indexOf("e") + 1, "+");
                }
                ar.e(sb2.toString(), fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    private static String D(double d) {
        if (d % 1.0d == 0.0d) {
            return String.format("%d", Integer.valueOf((int) d));
        }
        return Double.toString(d);
    }

    public static void g(com.xunmeng.el.v8.core.f fVar) {
        ar.d(Math.pow(2.0d, 53.0d) - 1.0d, fVar);
    }

    public static void i(com.xunmeng.el.v8.core.f fVar) {
        ar.d(-(Math.pow(2.0d, 53.0d) - 1.0d), fVar);
    }

    public static void j(com.xunmeng.el.v8.core.f fVar) {
        ar.d(Double.MIN_VALUE, fVar);
    }

    public static void k(com.xunmeng.el.v8.core.f fVar) {
        ar.d(Double.NaN, fVar);
    }

    public static void l(com.xunmeng.el.v8.core.f fVar) {
        ar.d(Double.NEGATIVE_INFINITY, fVar);
    }

    public static void m(com.xunmeng.el.v8.core.f fVar) {
        ar.d(Double.POSITIVE_INFINITY, fVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
        if (r2 == null) goto L111;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void o(com.xunmeng.el.v8.core.f r26) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.m2.core.a.h.o(com.xunmeng.el.v8.core.f):void");
    }

    public static void x(com.xunmeng.el.v8.core.f fVar) {
        ah bf = ah.bf(8, fVar);
        bf.bN(new ah(2.220446049250313E-16d));
        bf.bN(new ah(9007199254740991L));
        bf.bN(new ah(Double.MAX_VALUE));
        bf.bN(new ah(-9007199254740991L));
        bf.bN(new ah(Double.MIN_VALUE));
        bf.bN(new ah(Double.NaN));
        bf.bN(new ah(Double.NEGATIVE_INFINITY));
        bf.bN(new ah(Double.POSITIVE_INFINITY));
        ar.h(bf, fVar);
    }

    public static void b(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) == 0) {
            ar.f(false, fVar);
            return;
        }
        ah n = ar.n(0, fVar);
        if (n.bw() && !Double.isNaN(n.br())) {
            ar.f(!Double.isInfinite(n.br()), fVar);
        } else {
            ar.f(false, fVar);
        }
    }

    public static boolean c(double d) {
        if (Double.isNaN(d)) {
            return false;
        }
        return !Double.isInfinite(d);
    }

    public static void d(com.xunmeng.el.v8.core.f fVar) {
        boolean z = false;
        if (ar.m(fVar) == 0) {
            ar.f(false, fVar);
            return;
        }
        ah n = ar.n(0, fVar);
        if (n.aF == 4) {
            if (n.aC % 1 == 0) {
                z = true;
            }
            ar.f(z, fVar);
        } else if (n.aF == 3) {
            if (n.aB % 1.0d == 0.0d) {
                z = true;
            }
            ar.f(z, fVar);
        } else {
            ar.f(false, fVar);
        }
    }

    public static void e(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) == 0) {
            ar.f(false, fVar);
        } else {
            ar.f(Double.isNaN(ar.n(0, fVar).br()), fVar);
        }
    }

    public static void f(com.xunmeng.el.v8.core.f fVar) {
        boolean z = false;
        if (ar.m(fVar) == 0) {
            ar.f(false, fVar);
            return;
        }
        ah n = ar.n(0, fVar);
        if (n.aF == 4) {
            double bu = n.bu();
            if (bu >= (-(Math.pow(2.0d, 53.0d) - 1.0d)) && bu <= Math.pow(2.0d, 53.0d) - 1.0d) {
                z = true;
            }
            ar.f(z, fVar);
            return;
        }
        if (n.aF == 3) {
            double br = n.br();
            if (br % 1.0d == 0.0d) {
                if (br >= (-(Math.pow(2.0d, 53.0d) - 1.0d)) && br <= Math.pow(2.0d, 53.0d) - 1.0d) {
                    z = true;
                }
                ar.f(z, fVar);
                return;
            }
        }
        ar.f(false, fVar);
    }

    public static void v(com.xunmeng.el.v8.core.f fVar) throws Exception {
        ar.h(fVar.af().i(fVar), fVar);
    }

    public static void y(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) < 2) {
            ar.k(fVar);
            return;
        }
        ah n = ar.n(0, fVar);
        ah n2 = ar.n(1, fVar);
        if (n.aF == 4 && n2.aF == 4) {
            ar.c(n.aC + n2.aC, fVar);
        } else {
            ar.d(n.br() + n2.br(), fVar);
        }
    }

    public static void h(com.xunmeng.el.v8.core.f fVar) {
        ar.d(Double.MAX_VALUE, fVar);
    }

    public static void a() {
    }
}
