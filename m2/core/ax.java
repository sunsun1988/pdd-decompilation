package com.xunmeng.pinduoduo.m2.core;

import android.util.Log;
import com.xunmeng.pinduoduo.m2.core.bb;
import com.xunmeng.pinduoduo.m2.m2function.M2Error;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ax {

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        public static void a(com.xunmeng.el.v8.core.f fVar) {
            int i;
            ah n = ar.n(0, fVar);
            int m = ar.m(fVar);
            ah n2 = ar.n(1, fVar);
            int i2 = m - 2;
            if (i2 > 0) {
                i = i2;
            } else {
                i = 0;
            }
            ah[] ahVarArr = new ah[i];
            for (int i3 = 0; i3 < i2; i3++) {
                ahVarArr[i3] = ar.n(i3 + 2, fVar);
            }
            if (n.ax) {
                ah ahVar = ((bb.b) n.ay.az).f17265a;
                ah ahVar2 = ((bb.b) n.ay.az).b;
                if (((bb.b) n.ay.az).c) {
                    M2Error.e(fVar, "proxy has been revoked");
                }
                ah L = ahVar2.L("apply", ah.aw, fVar);
                if (L != ah.aw && L.aF != 10 && L.aF != 7) {
                    if (L.aF == 8) {
                        ahVarArr = new ah[]{ahVar, n2, ah.bg(ahVarArr, fVar)};
                        n2 = ahVar2;
                        n = L;
                    } else {
                        M2Error.f(fVar, 4, String.format("TypeError: '%s' returned for property 'apply' of object '#<Object>' is not a function", L.toString()));
                    }
                }
            }
            try {
                ar.h(fVar.T(n, ahVarArr, n2), fVar);
            } catch (Exception e) {
                Log.e("NativeFunc", "call error");
                throw e;
            }
        }

        public static void b(com.xunmeng.el.v8.core.f fVar) {
            ah n = ar.n(0, fVar);
            if (n.aF != 8) {
                M2Error.f(fVar, 4, "If the object does not have a [[Call]] property, a TypeError exception is thrown");
            }
            ah n2 = ar.n(1, fVar);
            ah n3 = ar.n(2, fVar);
            ah[] ahVarArr = null;
            if (n3.aF == 5) {
                ahVarArr = (ah[]) n3.bL(new ah[0]);
            }
            try {
                ar.h(fVar.T(n, ahVarArr, n2), fVar);
            } catch (Exception e) {
                Log.e("NativeFunc", "apply error");
                throw e;
            }
        }

        public static void c(com.xunmeng.el.v8.core.f fVar) {
            ah n = ar.n(0, fVar);
            if (!n.ax && n.aS()) {
                ar.e("function " + n.aT() + "() { [native code] }", fVar);
                return;
            }
            ar.e("[object Function]", fVar);
        }
    }

    public static void a(int i, String str, com.xunmeng.el.v8.core.f fVar) {
        if (i != 2) {
            if (i != 4) {
                if (i != 5) {
                    com.xunmeng.pinduoduo.lego.log.d.b("lego", "NativeFunc not do " + str);
                    return;
                }
                a.a(fVar);
                return;
            }
            a.b(fVar);
            return;
        }
        a.c(fVar);
    }
}
