package com.xunmeng.pinduoduo.m2.m2function;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.xunmeng.pinduoduo.lego.v8.component.as;
import com.xunmeng.pinduoduo.m2.core.ar;
import com.xunmeng.pinduoduo.pddplaycontrol.data.LivePlayUrlEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class aj {
    public static void a(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.v8.component.a aVar;
        ViewParent b;
        String str;
        cVar.bw().c("M2Scroll", 151201, "ScrollDOMElement_scrollIntoView");
        boolean z = false;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        int m = ar.m(fVar);
        String str2 = com.pushsdk.a.d;
        if (m >= 2) {
            com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(1, fVar);
            com.xunmeng.pinduoduo.m2.core.ah ahVar = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(n2.aQ(), "behavior");
            if (ahVar != null) {
                str = ahVar.aO();
            } else {
                str = com.pushsdk.a.d;
            }
            com.xunmeng.pinduoduo.m2.core.ah ahVar2 = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(n2.aQ(), "align");
            if (ahVar2 != null) {
                str2 = ahVar2.aO();
            }
            if (!com.xunmeng.pinduoduo.aop_defensor.l.R(str, "auto") && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "smooth")) {
                z = true;
            }
        }
        if ((n.az instanceof com.xunmeng.pinduoduo.lego.v8.component.a) && (b = com.xunmeng.el.v8.function.j.b((aVar = (com.xunmeng.pinduoduo.lego.v8.component.a) n.az), cVar)) != null && (b instanceof View)) {
            com.xunmeng.el.v8.function.j.a(aVar.getView(), (ViewGroup) b, z, str2);
        }
        ar.k(fVar);
    }

    public static void b(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        int i;
        int i2;
        int i3;
        int i4;
        cVar.bw().c("M2Scroll", 151202, "ScrollDOMElement_scrollBy");
        boolean z = false;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        boolean z2 = true;
        if (n.az instanceof as) {
            as asVar = (as) n.az;
            if (ar.m(fVar) >= 3) {
                i3 = com.xunmeng.pinduoduo.lego.v8.parser.d.a(ar.n(1, fVar).bt(), fVar.K());
                i4 = com.xunmeng.pinduoduo.lego.v8.parser.d.a(ar.n(2, fVar).bt(), fVar.K());
            } else {
                i3 = 0;
                i4 = 0;
            }
            if (ar.m(fVar) >= 4) {
                if (ar.n(3, fVar).bt() != 0) {
                    z = true;
                }
                z2 = z;
            }
            com.xunmeng.el.v8.function.j.c(asVar.getView(), i3, i4, z2);
        } else if ((n.az instanceof com.xunmeng.pinduoduo.lego.v8.component.ak) || (n.az instanceof com.xunmeng.pinduoduo.lego.v8.component.ai)) {
            com.xunmeng.pinduoduo.lego.v8.component.a aVar = (com.xunmeng.pinduoduo.lego.v8.component.a) n.az;
            if (ar.m(fVar) >= 3) {
                i = com.xunmeng.pinduoduo.lego.v8.parser.d.a(ar.n(1, fVar).bt(), fVar.K());
                i2 = com.xunmeng.pinduoduo.lego.v8.parser.d.a(ar.n(2, fVar).bt(), fVar.K());
            } else {
                i = 0;
                i2 = 0;
            }
            if (ar.m(fVar) >= 4) {
                if (ar.n(3, fVar).bt() != 0) {
                    z = true;
                }
                z2 = z;
            }
            com.xunmeng.el.v8.function.j.c((ViewGroup) aVar.getView(), i, i2, z2);
        }
        ar.k(fVar);
    }

    public static void c(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        int i;
        int i2;
        int i3;
        cVar.bw().c("M2Scroll", 151203, "ScrollDOMElement_scrollTo");
        int i4 = 0;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        boolean z = n.az instanceof as;
        String str = com.pushsdk.a.d;
        if (z) {
            as asVar = (as) n.az;
            com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(1, fVar);
            com.xunmeng.pinduoduo.m2.core.ah ahVar = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(n2.aQ(), "behavior");
            if (ahVar != null) {
                str = ahVar.aO();
            }
            com.xunmeng.pinduoduo.m2.core.ah ahVar2 = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(n2.aQ(), LivePlayUrlEntity.PLUS_SIGN);
            if (ahVar2 != null) {
                i3 = com.xunmeng.pinduoduo.lego.v8.parser.d.a(ahVar2.br(), fVar.K());
            } else {
                i3 = 0;
            }
            com.xunmeng.pinduoduo.m2.core.ah ahVar3 = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(n2.aQ(), "y");
            if (ahVar3 != null) {
                i4 = com.xunmeng.pinduoduo.lego.v8.parser.d.a(ahVar3.br(), fVar.K());
            }
            com.xunmeng.el.v8.function.j.d(asVar.getView(), i3, i4, com.xunmeng.pinduoduo.aop_defensor.l.R(str, "smooth"));
        } else if (!(n.az instanceof com.xunmeng.pinduoduo.lego.v8.component.ak) && !(n.az instanceof com.xunmeng.pinduoduo.lego.v8.component.ai)) {
            if (n.az instanceof l) {
                l lVar = (l) n.az;
                com.xunmeng.pinduoduo.m2.core.ah n3 = ar.n(1, fVar);
                com.xunmeng.pinduoduo.m2.core.ah ahVar4 = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(n3.aQ(), "behavior");
                if (ahVar4 != null) {
                    str = ahVar4.aO();
                }
                com.xunmeng.pinduoduo.m2.core.ah ahVar5 = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(n3.aQ(), LivePlayUrlEntity.PLUS_SIGN);
                if (ahVar5 != null) {
                    i2 = com.xunmeng.pinduoduo.lego.v8.parser.d.a(ahVar5.br(), fVar.K());
                } else {
                    i2 = 0;
                }
                com.xunmeng.pinduoduo.m2.core.ah ahVar6 = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(n3.aQ(), "y");
                if (ahVar6 != null) {
                    i4 = com.xunmeng.pinduoduo.lego.v8.parser.d.a(ahVar6.br(), fVar.K());
                }
                lVar.s(i2, i4, com.xunmeng.pinduoduo.aop_defensor.l.R(str, "smooth"));
            }
        } else {
            com.xunmeng.pinduoduo.lego.v8.component.a aVar = (com.xunmeng.pinduoduo.lego.v8.component.a) n.az;
            com.xunmeng.pinduoduo.m2.core.ah n4 = ar.n(1, fVar);
            com.xunmeng.pinduoduo.m2.core.ah ahVar7 = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(n4.aQ(), "behavior");
            if (ahVar7 != null) {
                str = ahVar7.aO();
            }
            com.xunmeng.pinduoduo.m2.core.ah ahVar8 = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(n4.aQ(), LivePlayUrlEntity.PLUS_SIGN);
            if (ahVar8 != null) {
                i = com.xunmeng.pinduoduo.lego.v8.parser.d.a(ahVar8.br(), fVar.K());
            } else {
                i = 0;
            }
            com.xunmeng.pinduoduo.m2.core.ah ahVar9 = (com.xunmeng.pinduoduo.m2.core.ah) com.xunmeng.pinduoduo.aop_defensor.l.h(n4.aQ(), "y");
            if (ahVar9 != null) {
                i4 = com.xunmeng.pinduoduo.lego.v8.parser.d.a(ahVar9.br(), fVar.K());
            }
            com.xunmeng.el.v8.function.j.d((ViewGroup) aVar.getView(), i, i4, com.xunmeng.pinduoduo.aop_defensor.l.R(str, "smooth"));
        }
        ar.k(fVar);
    }
}
