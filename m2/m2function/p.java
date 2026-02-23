package com.xunmeng.pinduoduo.m2.m2function;

import android.content.Context;
import android.view.View;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.lego.v8.core.al;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.m2.core.ar;
import com.xunmeng.pinduoduo.pddplaycontrol.data.LivePlayUrlEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class p {
    private static com.xunmeng.pinduoduo.lego.v8.component.a J(com.xunmeng.el.v8.core.f fVar, int i) {
        if (fVar != null && i <= ar.m(fVar) - 1) {
            Object obj = ar.n(i, fVar).az;
            if (obj instanceof com.xunmeng.pinduoduo.lego.v8.component.a) {
                return (com.xunmeng.pinduoduo.lego.v8.component.a) obj;
            }
        }
        return null;
    }

    public static void b(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.lego.v8.component.a J = J(fVar, 0);
        if (J != null) {
            List<com.xunmeng.pinduoduo.lego.v8.component.a> children = J.getChildren();
            com.xunmeng.pinduoduo.m2.core.ah bf = com.xunmeng.pinduoduo.m2.core.ah.bf(com.xunmeng.pinduoduo.aop_defensor.l.u(children), fVar);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(children);
            while (V.hasNext()) {
                bf.bN(new com.xunmeng.pinduoduo.m2.core.ah((com.xunmeng.pinduoduo.lego.v8.component.a) V.next()));
            }
            ar.h(bf, fVar);
            return;
        }
        ar.k(fVar);
    }

    public static void c(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.lego.v8.component.a J = J(fVar, 0);
        if (J != null) {
            ar.j(J.firstChild(), fVar);
        } else {
            ar.k(fVar);
        }
    }

    public static void d(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.lego.v8.component.a J = J(fVar, 0);
        if (J != null) {
            ar.j(J.lastChild(), fVar);
        } else {
            ar.k(fVar);
        }
    }

    public static void e(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.lego.v8.component.a J = J(fVar, 0);
        if (J != null) {
            ar.j(J.nextSibling(), fVar);
        } else {
            ar.k(fVar);
        }
    }

    public static void f(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.lego.v8.component.a J = J(fVar, 0);
        if (J != null) {
            ar.j(J.getParent(), fVar);
        } else {
            ar.k(fVar);
        }
    }

    public static void g(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.lego.v8.component.a J = J(fVar, 0);
        if (J != null) {
            ar.j(J.previousSibling(), fVar);
        } else {
            ar.k(fVar);
        }
    }

    public static void h(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.lego.v8.component.a J = J(fVar, 0);
        if (J != null) {
            ar.f(J.hasChildNodes(), fVar);
        } else {
            ar.f(false, fVar);
        }
    }

    public static void i(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.v8.component.a J = J(fVar, 0);
        com.xunmeng.pinduoduo.lego.v8.component.a J2 = J(fVar, 2);
        if (J != null) {
            ar.j(J.insertBefore(K(cVar, ar.n(1, fVar)), J2), fVar);
        } else {
            ar.k(fVar);
        }
    }

    public static void j(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.v8.component.a J = J(fVar, 0);
        com.xunmeng.pinduoduo.lego.v8.component.a J2 = J(fVar, 1);
        if (J != null) {
            ar.j(J.removeChild(J2), fVar);
        } else {
            ar.k(fVar);
        }
    }

    public static void k(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.v8.component.a J = J(fVar, 0);
        if (J != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 1; i < ar.m(fVar); i++) {
                com.xunmeng.pinduoduo.lego.v8.component.a K = K(cVar, ar.n(i, fVar));
                if (K != null) {
                    arrayList.add(K);
                }
            }
            J.after(arrayList);
        }
        ar.k(fVar);
    }

    public static void l(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.v8.component.a J = J(fVar, 0);
        if (J != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 1; i < ar.m(fVar); i++) {
                com.xunmeng.pinduoduo.lego.v8.component.a K = K(cVar, ar.n(i, fVar));
                if (K != null) {
                    arrayList.add(K);
                }
            }
            J.before(arrayList, true);
        }
        ar.k(fVar);
    }

    public static void m(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.v8.component.a J = J(fVar, 0);
        if (J != null) {
            ArrayList arrayList = new ArrayList();
            Node originNode = J.getOriginNode();
            com.xunmeng.pinduoduo.lego.v8.component.m parent = J.getParent();
            ArrayList arrayList2 = new ArrayList();
            for (int i = 1; i < ar.m(fVar); i++) {
                com.xunmeng.pinduoduo.m2.core.ah n = ar.n(i, fVar);
                com.xunmeng.pinduoduo.lego.v8.component.a K = K(cVar, n);
                if (K != null) {
                    arrayList.add(K);
                }
                if (n != null && (n.az instanceof Node)) {
                    arrayList2.add((Node) n.az);
                }
            }
            J.replaceWith(arrayList);
            if (parent != null) {
                Node originNode2 = parent.getOriginNode();
                int indexOf = originNode2.getElements().indexOf(originNode);
                if (indexOf >= 0) {
                    originNode2.getElements().addAll(indexOf, arrayList2);
                    originNode2.getElements().remove(originNode);
                }
            }
        }
        ar.k(fVar);
    }

    public static void n(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.lego.v8.component.a J = J(fVar, 0);
        if (J != null) {
            ar.c(com.xunmeng.pinduoduo.aop_defensor.l.u(J.childNodes()), fVar);
        } else {
            ar.c(0L, fVar);
        }
    }

    public static void o(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.lego.v8.component.a J = J(fVar, 0);
        if (J != null) {
            List<com.xunmeng.pinduoduo.lego.v8.component.a> children = J.getChildren();
            com.xunmeng.pinduoduo.m2.core.ah bf = com.xunmeng.pinduoduo.m2.core.ah.bf(com.xunmeng.pinduoduo.aop_defensor.l.u(children), fVar);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(children);
            while (V.hasNext()) {
                bf.bN(new com.xunmeng.pinduoduo.m2.core.ah((com.xunmeng.pinduoduo.lego.v8.component.a) V.next()));
            }
            ar.h(bf, fVar);
            return;
        }
        ar.k(fVar);
    }

    public static void p(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.v8.component.a J = J(fVar, 0);
        if (J != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 1; i < ar.m(fVar); i++) {
                com.xunmeng.pinduoduo.lego.v8.component.a K = K(cVar, ar.n(i, fVar));
                if (K != null) {
                    arrayList.add(K);
                }
            }
            J.append(arrayList);
        }
        ar.k(fVar);
    }

    public static void q(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        com.xunmeng.pinduoduo.lego.v8.component.a J = J(fVar, 0);
        if (J != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 1; i < ar.m(fVar); i++) {
                com.xunmeng.pinduoduo.lego.v8.component.a K = K(cVar, ar.n(i, fVar));
                if (K != null) {
                    arrayList.add(K);
                }
            }
            J.prepend(arrayList);
        }
        ar.k(fVar);
    }

    public static void r(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.lego.v8.component.a J = J(fVar, 0);
        if (J != null) {
            ar.e(J.innerHTML(), fVar);
        } else {
            ar.k(fVar);
        }
    }

    public static void s(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.lego.v8.component.a J = J(fVar, 0);
        if (J != null) {
            ar.e(J.nodeName(), fVar);
        } else {
            ar.k(fVar);
        }
    }

    public static void x(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        Object obj = ar.n(0, fVar).az;
        if (obj instanceof com.xunmeng.pinduoduo.lego.v8.component.s) {
            ((com.xunmeng.pinduoduo.lego.v8.component.s) obj).a();
        }
        ar.k(fVar);
    }

    public static void B(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (cVar != null && ar.m(fVar) != 0 && ar.n(0, fVar).aF == 2) {
            String aO = ar.n(0, fVar).aO();
            com.xunmeng.pinduoduo.lego.v8.component.a bH = cVar.bH(aO);
            if (bH != null) {
                ar.j(bH, fVar);
                return;
            }
            PLog.logD("LegoV8.fun", "legoGetElementById: " + aO + ", no dom element found!", "0");
            ar.k(fVar);
            return;
        }
        ar.k(fVar);
    }

    public static void F(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (cVar != null && ar.m(fVar) >= 2) {
            com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
            if (!(n.az instanceof com.xunmeng.pinduoduo.lego.v8.component.a)) {
                ar.k(fVar);
                return;
            }
            com.xunmeng.pinduoduo.lego.v8.parser.a aVar = new com.xunmeng.pinduoduo.lego.v8.parser.a(fVar.K(), true);
            aVar.fS(ar.n(1, fVar), fVar.K());
            ((com.xunmeng.pinduoduo.lego.v8.component.a) n.az).mergeAttribute(aVar);
            ar.k(fVar);
            return;
        }
        ar.k(fVar);
    }

    public static void G(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (cVar != null && ar.m(fVar) >= 3) {
            boolean z = false;
            com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
            if (!(n.az instanceof com.xunmeng.pinduoduo.lego.v8.component.a)) {
                ar.k(fVar);
                return;
            }
            if (ar.m(fVar) >= 4) {
                z = ar.n(3, fVar).bq();
            }
            if (com.xunmeng.pinduoduo.m2.core.a.x()) {
                if (n.az instanceof com.xunmeng.pinduoduo.lego.v8.component.m) {
                    xmg.mobilebase.lego.a.j.e(cVar, (com.xunmeng.pinduoduo.lego.v8.component.m) n.az, (Node) ar.n(1, fVar).az, (com.xunmeng.pinduoduo.lego.v8.component.a) ar.n(2, fVar).az, z);
                }
                ar.k(fVar);
                return;
            }
            com.xunmeng.pinduoduo.lego.v8.component.a aVar = (com.xunmeng.pinduoduo.lego.v8.component.a) n.az;
            if (aVar instanceof com.xunmeng.pinduoduo.lego.v8.component.m) {
                com.xunmeng.pinduoduo.lego.v8.component.m mVar = (com.xunmeng.pinduoduo.lego.v8.component.m) aVar;
                al alVar = new al();
                alVar.a(cVar);
                com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(1, fVar);
                com.xunmeng.pinduoduo.m2.core.ah n3 = ar.n(2, fVar);
                Node originNode = ((com.xunmeng.pinduoduo.lego.v8.component.a) n3.az).getOriginNode();
                if (!z) {
                    mVar.o((com.xunmeng.pinduoduo.lego.v8.component.a) n3.az, alVar.d((Node) n2.az));
                } else {
                    com.xunmeng.pinduoduo.lego.v8.component.a aVar2 = (com.xunmeng.pinduoduo.lego.v8.component.a) n3.az;
                    com.xunmeng.pinduoduo.lego.v8.component.a e = alVar.e((Node) n2.az, aVar2, true);
                    if (aVar2 != e) {
                        mVar.o(aVar2, e);
                    }
                }
                try {
                    mVar.getOriginNode().getElements().set(mVar.getOriginNode().getElements().indexOf(originNode), (Node) n2.az);
                } catch (Exception e2) {
                    ThrowableExtension.printStackTrace(e2);
                }
            }
            ar.k(fVar);
            return;
        }
        ar.k(fVar);
    }

    public static void H(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (cVar != null && ar.m(fVar) >= 3) {
            com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
            if (com.xunmeng.pinduoduo.m2.core.a.x()) {
                if (n.az instanceof com.xunmeng.pinduoduo.lego.v8.component.m) {
                    xmg.mobilebase.lego.a.j.f(cVar, (com.xunmeng.pinduoduo.lego.v8.component.m) n.az, ar.n(1, fVar).bt(), (Node) ar.n(2, fVar).az);
                }
                ar.k(fVar);
                return;
            } else if (!(n.az instanceof com.xunmeng.pinduoduo.lego.v8.component.a)) {
                ar.k(fVar);
                return;
            } else {
                com.xunmeng.pinduoduo.lego.v8.component.a aVar = (com.xunmeng.pinduoduo.lego.v8.component.a) n.az;
                com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(1, fVar);
                com.xunmeng.pinduoduo.m2.core.ah n3 = ar.n(2, fVar);
                if (aVar instanceof com.xunmeng.pinduoduo.lego.v8.component.m) {
                    com.xunmeng.pinduoduo.lego.v8.component.m mVar = (com.xunmeng.pinduoduo.lego.v8.component.m) aVar;
                    al alVar = new al();
                    alVar.a(cVar);
                    mVar.l(alVar.d((Node) n3.az), n2.bt(), false);
                    com.xunmeng.pinduoduo.aop_defensor.l.C(mVar.getOriginNode().getElements(), n2.bt(), (Node) n3.az);
                }
                ar.k(fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    private static com.xunmeng.pinduoduo.lego.v8.component.a K(com.xunmeng.pinduoduo.lego.v8.core.c cVar, com.xunmeng.pinduoduo.m2.core.ah ahVar) {
        if (ahVar != null && (ahVar.az instanceof Node)) {
            al alVar = new al();
            alVar.a(cVar);
            return alVar.d((Node) ahVar.az);
        }
        return null;
    }

    public static void A(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) >= 2 && (ar.n(0, fVar).az instanceof com.xunmeng.pinduoduo.lego.v8.component.a) && ar.n(1, fVar).bw()) {
            ar.f(((com.xunmeng.pinduoduo.lego.v8.component.a) ar.n(0, fVar).az).getAttribute().fW(ar.n(1, fVar).bt()), fVar);
        } else {
            ar.k(fVar);
        }
    }

    public static void C(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) < 2) {
            ar.k(fVar);
            return;
        }
        Node node = (Node) ar.n(0, fVar).az;
        if (fVar.K().aX()) {
            com.xunmeng.pinduoduo.lego.v8.parser.a aVar = new com.xunmeng.pinduoduo.lego.v8.parser.a(fVar.K(), true);
            aVar.fS(ar.n(1, fVar), fVar.K());
            node.getAttributeModel().fY(aVar);
        } else {
            node.getAttributeModel().fZ(ar.n(1, fVar).bz(), fVar.K());
        }
        ar.k(fVar);
    }

    public static void D(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (com.xunmeng.pinduoduo.m2.core.a.u()) {
            com.xunmeng.pinduoduo.lego.v8.component.a aVar = null;
            if (cVar != null && ar.m(fVar) > 1 && (ar.n(0, fVar).az instanceof com.xunmeng.pinduoduo.lego.v8.component.m)) {
                aVar = xmg.mobilebase.lego.a.j.c(cVar, (com.xunmeng.pinduoduo.lego.v8.component.m) ar.n(0, fVar).az, (Node) ar.n(1, fVar).az);
            }
            ar.j(aVar, fVar);
        } else if (cVar != null && ar.m(fVar) >= 2) {
            com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
            if (!(n.az instanceof com.xunmeng.pinduoduo.lego.v8.component.a)) {
                ar.k(fVar);
                return;
            }
            com.xunmeng.pinduoduo.lego.v8.component.a aVar2 = (com.xunmeng.pinduoduo.lego.v8.component.a) n.az;
            com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(1, fVar);
            if (aVar2 instanceof com.xunmeng.pinduoduo.lego.v8.component.m) {
                com.xunmeng.pinduoduo.lego.v8.component.m mVar = (com.xunmeng.pinduoduo.lego.v8.component.m) aVar2;
                al alVar = new al();
                alVar.a(cVar);
                com.xunmeng.pinduoduo.lego.v8.component.a d = alVar.d((Node) n2.az);
                mVar.addChildComponent(d, false);
                mVar.getOriginNode().addElement((Node) n2.az);
                ar.j(d, fVar);
                return;
            }
            ar.k(fVar);
        } else {
            ar.k(fVar);
        }
    }

    public static void E(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (com.xunmeng.pinduoduo.m2.core.a.u()) {
            if (ar.m(fVar) > 0 && (ar.n(0, fVar).az instanceof com.xunmeng.pinduoduo.lego.v8.component.a)) {
                xmg.mobilebase.lego.a.j.d(cVar, (com.xunmeng.pinduoduo.lego.v8.component.a) ar.n(0, fVar).az);
            }
            ar.k(fVar);
        } else if (ar.m(fVar) < 1) {
            ar.k(fVar);
        } else {
            com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
            if (n.az instanceof com.xunmeng.pinduoduo.lego.v8.component.a) {
                com.xunmeng.pinduoduo.lego.v8.component.a aVar = (com.xunmeng.pinduoduo.lego.v8.component.a) n.az;
                com.xunmeng.pinduoduo.lego.v8.component.m parent = aVar.getParent();
                Node originNode = aVar.getOriginNode();
                aVar.removeSelfFromParent();
                try {
                    parent.getOriginNode().getElements().remove(originNode);
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
            ar.k(fVar);
        }
    }

    public static void I(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (ar.m(fVar) < 1) {
            ar.k(fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF != 7 && n.aF != 10) {
            ar.f(((com.xunmeng.pinduoduo.lego.v8.component.a) n.az).isAttachedToWindow(), fVar);
        } else {
            ar.k(fVar);
        }
    }

    public static void t(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) throws Exception {
        if (ar.m(fVar) >= 1) {
            Object obj = ar.n(0, fVar).az;
            if (obj instanceof com.xunmeng.pinduoduo.lego.v8.component.a) {
                View view = ((com.xunmeng.pinduoduo.lego.v8.component.a) obj).getView();
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                double w = w(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0), cVar);
                double w2 = w(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1), cVar);
                double w3 = w(view.getWidth(), cVar);
                double w4 = w(view.getHeight(), cVar);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(LivePlayUrlEntity.PLUS_SIGN, w);
                jSONObject.put("y", w2);
                jSONObject.put("left", w);
                jSONObject.put("top", w2);
                jSONObject.put("width", w3);
                jSONObject.put("height", w4);
                jSONObject.put("right", w + w3);
                jSONObject.put("bottom", w2 + w4);
                ar.h(com.xunmeng.el.v8.c.a.e(jSONObject), fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void u(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) >= 1) {
            Object obj = ar.n(0, fVar).az;
            if (obj instanceof com.xunmeng.pinduoduo.lego.v8.component.a) {
                ar.j(((com.xunmeng.pinduoduo.lego.v8.component.a) obj).getParent(), fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static int v(Context context, int i, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        boolean z;
        com.xunmeng.pinduoduo.lego.service.n aE = cVar.aE();
        if (aE != null) {
            z = aE.h();
        } else {
            z = true;
        }
        if (z) {
            return com.xunmeng.pinduoduo.lego.v8.utils.b.x(cVar, i);
        }
        return com.xunmeng.pinduoduo.lego.v8.utils.b.u(context, i);
    }

    public static double w(int i, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        boolean z;
        com.xunmeng.pinduoduo.lego.service.n aE = cVar.aE();
        if (aE != null) {
            z = aE.h();
        } else {
            z = true;
        }
        if (z) {
            return com.xunmeng.pinduoduo.lego.v8.utils.b.w(cVar, i);
        }
        return com.xunmeng.pinduoduo.lego.v8.utils.b.v(cVar.bI(), i);
    }

    public static void y(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (ar.m(fVar) >= 1) {
            Object obj = ar.n(0, fVar).az;
            if (obj instanceof com.xunmeng.pinduoduo.lego.v8.component.a) {
                ar.c(v(com.xunmeng.pinduoduo.lego.dependency.a.g().l(), ((com.xunmeng.pinduoduo.lego.v8.component.a) obj).getView().getTop(), cVar), fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void z(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (ar.m(fVar) >= 1) {
            Object obj = ar.n(0, fVar).az;
            if (obj instanceof com.xunmeng.pinduoduo.lego.v8.component.a) {
                ar.c(v(com.xunmeng.pinduoduo.lego.dependency.a.g().l(), ((com.xunmeng.pinduoduo.lego.v8.component.a) obj).getView().getLeft(), cVar), fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void a() {
    }
}
