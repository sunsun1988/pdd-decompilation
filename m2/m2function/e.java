package com.xunmeng.pinduoduo.m2.m2function;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.m2.core.ar;
import java.util.regex.Matcher;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    public static void b(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(1, fVar);
        if (n.aF == 7) {
            ar.k(fVar);
            return;
        }
        String a2 = com.xunmeng.el.v8.c.g.a(n);
        int d = com.xunmeng.el.v8.c.g.d(n2.br());
        if (d >= 0 && d < com.xunmeng.pinduoduo.aop_defensor.l.m(a2)) {
            ar.e(String.valueOf(a2.charAt(d)), fVar);
        } else {
            ar.e(com.pushsdk.a.d, fVar);
        }
    }

    public static void c(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF != 10 && n.aF != 7) {
            com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(0, fVar);
            if (n2.aF == 7) {
                ar.k(fVar);
                return;
            } else {
                ar.e(com.xunmeng.el.v8.c.g.a(n2), fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void d(com.xunmeng.el.v8.core.f fVar) {
        int i;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        ar.n(1, fVar);
        if (n.aF != 10 && n.aF != 7) {
            if (ar.m(fVar) > 2) {
                ar.n(2, fVar);
            }
            com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(0, fVar);
            com.xunmeng.pinduoduo.m2.core.ah n3 = ar.n(1, fVar);
            int m = ar.m(fVar);
            if (n2.aF == 7) {
                ar.k(fVar);
                return;
            }
            String a2 = com.xunmeng.el.v8.c.g.a(n2);
            String a3 = com.xunmeng.el.v8.c.g.a(n3);
            int m2 = com.xunmeng.pinduoduo.aop_defensor.l.m(a2);
            if (m >= 3) {
                double br = ar.n(2, fVar).br();
                if (!Double.isNaN(br) && br <= 2.147483647E9d) {
                    i = (int) br;
                } else {
                    i = Integer.MAX_VALUE;
                }
                m2 = Math.max(i, 0);
            }
            ar.c(a2.lastIndexOf(a3, m2), fVar);
            return;
        }
        ar.k(fVar);
    }

    public static void e(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF != 10 && n.aF != 7) {
            com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(0, fVar);
            if (n2.aF == 7) {
                ar.k(fVar);
                return;
            } else {
                ar.e(com.xunmeng.pinduoduo.aop_defensor.l.l(com.xunmeng.el.v8.c.g.a(n2)), fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void f(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah ahVar;
        int i = 0;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF != 10 && n.aF != 7) {
            int m = ar.m(fVar);
            if (m > 1) {
                ar.n(1, fVar);
                if (m > 2) {
                    ar.n(2, fVar);
                }
            }
            com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(0, fVar);
            int m2 = ar.m(fVar);
            com.xunmeng.pinduoduo.m2.core.ah ahVar2 = null;
            if (m2 > 1) {
                ahVar = ar.n(1, fVar);
            } else {
                ahVar = null;
            }
            if (m2 > 2) {
                ahVar2 = ar.n(2, fVar);
            }
            if (n2.aF == 7) {
                ar.k(fVar);
                return;
            }
            String a2 = com.xunmeng.el.v8.c.g.a(n2);
            int m3 = com.xunmeng.pinduoduo.aop_defensor.l.m(a2);
            int m4 = com.xunmeng.pinduoduo.aop_defensor.l.m(a2);
            if (m2 >= 3) {
                i = w(ahVar.br(), m3);
                m4 = w(ahVar2.br(), m3);
            } else if (m2 >= 2) {
                i = w(ahVar.br(), m3);
            }
            if (i >= m4) {
                ar.e(com.pushsdk.a.d, fVar);
                return;
            } else {
                ar.e(com.xunmeng.pinduoduo.aop_defensor.i.b(a2, i, m4), fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void g(com.xunmeng.el.v8.core.f fVar) {
        String str;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        ar.n(1, fVar);
        if (n.aF != 10 && n.aF != 7) {
            com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(0, fVar);
            com.xunmeng.pinduoduo.m2.core.ah n3 = ar.n(1, fVar);
            if (n2.aF == 7) {
                ar.k(fVar);
                return;
            }
            String a2 = com.xunmeng.el.v8.c.g.a(n2);
            if (ar.m(fVar) >= 2) {
                if (n3.az instanceof com.xunmeng.el.v8.function.q) {
                    Matcher matcher = ((com.xunmeng.el.v8.function.q) n3.az).f2874a.matcher(a2);
                    if (matcher.find()) {
                        ar.c(matcher.start(), fVar);
                        return;
                    } else {
                        ar.c(-1L, fVar);
                        return;
                    }
                }
                str = com.xunmeng.el.v8.c.g.a(n3);
            } else {
                str = com.pushsdk.a.d;
            }
            ar.c(a2.indexOf(str), fVar);
            return;
        }
        ar.k(fVar);
    }

    public static void h(com.xunmeng.el.v8.core.f fVar) {
        int i = 0;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(1, fVar);
        if (n.aF != 10 && n.aF != 7) {
            int m = ar.m(fVar);
            if (n.aF == 7) {
                ar.k(fVar);
                return;
            }
            String a2 = com.xunmeng.el.v8.c.g.a(n);
            com.xunmeng.pinduoduo.m2.core.ah bd = com.xunmeng.pinduoduo.m2.core.ah.bd(fVar);
            if (m >= 2) {
                if (n2.az instanceof com.xunmeng.el.v8.function.q) {
                    com.xunmeng.el.v8.function.q qVar = (com.xunmeng.el.v8.function.q) n2.az;
                    Matcher matcher = qVar.f2874a.matcher(a2);
                    if (qVar.b) {
                        while (matcher.find(i)) {
                            bd.bM(new com.xunmeng.pinduoduo.m2.core.ah(com.xunmeng.pinduoduo.aop_defensor.i.b(a2, matcher.start(), matcher.end())));
                            i = matcher.end();
                        }
                    } else if (matcher.find(qVar.c)) {
                        while (i < matcher.groupCount() + 1) {
                            bd.bM(new com.xunmeng.pinduoduo.m2.core.ah(matcher.group(i)));
                            i++;
                        }
                    }
                    if (bd.aJ != 0) {
                        ar.h(bd, fVar);
                        return;
                    }
                } else {
                    String a3 = com.xunmeng.el.v8.c.g.a(n2);
                    if (a2.contains(a3)) {
                        bd.bM(new com.xunmeng.pinduoduo.m2.core.ah(a3));
                        ar.h(bd, fVar);
                        return;
                    }
                }
            }
            ar.k(fVar);
            return;
        }
        ar.k(fVar);
    }

    public static void i(com.xunmeng.el.v8.core.f fVar) {
        String str;
        String replaceFirst;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        ar.n(1, fVar);
        ar.n(2, fVar);
        if (n.aF != 10 && n.aF != 7) {
            com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(0, fVar);
            com.xunmeng.pinduoduo.m2.core.ah n3 = ar.n(1, fVar);
            com.xunmeng.pinduoduo.m2.core.ah n4 = ar.n(2, fVar);
            if (n2.aF == 7) {
                ar.k(fVar);
                return;
            }
            int m = ar.m(fVar);
            String a2 = com.xunmeng.el.v8.c.g.a(n2);
            if (m <= 1) {
                ar.e(a2, fVar);
                return;
            }
            if (m >= 3) {
                str = com.xunmeng.el.v8.c.g.a(n4);
            } else {
                str = "undefine";
            }
            if (n3.az instanceof com.xunmeng.el.v8.function.q) {
                com.xunmeng.el.v8.function.q qVar = (com.xunmeng.el.v8.function.q) n3.az;
                Matcher matcher = qVar.f2874a.matcher(a2);
                if (qVar.b) {
                    replaceFirst = matcher.replaceAll(str);
                } else {
                    replaceFirst = matcher.replaceFirst(str);
                }
                ar.e(replaceFirst, fVar);
                return;
            }
            String a3 = com.xunmeng.el.v8.c.g.a(n3);
            int indexOf = a2.indexOf(a3);
            if (indexOf < 0) {
                ar.e(a2, fVar);
                return;
            }
            String replace = com.xunmeng.pinduoduo.aop_defensor.i.b(a2, 0, com.xunmeng.pinduoduo.aop_defensor.l.m(a3) + indexOf).replace(a3, str);
            String a4 = com.xunmeng.pinduoduo.aop_defensor.i.a(a2, indexOf + com.xunmeng.pinduoduo.aop_defensor.l.m(a3));
            ar.e(replace + a4, fVar);
            return;
        }
        ar.k(fVar);
    }

    public static void j(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF != 10 && n.aF != 7) {
            if (ar.n(0, fVar).aF == 7) {
                ar.k(fVar);
                return;
            }
            StringBuilder sb = new StringBuilder();
            int m = ar.m(fVar);
            for (int i = 0; i < m; i++) {
                sb.append(ar.n(i, fVar).toString());
            }
            ar.e(sb.toString(), fVar);
            return;
        }
        ar.k(fVar);
    }

    public static void k(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF != 10 && n.aF != 7) {
            com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(0, fVar);
            if (n2.aF == 7) {
                ar.k(fVar);
                return;
            } else {
                ar.e(m(com.xunmeng.el.v8.c.g.a(n2)), fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void l(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF != 10 && n.aF != 7) {
            com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(0, fVar);
            if (n2.aF == 7) {
                ar.k(fVar);
                return;
            } else {
                ar.e(n(com.xunmeng.el.v8.c.g.a(n2)), fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void q(com.xunmeng.el.v8.core.f fVar) {
        String str;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        ar.n(1, fVar);
        if (n.aF != 10 && n.aF != 7) {
            if (ar.m(fVar) > 2) {
                ar.n(2, fVar);
            }
            com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(0, fVar);
            com.xunmeng.pinduoduo.m2.core.ah n3 = ar.n(1, fVar);
            int m = ar.m(fVar);
            if (ah.e(fVar, n3)) {
                M2Error.f(fVar, 4, "First argument to String.prototype.includes must not be a regular expression");
            }
            com.xunmeng.pinduoduo.m2.core.ah ahVar = null;
            if (m > 2) {
                ahVar = ar.n(2, fVar);
            }
            if (n2.aF == 7) {
                ar.k(fVar);
                return;
            }
            String a2 = com.xunmeng.el.v8.c.g.a(n2);
            if (m > 1) {
                str = com.xunmeng.el.v8.c.g.a(n3);
            } else {
                str = com.pushsdk.a.d;
            }
            if (TextUtils.isEmpty(str)) {
                ar.f(true, fVar);
                return;
            }
            double d = 0.0d;
            if (m > 2) {
                d = Math.max(ahVar.br(), 0.0d);
            }
            if (d > com.xunmeng.pinduoduo.aop_defensor.l.m(a2)) {
                ar.f(false, fVar);
                return;
            } else if (com.xunmeng.pinduoduo.aop_defensor.i.a(a2, (int) d).indexOf(str) >= 0) {
                ar.f(true, fVar);
                return;
            } else {
                ar.f(false, fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void r(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah ahVar;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        ar.n(1, fVar);
        if (n.aF != 10 && n.aF != 7) {
            if (ar.m(fVar) > 2) {
                ar.n(2, fVar);
            }
            com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(0, fVar);
            com.xunmeng.pinduoduo.m2.core.ah n3 = ar.n(1, fVar);
            if (ah.e(fVar, n3)) {
                M2Error.f(fVar, 4, "First argument to String.prototype.endsWith must not be a regular expression");
            }
            int m = ar.m(fVar);
            String str = null;
            if (m > 2) {
                ahVar = ar.n(2, fVar);
            } else {
                ahVar = null;
            }
            if (n2.aF == 7) {
                ar.k(fVar);
                return;
            }
            String a2 = com.xunmeng.el.v8.c.g.a(n2);
            int m2 = com.xunmeng.pinduoduo.aop_defensor.l.m(a2);
            if (m > 1) {
                str = com.xunmeng.el.v8.c.g.a(n3);
            }
            if (TextUtils.isEmpty(str)) {
                ar.f(true, fVar);
                return;
            }
            if (m > 2) {
                if (ahVar.aF != 7) {
                    double br = ahVar.br();
                    if (Double.isNaN(br)) {
                        m2 = 0;
                    } else if (br > 2.147483647E9d) {
                        m2 = Integer.MAX_VALUE;
                    } else {
                        m2 = (int) br;
                    }
                }
                m2 = Math.min(Math.max(m2, 0), com.xunmeng.pinduoduo.aop_defensor.l.m(a2));
            }
            if (com.xunmeng.pinduoduo.aop_defensor.i.b(a2, 0, m2).endsWith(str)) {
                ar.f(true, fVar);
                return;
            } else {
                ar.f(false, fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void s(com.xunmeng.el.v8.core.f fVar) {
        int i;
        String str;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        ar.n(1, fVar);
        if (n.aF != 10 && n.aF != 7) {
            if (ar.m(fVar) > 2) {
                ar.n(2, fVar);
            }
            com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(0, fVar);
            com.xunmeng.pinduoduo.m2.core.ah n3 = ar.n(1, fVar);
            int m = ar.m(fVar);
            com.xunmeng.pinduoduo.m2.core.ah ahVar = null;
            if (m > 2) {
                ahVar = ar.n(2, fVar);
            }
            if (n2.aF == 7) {
                ar.k(fVar);
                return;
            }
            String a2 = com.xunmeng.el.v8.c.g.a(n2);
            if (m > 1) {
                double br = n3.br();
                if (br > com.xunmeng.pinduoduo.aop_defensor.l.m(a2) && !Double.isNaN(br)) {
                    i = ((int) br) - com.xunmeng.pinduoduo.aop_defensor.l.m(a2);
                } else {
                    ar.e(a2, fVar);
                    return;
                }
            } else {
                i = 0;
            }
            if (m > 2 && ahVar.aF != 7) {
                str = com.xunmeng.el.v8.c.g.a(ahVar);
            } else {
                str = " ";
            }
            if (i > 0 && com.xunmeng.pinduoduo.aop_defensor.l.m(str) != 0) {
                StringBuilder sb = new StringBuilder(com.pushsdk.a.d);
                for (int i2 = 0; sb.length() < i && i2 < i; i2++) {
                    sb.append(str);
                }
                ar.e(a2 + sb.substring(0, i), fVar);
                return;
            }
            ar.e(a2, fVar);
            return;
        }
        ar.k(fVar);
    }

    public static void t(com.xunmeng.el.v8.core.f fVar) {
        int i;
        String str;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        ar.n(1, fVar);
        if (n.aF != 10 && n.aF != 7) {
            if (ar.m(fVar) > 2) {
                ar.n(2, fVar);
            }
            com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(0, fVar);
            com.xunmeng.pinduoduo.m2.core.ah n3 = ar.n(1, fVar);
            int m = ar.m(fVar);
            com.xunmeng.pinduoduo.m2.core.ah ahVar = null;
            if (m > 2) {
                ahVar = ar.n(2, fVar);
            }
            if (n2.aF == 7) {
                ar.k(fVar);
                return;
            }
            String a2 = com.xunmeng.el.v8.c.g.a(n2);
            if (m > 1) {
                double br = n3.br();
                if (br > com.xunmeng.pinduoduo.aop_defensor.l.m(a2) && !Double.isNaN(br)) {
                    i = ((int) br) - com.xunmeng.pinduoduo.aop_defensor.l.m(a2);
                } else {
                    ar.e(a2, fVar);
                    return;
                }
            } else {
                i = 0;
            }
            if (m > 2 && ahVar.aF != 7) {
                str = com.xunmeng.el.v8.c.g.a(ahVar);
            } else {
                str = " ";
            }
            if (i > 0 && com.xunmeng.pinduoduo.aop_defensor.l.m(str) != 0) {
                StringBuilder sb = new StringBuilder(com.pushsdk.a.d);
                for (int i2 = 0; sb.length() < i && i2 < i; i2++) {
                    sb.append(str);
                }
                ar.e(sb.substring(0, i) + a2, fVar);
                return;
            }
            ar.e(a2, fVar);
            return;
        }
        ar.k(fVar);
    }

    public static void u(com.xunmeng.el.v8.core.f fVar) {
        int i;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        ar.n(1, fVar);
        if (n.aF != 10 && n.aF != 7) {
            com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(0, fVar);
            com.xunmeng.pinduoduo.m2.core.ah n3 = ar.n(1, fVar);
            if (n2.aF == 7) {
                ar.k(fVar);
                return;
            }
            String a2 = com.xunmeng.el.v8.c.g.a(n2);
            if (ar.m(fVar) > 1) {
                i = n3.bt();
                if (i < 0 || (n3.aF == 3 && n3.aB == Double.POSITIVE_INFINITY)) {
                    M2Error.f(fVar, 1, "Invalid count value");
                }
            } else {
                i = 0;
            }
            if (TextUtils.isEmpty(a2)) {
                ar.e(com.pushsdk.a.d, fVar);
                return;
            }
            StringBuilder sb = new StringBuilder(com.pushsdk.a.d);
            for (int i2 = 0; i2 < i; i2++) {
                sb.append(a2);
            }
            ar.e(sb.toString(), fVar);
            return;
        }
        ar.k(fVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void v(com.xunmeng.el.v8.core.f r10) {
        /*
            r0 = 0
            com.xunmeng.pinduoduo.m2.core.ah r1 = com.xunmeng.pinduoduo.m2.core.ar.n(r0, r10)
            r2 = 1
            com.xunmeng.pinduoduo.m2.core.ar.n(r2, r10)
            int r3 = r1.aF
            r4 = 10
            if (r3 == r4) goto L8a
            int r1 = r1.aF
            r3 = 7
            if (r1 != r3) goto L16
            goto L8a
        L16:
            int r1 = com.xunmeng.pinduoduo.m2.core.ar.m(r10)
            r4 = 2
            if (r1 <= r4) goto L20
            com.xunmeng.pinduoduo.m2.core.ar.n(r4, r10)
        L20:
            com.xunmeng.pinduoduo.m2.core.ah r1 = com.xunmeng.pinduoduo.m2.core.ar.n(r0, r10)
            com.xunmeng.pinduoduo.m2.core.ah r5 = com.xunmeng.pinduoduo.m2.core.ar.n(r2, r10)
            boolean r6 = com.xunmeng.pinduoduo.m2.m2function.ah.e(r10, r5)
            if (r6 == 0) goto L34
            r6 = 4
            java.lang.String r7 = "First argument to String.prototype.startsWith must not be a regular expression"
            com.xunmeng.pinduoduo.m2.m2function.M2Error.f(r10, r6, r7)
        L34:
            int r6 = com.xunmeng.pinduoduo.m2.core.ar.m(r10)
            r7 = 0
            if (r6 <= r4) goto L40
            com.xunmeng.pinduoduo.m2.core.ah r8 = com.xunmeng.pinduoduo.m2.core.ar.n(r4, r10)
            goto L41
        L40:
            r8 = r7
        L41:
            int r9 = r1.aF
            if (r9 != r3) goto L49
            com.xunmeng.pinduoduo.m2.core.ar.k(r10)
            return
        L49:
            java.lang.String r1 = com.xunmeng.el.v8.c.g.a(r1)
            if (r6 <= r2) goto L53
            java.lang.String r7 = com.xunmeng.el.v8.c.g.a(r5)
        L53:
            boolean r5 = android.text.TextUtils.isEmpty(r7)
            if (r5 == 0) goto L5d
            com.xunmeng.pinduoduo.m2.core.ar.f(r2, r10)
            return
        L5d:
            if (r6 <= r4) goto L75
            int r4 = r8.aF
            if (r4 == r3) goto L75
            double r3 = r8.br()
            boolean r5 = java.lang.Double.isNaN(r3)
            if (r5 != 0) goto L75
            r5 = 0
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 < 0) goto L75
            int r3 = (int) r3
            goto L76
        L75:
            r3 = 0
        L76:
            if (r7 != 0) goto L7c
            com.xunmeng.pinduoduo.m2.core.ar.f(r0, r10)
            return
        L7c:
            boolean r1 = r1.startsWith(r7, r3)
            if (r1 == 0) goto L86
            com.xunmeng.pinduoduo.m2.core.ar.f(r2, r10)
            goto L89
        L86:
            com.xunmeng.pinduoduo.m2.core.ar.f(r0, r10)
        L89:
            return
        L8a:
            com.xunmeng.pinduoduo.m2.core.ar.k(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.m2.m2function.e.v(com.xunmeng.el.v8.core.f):void");
    }

    public static String m(String str) {
        if (str != null && com.xunmeng.pinduoduo.aop_defensor.l.m(str) != 0) {
            int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str);
            int i = 0;
            while (i < m && str.charAt(i) <= ' ') {
                i++;
            }
            if (i > 0) {
                return com.xunmeng.pinduoduo.aop_defensor.i.b(str, i, m);
            }
            return str;
        }
        return str;
    }

    public static String n(String str) {
        if (str != null && com.xunmeng.pinduoduo.aop_defensor.l.m(str) != 0) {
            int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str);
            while (m > 0 && str.charAt(m - 1) <= ' ') {
                m--;
            }
            if (m < com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
                return com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, m);
            }
            return str;
        }
        return str;
    }

    public static void o(com.xunmeng.el.v8.core.f fVar) {
        int m = ar.m(fVar);
        int[] iArr = new int[m];
        for (int i = 0; i < m; i++) {
            iArr[i] = ar.n(i, fVar).bt() & 65535;
        }
        ar.e(new String(iArr, 0, m), fVar);
    }

    public static void p(com.xunmeng.el.v8.core.f fVar) {
        int m = ar.m(fVar);
        int[] iArr = new int[m];
        for (int i = 0; i < m; i++) {
            com.xunmeng.pinduoduo.m2.core.ah n = ar.n(i, fVar);
            if (!n.by()) {
                M2Error.f(fVar, 1, "Invalid code point " + n.toString());
            }
            int bt = n.bt();
            if (bt < 0 || bt > 1114111) {
                M2Error.f(fVar, 1, "Invalid code point " + bt);
            }
            if (!Character.isValidCodePoint(bt)) {
                bt = 0;
            }
            iArr[i] = bt;
        }
        ar.e(new String(iArr, 0, m), fVar);
    }

    private static int w(double d, int i) {
        if (Double.isNaN(d)) {
            return 0;
        }
        if (d < 0.0d) {
            double d2 = i;
            Double.isNaN(d2);
            return Math.max((int) (d + d2), 0);
        }
        return (int) Math.min(Math.min(2.147483647E9d, d), i);
    }

    public static void a() {
    }
}
