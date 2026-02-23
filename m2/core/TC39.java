package com.xunmeng.pinduoduo.m2.core;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.m2.m2function.M2Error;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class TC39 {

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public enum BinaryOperator {
        exponentiate,
        multiply,
        divide,
        remainder,
        add,
        subtract,
        leftShift,
        signedRightShift,
        unsignedRightShift,
        bitwiseAND,
        bitwiseXOR,
        bitwiseOR
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public enum PreferredType {
        string,
        number
    }

    public static ah a(com.xunmeng.el.v8.core.f fVar, ah ahVar, ah ahVar2) {
        ah L = L(fVar, ahVar2, ahVar, false);
        if (L.aF == 7) {
            return ah.bp();
        }
        return new ah(!L.aA);
    }

    public static ah b(com.xunmeng.el.v8.core.f fVar, ah ahVar, ah ahVar2) {
        ah L = L(fVar, ahVar, ahVar2, true);
        if (L.aF == 7) {
            return ah.bp();
        }
        return L;
    }

    public static ah z(com.xunmeng.el.v8.core.f fVar, ah ahVar) {
        return A(fVar, ahVar, null);
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.m2.core.TC39$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f17248a;

        static {
            int[] iArr = new int[BinaryOperator.values().length];
            f17248a = iArr;
            try {
                iArr[BinaryOperator.exponentiate.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17248a[BinaryOperator.multiply.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17248a[BinaryOperator.divide.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17248a[BinaryOperator.remainder.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17248a[BinaryOperator.add.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f17248a[BinaryOperator.subtract.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f17248a[BinaryOperator.leftShift.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f17248a[BinaryOperator.signedRightShift.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f17248a[BinaryOperator.unsignedRightShift.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f17248a[BinaryOperator.bitwiseAND.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f17248a[BinaryOperator.bitwiseXOR.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f17248a[BinaryOperator.bitwiseOR.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public static ah C(com.xunmeng.el.v8.core.f fVar, ah ahVar, ah ahVar2, ah... ahVarArr) {
        if (ahVarArr == null) {
            ahVarArr = new ah[0];
        }
        if (!E(fVar, ahVar)) {
            M2Error.f(fVar, 4, "TC39.Call: not callable");
        }
        return fVar.T(ahVar, ahVarArr, ahVar2);
    }

    public static boolean E(com.xunmeng.el.v8.core.f fVar, ah ahVar) {
        if (ahVar.aF == 8) {
            return true;
        }
        return false;
    }

    public static ah H(com.xunmeng.el.v8.core.f fVar, ah ahVar) {
        switch (ahVar.aF) {
            case 1:
                return fVar.Q(fVar.g.K(fVar, "Boolean"), new ah[]{ahVar});
            case 2:
                return fVar.Q(fVar.g.K(fVar, "String"), new ah[]{ahVar});
            case 3:
            case 4:
                return fVar.Q(fVar.g.K(fVar, "Number"), new ah[]{ahVar});
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return ahVar;
            case 10:
            case 11:
                return new ah((com.xunmeng.pinduoduo.m2.m2function.i) ahVar.az);
            default:
                M2Error.f(fVar, 4, "ToObject: unknown type " + ahVar.aF);
                return null;
        }
    }

    private static ah L(com.xunmeng.el.v8.core.f fVar, ah ahVar, ah ahVar2, boolean z) {
        ah A;
        ah A2;
        if (z) {
            A2 = A(fVar, ahVar, PreferredType.number);
            A = A(fVar, ahVar2, PreferredType.number);
        } else {
            A = A(fVar, ahVar2, PreferredType.number);
            A2 = A(fVar, ahVar, PreferredType.number);
        }
        boolean z2 = true;
        if (A2.aF == 2 && A.aF == 2) {
            if (A2.aD.compareTo(A.aD) >= 0) {
                z2 = false;
            }
            return new ah(z2);
        }
        ah v = v(fVar, A2);
        ah v2 = v(fVar, A);
        if (!v.bw() || !v2.bw()) {
            M2Error.f(fVar, 6, "nx or ny is not number");
        }
        if (v.aF == 4 && v2.aF == 4) {
            if (v.aC >= v2.aC) {
                z2 = false;
            }
            return new ah(z2);
        } else if (!v.bx() && !v2.bx()) {
            if (v.br() >= v2.br()) {
                z2 = false;
            }
            return new ah(z2);
        } else {
            return ah.bk();
        }
    }

    public static boolean d(com.xunmeng.el.v8.core.f fVar, ah ahVar) {
        switch (ahVar.aF) {
            case 1:
                return ahVar.aA;
            case 2:
                return !TextUtils.isEmpty(ahVar.aD);
            case 3:
                if (ahVar.aB == 0.0d || Double.isNaN(ahVar.aB)) {
                    return false;
                }
                return true;
            case 4:
                if (ahVar.aC == 0) {
                    return false;
                }
                return true;
            case 5:
            case 6:
                return true;
            case 7:
                return false;
            case 8:
            case 9:
                return true;
            case 10:
                return false;
            case 11:
                return true;
            default:
                M2Error.f(fVar, 4, "ToBoolean: unknown type " + ahVar.aF);
                return false;
        }
    }

    public static ah h(com.xunmeng.el.v8.core.f fVar, ah ahVar, BinaryOperator binaryOperator, ah ahVar2) {
        if (binaryOperator == BinaryOperator.add) {
            ahVar = z(fVar, ahVar);
            ahVar2 = z(fVar, ahVar2);
            if (ahVar.aF == 2 || ahVar2.aF == 2) {
                return new ah(y(fVar, ahVar).aD + y(fVar, ahVar2).aD);
            }
        }
        ah v = v(fVar, ahVar);
        ah v2 = v(fVar, ahVar2);
        if (!M(v, v2)) {
            M2Error.f(fVar, 4, "ApplyStringOrNumericBinaryOperator: lnum.type != rnum.type");
        }
        switch (AnonymousClass1.f17248a[binaryOperator.ordinal()]) {
            case 1:
                return s(v, v2);
            case 2:
                return r(v, v2);
            case 3:
                return q(v, v2);
            case 4:
                return p(v, v2);
            case 5:
                return u(v, v2);
            case 6:
                return u(v, t(v2));
            case 7:
                return o(v, v2);
            case 8:
                return n(v, v2);
            case 9:
                return m(v, v2);
            case 10:
                return l(v, v2);
            case 11:
                return k(v, v2);
            case 12:
                return j(v, v2);
            default:
                M2Error.f(fVar, 4, "unknown opText for ApplyStringOrNumericBinaryOperator " + binaryOperator);
                return null;
        }
    }

    public static ah i(ah ahVar) {
        return new ah(ahVar.bt() ^ (-1));
    }

    public static ah j(ah ahVar, ah ahVar2) {
        return new ah(ahVar.bt() | ahVar2.bt());
    }

    public static ah k(ah ahVar, ah ahVar2) {
        return new ah(ahVar.bt() ^ ahVar2.bt());
    }

    public static ah l(ah ahVar, ah ahVar2) {
        return new ah(ahVar.bt() & ahVar2.bt());
    }

    public static ah m(ah ahVar, ah ahVar2) {
        return new ah(ahVar.bt() >>> ahVar2.bt());
    }

    public static ah n(ah ahVar, ah ahVar2) {
        return new ah(ahVar.bt() >> ahVar2.bt());
    }

    public static ah o(ah ahVar, ah ahVar2) {
        return new ah(ahVar.bt() << ahVar2.bt());
    }

    public static ah p(ah ahVar, ah ahVar2) {
        return new ah(ahVar.br() % ahVar2.br());
    }

    public static ah q(ah ahVar, ah ahVar2) {
        return new ah(ahVar.br() / ahVar2.br());
    }

    public static ah r(ah ahVar, ah ahVar2) {
        if (ahVar.aF == 4 && ahVar2.aF == 4) {
            return new ah(ahVar.aC * ahVar2.aC);
        }
        return new ah(ahVar.br() * ahVar2.br());
    }

    public static ah s(ah ahVar, ah ahVar2) {
        return new ah(Math.pow(ahVar.br(), ahVar2.br()));
    }

    public static ah t(ah ahVar) {
        if (ahVar.aF == 4) {
            return new ah(-ahVar.aC);
        }
        return new ah(-ahVar.aB);
    }

    public static ah u(ah ahVar, ah ahVar2) {
        if (ahVar.aF == 4 && ahVar2.aF == 4) {
            return new ah(ahVar.aC + ahVar2.aC);
        }
        return new ah(ahVar.br() + ahVar2.br());
    }

    public static ah v(com.xunmeng.el.v8.core.f fVar, ah ahVar) {
        return w(fVar, A(fVar, ahVar, PreferredType.number));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static ah w(com.xunmeng.el.v8.core.f fVar, ah ahVar) {
        double d = 0.0d;
        switch (ahVar.aF) {
            case 1:
                if (ahVar.aA) {
                    d = 1.0d;
                }
                return new ah(d);
            case 2:
                return x(fVar, ahVar);
            case 3:
            case 4:
                return ahVar;
            case 5:
            case 6:
                return w(fVar, A(fVar, ahVar, PreferredType.number));
            case 7:
                return new ah(Double.NaN);
            case 8:
            case 9:
                return w(fVar, A(fVar, ahVar, PreferredType.number));
            case 10:
                return new ah(0.0d);
            case 11:
                M2Error.f(fVar, 4, "ToNumber: arg is symbol");
                break;
        }
        M2Error.f(fVar, 4, "ToNumber: unknown type " + ahVar.aF);
        return null;
    }

    public static ah x(com.xunmeng.el.v8.core.f fVar, ah ahVar) {
        try {
            String trim = ahVar.aD.trim();
            int i = 10;
            if (trim.startsWith("0x") || trim.startsWith("0X")) {
                trim = trim.substring(2);
                i = 16;
            }
            if (trim.length() == 0) {
                return new ah(0L);
            }
            if (i == 16) {
                return new ah(Long.parseLong(trim, i));
            }
            return new ah(Double.parseDouble(trim));
        } catch (Exception unused) {
            return new ah(Double.NaN);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static ah y(com.xunmeng.el.v8.core.f fVar, ah ahVar) {
        String str;
        switch (ahVar.aF) {
            case 1:
                if (ahVar.aA) {
                    str = "true";
                } else {
                    str = "false";
                }
                return new ah(str);
            case 2:
                return ahVar;
            case 3:
            case 4:
                return N(fVar, ahVar);
            case 5:
            case 6:
                return y(fVar, A(fVar, ahVar, PreferredType.string));
            case 7:
                return new ah("undefined");
            case 8:
            case 9:
                return y(fVar, A(fVar, ahVar, PreferredType.string));
            case 10:
                return new ah("null");
            case 11:
                M2Error.f(fVar, 4, "ToString: arg is symbol");
                break;
        }
        M2Error.f(fVar, 4, "ToString: unknown type " + ahVar.aF);
        return null;
    }

    public static ah A(com.xunmeng.el.v8.core.f fVar, ah ahVar, PreferredType preferredType) {
        String str;
        if (!ahVar.bC()) {
            return ahVar;
        }
        ah D = D(fVar, ahVar, fVar.i.x().K(fVar, "toPrimitive"));
        if (D.aF != 7) {
            if (preferredType == null) {
                str = "default";
            } else if (preferredType == PreferredType.string) {
                str = "string";
            } else {
                str = "number";
            }
            ah C = C(fVar, D, ahVar, new ah(str));
            if (!C.bC()) {
                return C;
            }
            M2Error.f(fVar, 4, "ToPrimitive: TO_PRIMITIVE function return non-primitive");
        }
        if (preferredType == null) {
            preferredType = PreferredType.number;
        }
        return B(fVar, ahVar, preferredType);
    }

    public static ah B(com.xunmeng.el.v8.core.f fVar, ah ahVar, PreferredType preferredType) {
        ahVar.bF(fVar);
        for (String str : preferredType == PreferredType.string ? new String[]{"toString", "valueOf"} : new String[]{"valueOf", "toString"}) {
            ah G = G(fVar, ahVar, new ah(str));
            if (E(fVar, G)) {
                ah C = C(fVar, G, ahVar, new ah[0]);
                if (!C.bC()) {
                    return C;
                }
            }
        }
        if (preferredType == PreferredType.string) {
            return new ah("[object " + O(fVar, ahVar) + "]");
        }
        return new ah(Double.NaN);
    }

    public static ah D(com.xunmeng.el.v8.core.f fVar, ah ahVar, ah ahVar2) {
        ah F = F(fVar, ahVar, ahVar2);
        if (F.aF != 7 && F.aF != 10) {
            if (!E(fVar, F)) {
                M2Error.f(fVar, 4, "GetMethod: func is not callable");
            }
            return F;
        }
        return ah.bk();
    }

    public static ah F(com.xunmeng.el.v8.core.f fVar, ah ahVar, ah ahVar2) {
        ah A = H(fVar, ahVar).A(fVar, ahVar2);
        if (A == null) {
            return ah.bk();
        }
        return A;
    }

    public static ah G(com.xunmeng.el.v8.core.f fVar, ah ahVar, ah ahVar2) {
        ah A = ahVar.A(fVar, ahVar2);
        if (A == null) {
            return ah.bk();
        }
        return A;
    }

    public static long I(double d) {
        return am.a(d) & 4294967295L;
    }

    public static double J(com.xunmeng.el.v8.core.f fVar, ah ahVar) {
        ah w = w(fVar, ahVar);
        if (w == null) {
            return 0.0d;
        }
        return w.br();
    }

    public static long K(com.xunmeng.el.v8.core.f fVar, ah ahVar) {
        return I(J(fVar, ahVar));
    }

    private static boolean M(ah ahVar, ah ahVar2) {
        if (ahVar.bw() && ahVar2.bw()) {
            return true;
        }
        if (ahVar.aF == 7 && ahVar2.aF == 7) {
            return true;
        }
        if (ahVar.aF == 10 && ahVar2.aF == 10) {
            return true;
        }
        if (ahVar.aF == 2 && ahVar2.aF == 2) {
            return true;
        }
        if (ahVar.aF == 1 && ahVar2.aF == 1) {
            return true;
        }
        if (ahVar.aF == 11 && ahVar2.aF == 11) {
            return true;
        }
        if (ahVar.bC() && ahVar2.bC()) {
            return true;
        }
        return false;
    }

    private static ah N(com.xunmeng.el.v8.core.f fVar, ah ahVar) {
        if (!ahVar.bw() && (ahVar.K(fVar, "number") == null || ahVar.K(fVar, "number").aF == 7)) {
            M2Error.f(fVar, 4, "Number_toString: arg is not number, or has no 'number' property");
        }
        if (!ahVar.bw()) {
            ahVar = ahVar.K(fVar, "number");
        }
        if (ahVar.aF == 4) {
            return new ah(Long.toString(ahVar.aC, 10));
        }
        double br = ahVar.br();
        if (Double.isNaN(br)) {
            return new ah("NaN");
        }
        if (br == Double.POSITIVE_INFINITY) {
            return new ah("Infinity");
        }
        if (br == Double.NEGATIVE_INFINITY) {
            return new ah("-Infinity");
        }
        if (br % 1.0d == 0.0d) {
            return new ah(Long.toString((long) br, 10));
        }
        return new ah(Double.toString(br));
    }

    private static String O(com.xunmeng.el.v8.core.f fVar, ah ahVar) {
        if (ahVar.D()) {
            return "Array";
        }
        if (ahVar.aF == 8) {
            return "Function";
        }
        if (ahVar.aF != 10 && com.xunmeng.pinduoduo.m2.m2function.ah.e(fVar, ahVar)) {
            return "RegExp";
        }
        if (ahVar.aF != 9 || !(ahVar.az instanceof com.xunmeng.el.v8.function.b)) {
            if (ahVar.bC() && ahVar.K(fVar, "[[DateValue]]") != null) {
                return "Date";
            }
            if (ahVar.aF == 6 && ahVar.ar == 16) {
                return "Error";
            }
            return "Object";
        }
        return "Date";
    }

    public static boolean c(com.xunmeng.el.v8.core.f fVar, ah ahVar) {
        return !d(fVar, ahVar);
    }

    public static ah e(com.xunmeng.el.v8.core.f fVar, ah ahVar) {
        return i(v(fVar, ahVar));
    }

    public static ah f(com.xunmeng.el.v8.core.f fVar, ah ahVar) {
        return w(fVar, ahVar);
    }

    public static ah g(com.xunmeng.el.v8.core.f fVar, ah ahVar) {
        return t(v(fVar, ahVar));
    }
}
