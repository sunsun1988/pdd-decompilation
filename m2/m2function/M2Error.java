package com.xunmeng.pinduoduo.m2.m2function;

import android.util.Log;
import com.xunmeng.pinduoduo.m2.core.ak;
import com.xunmeng.pinduoduo.m2.core.ar;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class M2Error {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f17268a = {"EvalError", "RangeError", "ReferenceError", "SyntaxError", "TypeError", "URIError", "InternalError", "AggregateError"};

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class JSError extends RuntimeException {
        public final com.xunmeng.pinduoduo.m2.core.ah error;
        public final com.xunmeng.el.v8.core.f expressionContext;
        public final String stacktrace;

        public JSError(com.xunmeng.el.v8.core.f fVar) {
            super(getMessage(fVar, fVar.d.f, fVar.d.g));
            this.expressionContext = fVar;
            this.error = fVar.d.f;
            this.stacktrace = fVar.d.g;
        }

        public JSError(com.xunmeng.el.v8.core.f fVar, Throwable th) {
            super(getMessage(fVar, fVar.d.f, fVar.d.g), th);
            this.expressionContext = fVar;
            this.error = fVar.d.f;
            this.stacktrace = fVar.d.g;
        }

        public static String getMessage(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.m2.core.ah ahVar, String str) {
            com.xunmeng.pinduoduo.m2.core.ah K = ahVar.K(fVar, "bt");
            if (K != null && K.aF == 2) {
                return "M2Error=" + ahVar + ", stacktrace=" + K.aD;
            }
            return "M2Error=" + ahVar + ", stacktrace=" + str;
        }
    }

    public static void b(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        String str;
        if (cVar != null) {
            str = cVar.cN();
        } else {
            str = com.pushsdk.a.d;
        }
        com.xunmeng.pinduoduo.m2.core.ah aZ = com.xunmeng.pinduoduo.m2.core.ah.aZ();
        aZ.f17245a = fVar.i.u();
        aZ.ar = 16;
        if (ar.m(fVar) == 1) {
            aZ.n("message", com.xunmeng.pinduoduo.m2.core.a.i.G(com.xunmeng.pinduoduo.m2.core.ah.aM(ar.n(0, fVar)), 2), fVar);
        } else if (ar.m(fVar) == 2) {
            com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
            n.n("message", com.xunmeng.pinduoduo.m2.core.a.i.G(com.xunmeng.pinduoduo.m2.core.ah.aM(ar.n(1, fVar)), 2), fVar);
            n.N("stack", new com.xunmeng.pinduoduo.m2.core.ah(str));
            ar.h(n, fVar);
            return;
        }
        aZ.N("stack", new com.xunmeng.pinduoduo.m2.core.ah(str));
        ar.h(aZ, fVar);
    }

    public static String g(com.xunmeng.pinduoduo.m2.core.ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        String str;
        String ahVar2;
        com.xunmeng.pinduoduo.m2.core.ah I = ahVar.I("name", null, fVar);
        if (I == null) {
            str = "Error";
        } else {
            str = I.aD;
        }
        com.xunmeng.pinduoduo.m2.core.ah I2 = ahVar.I("message", null, fVar);
        if (I2 == null) {
            ahVar2 = com.pushsdk.a.d;
        } else {
            ahVar2 = I2.toString();
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, com.pushsdk.a.d)) {
            return ahVar2;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(ahVar2, com.pushsdk.a.d)) {
            return str;
        }
        return str + ": " + ahVar2;
    }

    public static void h(com.xunmeng.el.v8.core.f fVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(" bt:[");
        ak.b bVar = fVar.d;
        com.xunmeng.pinduoduo.m2.core.ah bf = com.xunmeng.pinduoduo.m2.core.ah.bf(bVar.e + 1, fVar);
        for (int i = bVar.e; i >= 0; i--) {
            com.xunmeng.pinduoduo.m2.core.ah bf2 = com.xunmeng.pinduoduo.m2.core.ah.bf(4, fVar);
            bf2.bN(new com.xunmeng.pinduoduo.m2.core.ah(bVar.d[i].c.f17258a.n.i));
            sb.append(",");
            bf2.bN(new com.xunmeng.pinduoduo.m2.core.ah(bVar.d[i].c.f17258a.b));
            bf2.bN(new com.xunmeng.pinduoduo.m2.core.ah(bVar.d[i].f17257a / 4));
            bf2.bN(new com.xunmeng.pinduoduo.m2.core.ah(bVar.d[i].d + 1));
            bf.bN(bf2);
        }
        com.xunmeng.pinduoduo.m2.core.ak akVar = bVar.d[bVar.e];
        int i2 = akVar.c.f17258a.e + akVar.d + 1;
        com.xunmeng.pinduoduo.m2.core.ah bf3 = com.xunmeng.pinduoduo.m2.core.ah.bf(i2, fVar);
        for (int i3 = 0; i3 < i2; i3++) {
            bf3.bN(bVar.c[i3]);
        }
        com.xunmeng.pinduoduo.m2.core.ah bf4 = com.xunmeng.pinduoduo.m2.core.ah.bf(2, fVar);
        bf4.bN(bf);
        bf4.bN(bf3);
        ar.h(bf4, fVar);
    }

    public static void c(com.xunmeng.el.v8.core.f fVar, int i, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.m2.core.ah aZ = com.xunmeng.pinduoduo.m2.core.ah.aZ();
        aZ.f17245a = fVar.i.w()[i];
        aZ.ar = 16;
        if (ar.m(fVar) >= 1) {
            aZ.n("message", com.xunmeng.pinduoduo.m2.core.a.i.G(com.xunmeng.pinduoduo.m2.core.ah.aM(ar.n(0, fVar)), 2), fVar);
        }
        aZ.N("stack", new com.xunmeng.pinduoduo.m2.core.ah(cVar.cN()));
        ar.h(aZ, fVar);
    }

    public static com.xunmeng.pinduoduo.m2.core.ah d(com.xunmeng.el.v8.core.f fVar, int i, String str) {
        com.xunmeng.pinduoduo.m2.core.ah aZ = com.xunmeng.pinduoduo.m2.core.ah.aZ();
        aZ.f17245a = fVar.i.w()[i];
        aZ.ar = 16;
        if (str != null) {
            aZ.n("message", com.xunmeng.pinduoduo.m2.core.a.i.G(new com.xunmeng.pinduoduo.m2.core.ah(str), 2), fVar);
            try {
                aZ.n("bt", com.xunmeng.pinduoduo.m2.core.a.i.G(new com.xunmeng.pinduoduo.m2.core.ah(fVar.v()), 0), fVar);
            } catch (Throwable th) {
                Log.e("M2Error", "stack trace error", th);
            }
        }
        return aZ;
    }

    public static void e(com.xunmeng.el.v8.core.f fVar, String str) {
        String str2;
        com.xunmeng.pinduoduo.m2.core.ah aZ = com.xunmeng.pinduoduo.m2.core.ah.aZ();
        aZ.f17245a = fVar.i.u();
        aZ.ar = 16;
        aZ.n("message", com.xunmeng.pinduoduo.m2.core.a.i.G(new com.xunmeng.pinduoduo.m2.core.ah(str), 2), fVar);
        try {
            str2 = fVar.v();
        } catch (Throwable th) {
            th = th;
            str2 = null;
        }
        try {
            aZ.n("bt", com.xunmeng.pinduoduo.m2.core.a.i.G(new com.xunmeng.pinduoduo.m2.core.ah(str2), 0), fVar);
        } catch (Throwable th2) {
            th = th2;
            Log.e("M2Error", "stack trace error", th);
            fVar.d.f = aZ;
            fVar.d.g = str2;
            throw new JSError(fVar);
        }
        fVar.d.f = aZ;
        fVar.d.g = str2;
        throw new JSError(fVar);
    }

    public static void f(com.xunmeng.el.v8.core.f fVar, int i, String str) {
        com.xunmeng.pinduoduo.m2.core.ah aZ = com.xunmeng.pinduoduo.m2.core.ah.aZ();
        aZ.f17245a = fVar.i.w()[i];
        aZ.ar = 16;
        String str2 = null;
        if (str != null) {
            aZ.n("message", com.xunmeng.pinduoduo.m2.core.a.i.G(new com.xunmeng.pinduoduo.m2.core.ah(str), 2), fVar);
            try {
                str2 = fVar.v();
                aZ.n("bt", com.xunmeng.pinduoduo.m2.core.a.i.G(new com.xunmeng.pinduoduo.m2.core.ah(str2), 0), fVar);
            } catch (Throwable th) {
                Log.e("M2Error", "stack trace error", th);
            }
        }
        fVar.d.f = aZ;
        fVar.d.g = str2;
        throw new JSError(fVar);
    }
}
