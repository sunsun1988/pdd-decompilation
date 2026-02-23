package com.xunmeng.pinduoduo.lego.v8.g;

import com.xunmeng.pinduoduo.m2.core.BaseTValue;
import com.xunmeng.pinduoduo.m2.core.ah;
import com.xunmeng.pinduoduo.m2.core.ar;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class u {
    private static final JSONObject e = new JSONObject();

    public static void a(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        JSONObject jSONObject;
        ah ahVar;
        ah ahVar2;
        String aO = ar.n(0, fVar).aO();
        String aO2 = ar.n(1, fVar).aO();
        int m = ar.m(fVar);
        if (m > 2) {
            jSONObject = f(ar.n(2, fVar), cVar, fVar);
        } else {
            jSONObject = e;
        }
        JSONObject jSONObject2 = jSONObject;
        if (m > 3) {
            ahVar = ah.aM(ar.n(3, fVar));
        } else {
            ahVar = null;
        }
        if (m > 4) {
            ahVar2 = ah.aM(ar.n(4, fVar));
        } else {
            ahVar2 = null;
        }
        cVar.bl().B(aO, aO2, jSONObject2, ahVar, ahVar2);
        ar.k(fVar);
    }

    public static void b(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        JSONObject jSONObject;
        String aO = ar.n(0, fVar).aO();
        String aO2 = ar.n(1, fVar).aO();
        Object f = com.xunmeng.el.v8.c.a.f(ar.n(2, fVar), null);
        if (f instanceof JSONObject) {
            jSONObject = (JSONObject) f;
        } else {
            jSONObject = e;
        }
        long bu = ar.n(3, fVar).bu();
        ah aM = ah.aM(ar.n(4, fVar));
        cVar.bl().i(aM);
        cVar.bl().C(aO, aO2, jSONObject, bu, aM);
        ar.k(fVar);
    }

    public static void c(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        JSONObject jSONObject;
        String aO = ar.n(0, fVar).aO();
        String aO2 = ar.n(1, fVar).aO();
        Object f = com.xunmeng.el.v8.c.a.f(ar.n(2, fVar), null);
        if (f instanceof JSONObject) {
            jSONObject = (JSONObject) f;
        } else {
            jSONObject = e;
        }
        long bu = ar.n(3, fVar).bu();
        ah aM = ah.aM(ar.n(4, fVar));
        cVar.bl().i(aM);
        cVar.bl().D(aO, aO2, jSONObject, bu, aM);
        ar.k(fVar);
    }

    public static void d(com.xunmeng.pinduoduo.lego.v8.core.c cVar, ah ahVar, ah ahVar2) {
        if (cVar != null && ahVar != null) {
            g(cVar, ahVar, ahVar2);
        }
    }

    private static void g(final com.xunmeng.pinduoduo.lego.v8.core.c cVar, final ah ahVar, final ah ahVar2) {
        com.xunmeng.pinduoduo.lego.a.f(new Runnable() { // from class: com.xunmeng.pinduoduo.lego.v8.g.u.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.xunmeng.pinduoduo.lego.v8.core.c cVar2 = com.xunmeng.pinduoduo.lego.v8.core.c.this;
                    if (cVar2 != null && ahVar != null && cVar2.cf() != null) {
                        com.xunmeng.pinduoduo.lego.v8.core.c.this.cf().o(ahVar, ahVar2);
                    }
                } catch (Exception e2) {
                    com.xunmeng.pinduoduo.lego.v8.core.c.this.bw().e("LegoV8.PinB", "PinBridgeHandler_invokeCallback invokeOnMain error", e2);
                }
            }
        });
    }

    private static ah h(com.xunmeng.pinduoduo.lego.v8.core.c cVar, ah ahVar, com.xunmeng.el.v8.core.f fVar) {
        ah h;
        if (ahVar.aF != 6 && ahVar.aF != 5) {
            return ahVar;
        }
        ah ahVar2 = new ah();
        ahVar2.aF = ahVar.aF;
        String E = cVar.bl().E();
        if (ahVar.aF == 5) {
            ahVar2.bH(ahVar.aJ);
            for (int i = 0; i < ahVar.aJ; i++) {
                ah ahVar3 = (ah) ahVar.aE[i];
                if (ahVar3.aF == 8) {
                    int ck = cVar.ck(ahVar3);
                    ahVar2.bN(new ah(E + ck));
                } else if (ahVar3.aF != 5 && ahVar3.aF != 6) {
                    ahVar2.bN(ahVar3);
                } else {
                    ahVar2.bN(h(cVar, ahVar3, fVar));
                }
            }
            return ahVar2;
        }
        HashMap<ah, ah> aP = ahVar.aP();
        for (ah ahVar4 : aP.keySet()) {
            if (ahVar4.aF == 8) {
                int ck2 = cVar.ck(ahVar4);
                h = new ah(E + ck2);
            } else if (ahVar4.aF != 5 && ahVar4.aF != 6) {
                h = ahVar4;
            } else {
                h = h(cVar, ahVar4, fVar);
            }
            ah ahVar5 = (ah) com.xunmeng.pinduoduo.aop_defensor.l.h(aP, ahVar4);
            if (ahVar5.aF == 8) {
                int ck3 = cVar.ck(ahVar5);
                ahVar5 = new ah(E + ck3);
            } else if (ahVar5.aF == 5 || ahVar5.aF == 6) {
                ahVar5 = h(cVar, ahVar5, fVar);
            }
            ahVar2.M(BaseTValue.o(h, fVar, false), ahVar5, fVar);
        }
        return ahVar2;
    }

    private static JSONObject f(ah ahVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar, com.xunmeng.el.v8.core.f fVar) {
        Object f = com.xunmeng.el.v8.c.a.f(h(cVar, ahVar, fVar), null);
        if (f instanceof JSONObject) {
            return (JSONObject) f;
        }
        return e;
    }
}
