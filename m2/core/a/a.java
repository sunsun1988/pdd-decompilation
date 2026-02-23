package com.xunmeng.pinduoduo.m2.core.a;

import com.xunmeng.pinduoduo.m2.core.ah;
import com.xunmeng.pinduoduo.m2.core.ak;
import com.xunmeng.pinduoduo.m2.core.ar;
import com.xunmeng.pinduoduo.m2.core.bb;
import com.xunmeng.pinduoduo.m2.m2function.M2Error;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static int f17250a = Integer.MAX_VALUE;
    public static long b = 4294967295L;

    public static void e(com.xunmeng.el.v8.core.f fVar) {
        ar.f(k(ar.n(0, fVar), fVar), fVar);
    }

    public static void g(com.xunmeng.el.v8.core.f fVar) {
        ar.h(fVar.i.o(), fVar);
    }

    public static void h(com.xunmeng.el.v8.core.f fVar) {
        ar.h(fVar.i.n(), fVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004f, code lost:
        if ((r8 - r2) != 0.0d) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long j(com.xunmeng.pinduoduo.m2.core.ah r10, com.xunmeng.el.v8.core.f r11) {
        /*
            int r0 = r10.aF
            r1 = 1
            r2 = 7
            if (r0 != r2) goto Lb
            java.lang.String r0 = " Invalid array length"
            com.xunmeng.pinduoduo.m2.m2function.M2Error.f(r11, r1, r0)
        Lb:
            com.xunmeng.pinduoduo.m2.core.ah r0 = com.xunmeng.pinduoduo.m2.core.ah.aM(r10)
            long r2 = com.xunmeng.pinduoduo.m2.core.TC39.K(r11, r0)
            double r2 = (double) r2
            com.xunmeng.pinduoduo.m2.core.ah r10 = com.xunmeng.pinduoduo.m2.core.ah.aM(r10)
            double r4 = com.xunmeng.pinduoduo.m2.core.TC39.J(r11, r10)
            java.lang.String r10 = "Invalid array length: "
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L34
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r10)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.xunmeng.pinduoduo.m2.m2function.M2Error.f(r11, r1, r0)
        L34:
            long r4 = java.lang.Math.round(r2)
            long r6 = com.xunmeng.pinduoduo.m2.core.a.a.b
            double r6 = (double) r6
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 > 0) goto L51
            r6 = 0
            int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r0 < 0) goto L51
            double r8 = (double) r4
            java.lang.Double.isNaN(r8)
            java.lang.Double.isNaN(r2)
            double r8 = r8 - r2
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r0 == 0) goto L63
        L51:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r10)
            r0.append(r2)
            java.lang.String r10 = r0.toString()
            com.xunmeng.pinduoduo.m2.m2function.M2Error.f(r11, r1, r10)
        L63:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.m2.core.a.a.j(com.xunmeng.pinduoduo.m2.core.ah, com.xunmeng.el.v8.core.f):long");
    }

    private static boolean k(ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        if (ahVar.ax) {
            if (((bb.b) ahVar.ay.az).c) {
                M2Error.f(fVar, 4, "Cannot perform 'IsArray' on a proxy that has been revoked");
            } else {
                return k(bb.p(ahVar), fVar);
            }
        }
        if (ahVar.aF == 5) {
            return true;
        }
        return false;
    }

    public static void d(com.xunmeng.el.v8.core.f fVar) {
        int m = ar.m(fVar);
        ak akVar = fVar.d.f17259a;
        int i = akVar.f;
        int i2 = akVar.m;
        int i3 = akVar.n;
        ah[] ahVarArr = fVar.d.c;
        int[] iArr = fVar.m;
        ah[] ahVarArr2 = new ah[m];
        for (int i4 = 0; i4 < m; i4++) {
            ahVarArr2[i4] = ah.aM(ahVarArr[iArr[i2 + i4] + i]);
        }
        int i5 = i3 + i;
        ah ahVar = new ah();
        ahVarArr[i5] = ahVar;
        ahVar.aE = ahVarArr2;
        ahVar.aJ = m;
        ahVar.ax = false;
        ahVar.b = null;
        ahVar.aF = 5;
        ahVar.ar = 0;
        ahVar.f17245a = fVar.i.o();
    }

    public static void f(com.xunmeng.el.v8.core.f fVar) throws Exception {
        if (ar.m(fVar) == 1) {
            if (ar.n(0, fVar).bw()) {
                long j = j(ar.n(0, fVar), fVar);
                if (j > f17250a) {
                    ah bd = ah.bd(fVar);
                    bd.e(false);
                    e.i(bd, new ah(j), fVar);
                    ar.h(bd, fVar);
                    return;
                }
                ah bf = ah.bf((int) j, fVar);
                for (int i = 0; i < j; i++) {
                    bf.bN(ah.aw);
                }
                ar.h(bf, fVar);
                return;
            }
        }
        d(fVar);
    }

    public static void i(com.xunmeng.el.v8.core.f fVar) {
        int m = ar.m(fVar);
        int i = 0;
        if (m == 1 && ar.n(0, fVar).bw()) {
            long j = j(ar.n(0, fVar), fVar);
            if (j > f17250a) {
                ah bd = ah.bd(fVar);
                bd.e(false);
                e.i(bd, new ah(j), fVar);
                ar.h(bd, fVar);
                return;
            }
            ah bf = ah.bf((int) j, fVar);
            while (i < j) {
                bf.bN(ah.aw);
                i++;
            }
            ar.h(bf, fVar);
        } else if (m == 2 && ar.n(1, fVar).aF != 5) {
            long j2 = j(ar.n(1, fVar), fVar);
            if (j2 > f17250a) {
                ah bd2 = ah.bd(fVar);
                bd2.e(false);
                e.i(bd2, new ah(j2), fVar);
                ar.h(bd2, fVar);
                return;
            }
            ah bf2 = ah.bf((int) j2, fVar);
            while (i < j2) {
                bf2.bN(ah.aw);
                i++;
            }
            ar.h(bf2, fVar);
        } else {
            int m2 = ar.m(fVar);
            ah bf3 = ah.bf(m2, fVar);
            for (int i2 = 1; i2 < m2; i2++) {
                bf3.bN(ah.aM(ar.n(i2, fVar)));
            }
            ar.h(bf3, fVar);
        }
    }

    public static void c() {
    }
}
