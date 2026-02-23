package com.xunmeng.pinduoduo.m2.m2function;

import com.xunmeng.pinduoduo.lego.v8.list.s;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.m2.core.ar;
import com.xunmeng.pinduoduo.pddplaycontrol.data.LivePlayUrlEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class w {
    public static void d(com.xunmeng.el.v8.core.f fVar) throws Exception {
        JSONArray jSONArray = new JSONArray();
        if (ar.m(fVar) == 0) {
            ar.h(com.xunmeng.el.v8.c.a.e(jSONArray), fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.az instanceof com.xunmeng.pinduoduo.lego.v8.list.s) {
            for (s.a aVar : ((com.xunmeng.pinduoduo.lego.v8.list.s) n.az).getVisibleCells()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("sectionIndex", aVar.f16927a);
                jSONObject.put("cellIndex", aVar.b);
                jSONArray.put(jSONObject);
            }
        }
        ar.h(com.xunmeng.el.v8.c.a.e(jSONArray), fVar);
    }

    public static void e(com.xunmeng.el.v8.core.f fVar) throws Exception {
        List<Integer> n;
        JSONArray jSONArray = new JSONArray();
        if (ar.m(fVar) == 0) {
            ar.h(com.xunmeng.el.v8.c.a.e(jSONArray), fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(0, fVar);
        if ((n2.az instanceof com.xunmeng.pinduoduo.lego.v8.component.ar) || (n2.az instanceof com.xunmeng.pinduoduo.lego.v8.component.o)) {
            if (n2.az instanceof com.xunmeng.pinduoduo.lego.v8.component.ar) {
                n = ((com.xunmeng.pinduoduo.lego.v8.component.ar) n2.az).m();
            } else {
                n = ((com.xunmeng.pinduoduo.lego.v8.component.o) n2.az).n();
            }
            for (Integer num : n) {
                jSONArray.put(num);
            }
        }
        ar.h(com.xunmeng.el.v8.c.a.e(jSONArray), fVar);
    }

    public static void b(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) < 2) {
            ar.k(fVar);
            return;
        }
        int i = 0;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(1, fVar);
        if (n.az instanceof Node) {
            Node node = (Node) n.az;
            if (n2.aE != null) {
                ArrayList arrayList = new ArrayList(n2.aJ);
                if (com.xunmeng.pinduoduo.m2.core.a.w()) {
                    while (i < n2.aJ) {
                        arrayList.add((Node) ((com.xunmeng.pinduoduo.m2.core.ah) n2.aE[i]).az);
                        i++;
                    }
                    xmg.mobilebase.lego.a.i.a(node, arrayList);
                    ar.k(fVar);
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                while (i < n2.aJ) {
                    com.xunmeng.pinduoduo.m2.core.ah ahVar = (com.xunmeng.pinduoduo.m2.core.ah) n2.aE[i];
                    com.xunmeng.pinduoduo.lego.v8.list.k kVar = new com.xunmeng.pinduoduo.lego.v8.list.k();
                    x((Node) ahVar.az, kVar, node.getAttributeModel().bD);
                    arrayList2.add(kVar);
                    arrayList.add((Node) ahVar.az);
                    i++;
                }
                node.getElements().addAll(arrayList);
                com.xunmeng.pinduoduo.lego.v8.list.j jVar = (com.xunmeng.pinduoduo.lego.v8.list.j) node.tag;
                if (jVar != null) {
                    jVar.i(arrayList2);
                    jVar.notifyDataSetChanged();
                }
            }
        }
        ar.k(fVar);
    }

    public static void c(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) < 2) {
            ar.k(fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(1, fVar);
        if (n.az instanceof com.xunmeng.pinduoduo.lego.v8.list.s) {
            ((com.xunmeng.pinduoduo.lego.v8.list.s) n.az).t((Node) n2.az);
        }
        ar.k(fVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void f(com.xunmeng.el.v8.core.f r13) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.m2.m2function.w.f(com.xunmeng.el.v8.core.f):void");
    }

    public static void g(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) < 3) {
            ar.k(fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(1, fVar);
        com.xunmeng.pinduoduo.m2.core.ah n3 = ar.n(2, fVar);
        if ((n.az instanceof com.xunmeng.pinduoduo.lego.v8.list.s) && (n3.az instanceof Node)) {
            ((com.xunmeng.pinduoduo.lego.v8.list.s) n.az).u(n2.bt(), (Node) n3.az);
        }
        ar.k(fVar);
    }

    public static void h(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) < 2) {
            ar.k(fVar);
            return;
        }
        Object obj = ar.n(0, fVar).az;
        if (obj instanceof Node) {
            Node node = (Node) obj;
            int bt = ar.n(1, fVar).bt();
            if (bt >= com.xunmeng.pinduoduo.aop_defensor.l.u(node.getElements())) {
                ar.k(fVar);
                return;
            } else if (com.xunmeng.pinduoduo.m2.core.a.w()) {
                xmg.mobilebase.lego.a.i.d(node, bt);
                ar.k(fVar);
                return;
            } else {
                node.getElements().remove(bt);
                com.xunmeng.pinduoduo.lego.v8.list.j jVar = (com.xunmeng.pinduoduo.lego.v8.list.j) node.tag;
                if (jVar != null) {
                    jVar.k(bt);
                    jVar.notifyDataSetChanged();
                }
            }
        }
        ar.k(fVar);
    }

    public static void i(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) < 2) {
            ar.k(fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(1, fVar);
        if (n.az instanceof com.xunmeng.pinduoduo.lego.v8.list.s) {
            ((com.xunmeng.pinduoduo.lego.v8.list.s) n.az).w(n2.bt());
        }
        ar.k(fVar);
    }

    public static void j(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) < 3) {
            ar.k(fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.az instanceof Node) {
            Node node = (Node) n.az;
            int bt = ar.n(1, fVar).bt();
            if (bt >= com.xunmeng.pinduoduo.aop_defensor.l.u(node.getElements())) {
                ar.k(fVar);
                return;
            }
            com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(2, fVar);
            if (n2.az instanceof Node) {
                Node node2 = (Node) n2.az;
                if (com.xunmeng.pinduoduo.m2.core.a.w()) {
                    xmg.mobilebase.lego.a.i.c(node, bt, node2);
                    ar.k(fVar);
                    return;
                }
                node.getElements().set(bt, node2);
                com.xunmeng.pinduoduo.lego.v8.list.j jVar = (com.xunmeng.pinduoduo.lego.v8.list.j) node.tag;
                ArrayList arrayList = new ArrayList();
                com.xunmeng.pinduoduo.lego.v8.list.k kVar = new com.xunmeng.pinduoduo.lego.v8.list.k();
                x(node2, kVar, node.getAttributeModel().bD);
                arrayList.add(kVar);
                if (jVar != null) {
                    jVar.k(bt);
                    jVar.j(bt, arrayList);
                    jVar.notifyDataSetChanged();
                }
            }
        }
        ar.k(fVar);
    }

    public static void k(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) < 3) {
            ar.k(fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(1, fVar);
        com.xunmeng.pinduoduo.m2.core.ah n3 = ar.n(2, fVar);
        if ((n.az instanceof com.xunmeng.pinduoduo.lego.v8.list.s) && (n3.az instanceof Node)) {
            ((com.xunmeng.pinduoduo.lego.v8.list.s) n.az).v(n2.bt(), (Node) n3.az);
        }
        ar.k(fVar);
    }

    public static void l(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) < 2) {
            ar.k(fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.az instanceof com.xunmeng.pinduoduo.lego.v8.list.s) {
            com.xunmeng.pinduoduo.lego.v8.list.s sVar = (com.xunmeng.pinduoduo.lego.v8.list.s) n.az;
            JSONObject jSONObject = (JSONObject) com.xunmeng.el.v8.c.a.f(ar.n(1, fVar), null);
            if (jSONObject.opt("y") instanceof Number) {
                sVar.l(-com.xunmeng.pinduoduo.lego.v8.parser.d.a(((Number) jSONObject.opt("y")).floatValue(), fVar.K()), com.xunmeng.pinduoduo.aop_defensor.l.R("smooth", jSONObject.optString("behavior")));
            }
        }
        ar.k(fVar);
    }

    public static void m(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        float f;
        cVar.bw().i("LegoList", "ListDOMElement_scrollToPositionWithOffset");
        int m = ar.m(fVar);
        if (m < 2) {
            ar.k(fVar);
            return;
        }
        boolean z = false;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.az instanceof com.xunmeng.pinduoduo.lego.v8.list.s) {
            com.xunmeng.pinduoduo.lego.v8.list.s sVar = (com.xunmeng.pinduoduo.lego.v8.list.s) n.az;
            JSONObject jSONObject = (JSONObject) com.xunmeng.el.v8.c.a.f(ar.n(1, fVar), null);
            Object opt = jSONObject.opt("position");
            Object opt2 = jSONObject.opt("offsetY");
            if (m >= 3 && ar.n(2, fVar).bq()) {
                z = true;
            }
            if (m >= 4) {
                f = ar.n(3, fVar).bs();
            } else {
                f = -1.0f;
            }
            if ((opt instanceof Number) && (opt2 instanceof Number)) {
                sVar.i(((Number) opt).intValue(), (int) com.xunmeng.pinduoduo.lego.v8.parser.d.b(((Number) opt2).floatValue(), fVar.K()), z, f);
            }
        }
        ar.k(fVar);
    }

    public static void n(com.xunmeng.el.v8.core.f fVar) {
        boolean bq;
        int m = ar.m(fVar);
        if (m < 2) {
            ar.k(fVar);
            return;
        }
        int i = 0;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.az instanceof com.xunmeng.pinduoduo.lego.v8.list.s) {
            com.xunmeng.pinduoduo.lego.v8.list.s sVar = (com.xunmeng.pinduoduo.lego.v8.list.s) n.az;
            String aO = ar.n(1, fVar).aO();
            if (m < 3) {
                bq = false;
            } else {
                bq = ar.n(2, fVar).bq();
            }
            if (m >= 4) {
                i = com.xunmeng.pinduoduo.lego.v8.parser.d.a(ar.n(3, fVar).br(), fVar.K());
            }
            sVar.m(aO, bq, -i);
        }
        ar.k(fVar);
    }

    public static void o(com.xunmeng.el.v8.core.f fVar) {
        com.xunmeng.pinduoduo.m2.core.ah ahVar;
        if (ar.m(fVar) < 2) {
            ar.k(fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(1, fVar);
        if (n.az instanceof com.xunmeng.pinduoduo.lego.v8.list.s) {
            Node x = ((com.xunmeng.pinduoduo.lego.v8.list.s) n.az).x(n2.bt());
            if (x == null) {
                ahVar = com.xunmeng.pinduoduo.m2.core.ah.bn();
            } else {
                ahVar = new com.xunmeng.pinduoduo.m2.core.ah(x);
            }
            ar.h(ahVar, fVar);
            return;
        }
        ar.k(fVar);
    }

    public static void p(com.xunmeng.el.v8.core.f fVar) {
        int i;
        JSONObject jSONObject;
        com.xunmeng.pinduoduo.m2.core.ah n;
        int m = ar.m(fVar);
        if (m >= 2) {
            boolean z = false;
            if (ar.n(0, fVar).az instanceof com.xunmeng.pinduoduo.lego.v8.component.o) {
                com.xunmeng.pinduoduo.lego.v8.component.o oVar = (com.xunmeng.pinduoduo.lego.v8.component.o) ar.n(0, fVar).az;
                int bt = ar.n(1, fVar).bt();
                if (m > 2) {
                    i = ar.n(2, fVar).bt();
                } else {
                    i = Integer.MAX_VALUE;
                }
                ArrayList arrayList = new ArrayList();
                if (m > 3 && (n = ar.n(3, fVar)) != null) {
                    for (int i2 = 0; i2 < n.aJ; i2++) {
                        com.xunmeng.pinduoduo.m2.core.ah ahVar = (com.xunmeng.pinduoduo.m2.core.ah) n.aE[i2];
                        if (ahVar.az instanceof Node) {
                            arrayList.add((Node) ahVar.az);
                        }
                    }
                }
                if (m > 4) {
                    Object f = com.xunmeng.el.v8.c.a.f(ar.n(4, fVar), fVar);
                    if (f instanceof JSONObject) {
                        jSONObject = (JSONObject) f;
                    } else {
                        jSONObject = new JSONObject();
                    }
                    z = jSONObject.optBoolean("enable");
                }
                List<Node> i3 = oVar.i(bt, i, arrayList, z);
                com.xunmeng.pinduoduo.m2.core.ah bf = com.xunmeng.pinduoduo.m2.core.ah.bf(com.xunmeng.pinduoduo.aop_defensor.l.u(i3), fVar);
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(i3);
                while (V.hasNext()) {
                    bf.bN(com.xunmeng.pinduoduo.m2.core.ah.aY((Node) V.next(), fVar));
                }
                ar.h(bf, fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void q(com.xunmeng.el.v8.core.f fVar) {
        if (ar.m(fVar) < 2) {
            ar.k(fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.az instanceof com.xunmeng.pinduoduo.lego.v8.component.o) {
            com.xunmeng.pinduoduo.lego.v8.component.o oVar = (com.xunmeng.pinduoduo.lego.v8.component.o) n.az;
            JSONObject jSONObject = (JSONObject) com.xunmeng.el.v8.c.a.f(ar.n(1, fVar), null);
            if (jSONObject.opt(LivePlayUrlEntity.PLUS_SIGN) instanceof Number) {
                oVar.l(-com.xunmeng.pinduoduo.lego.v8.parser.d.a(((Number) jSONObject.opt(LivePlayUrlEntity.PLUS_SIGN)).floatValue(), fVar.K()), com.xunmeng.pinduoduo.aop_defensor.l.R("smooth", jSONObject.optString("behavior")));
            }
        }
        ar.k(fVar);
    }

    public static void r(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        float f;
        cVar.bw().i("LegoList", "HorizontalListDOMElement_scrollToPositionWithOffset");
        int m = ar.m(fVar);
        if (m < 2) {
            ar.k(fVar);
            return;
        }
        boolean z = false;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.az instanceof com.xunmeng.pinduoduo.lego.v8.component.o) {
            com.xunmeng.pinduoduo.lego.v8.component.o oVar = (com.xunmeng.pinduoduo.lego.v8.component.o) n.az;
            JSONObject jSONObject = (JSONObject) com.xunmeng.el.v8.c.a.f(ar.n(1, fVar), null);
            Object opt = jSONObject.opt("position");
            Object opt2 = jSONObject.opt("offsetX");
            if (m >= 3 && ar.n(2, fVar).bq()) {
                z = true;
            }
            if (m >= 4) {
                f = ar.n(3, fVar).bs();
            } else {
                f = -1.0f;
            }
            if ((opt instanceof Number) && (opt2 instanceof Number)) {
                oVar.m(((Number) opt).intValue(), (int) com.xunmeng.pinduoduo.lego.v8.parser.d.b(((Number) opt2).floatValue(), fVar.K()), z, f);
            }
        }
        ar.k(fVar);
    }

    public static void s(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        int i;
        int i2;
        JSONObject jSONObject;
        cVar.bw().c("LegoList", 151101, "RecylerHorizontalListDOMElement_spliceCell");
        int m = ar.m(fVar);
        if (m >= 2) {
            boolean z = false;
            if (ar.n(0, fVar).az instanceof com.xunmeng.pinduoduo.lego.v8.component.ar) {
                com.xunmeng.pinduoduo.lego.v8.component.ar arVar = (com.xunmeng.pinduoduo.lego.v8.component.ar) ar.n(0, fVar).az;
                int bt = ar.n(1, fVar).bt();
                if (m > 2) {
                    i = ar.n(2, fVar).bt();
                } else {
                    i = Integer.MAX_VALUE;
                }
                if (m > 3) {
                    i2 = ar.n(3, fVar).bt();
                } else {
                    i2 = 0;
                }
                if (m > 4) {
                    Object f = com.xunmeng.el.v8.c.a.f(ar.n(4, fVar), fVar);
                    if (f instanceof JSONObject) {
                        jSONObject = (JSONObject) f;
                    } else {
                        jSONObject = new JSONObject();
                    }
                    z = jSONObject.optBoolean("enable");
                }
                List<Node> f2 = arVar.f(bt, i, i2, z);
                com.xunmeng.pinduoduo.m2.core.ah bf = com.xunmeng.pinduoduo.m2.core.ah.bf(com.xunmeng.pinduoduo.aop_defensor.l.u(f2), fVar);
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(f2);
                while (V.hasNext()) {
                    bf.bN(com.xunmeng.pinduoduo.m2.core.ah.aY((Node) V.next(), fVar));
                }
                ar.h(bf, fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void t(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        cVar.bw().c("LegoList", 151103, "RecylerHorizontalListDOMElement_scrollTo");
        if (ar.m(fVar) < 2) {
            ar.k(fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.az instanceof com.xunmeng.pinduoduo.lego.v8.component.ar) {
            com.xunmeng.pinduoduo.lego.v8.component.ar arVar = (com.xunmeng.pinduoduo.lego.v8.component.ar) n.az;
            JSONObject jSONObject = (JSONObject) com.xunmeng.el.v8.c.a.f(ar.n(1, fVar), null);
            if (jSONObject.opt(LivePlayUrlEntity.PLUS_SIGN) instanceof Number) {
                arVar.i(-com.xunmeng.pinduoduo.lego.v8.parser.d.a(((Number) jSONObject.opt(LivePlayUrlEntity.PLUS_SIGN)).floatValue(), fVar.K()), com.xunmeng.pinduoduo.aop_defensor.l.R("smooth", jSONObject.optString("behavior")));
            }
        }
        ar.k(fVar);
    }

    public static void u(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        float f;
        cVar.bw().i("LegoList", "RecylerHorizontalListDOMElement_scrollToPositionWithOffset");
        int m = ar.m(fVar);
        if (m < 2) {
            ar.k(fVar);
            return;
        }
        boolean z = false;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.az instanceof com.xunmeng.pinduoduo.lego.v8.component.ar) {
            com.xunmeng.pinduoduo.lego.v8.component.ar arVar = (com.xunmeng.pinduoduo.lego.v8.component.ar) n.az;
            JSONObject jSONObject = (JSONObject) com.xunmeng.el.v8.c.a.f(ar.n(1, fVar), null);
            Object opt = jSONObject.opt("position");
            Object opt2 = jSONObject.opt("offsetX");
            if (m >= 3 && ar.n(2, fVar).bq()) {
                z = true;
            }
            if (m >= 4) {
                f = ar.n(3, fVar).bs();
            } else {
                f = -1.0f;
            }
            if ((opt instanceof Number) && (opt2 instanceof Number)) {
                arVar.j(((Number) opt).intValue(), (int) com.xunmeng.pinduoduo.lego.v8.parser.d.b(((Number) opt2).floatValue(), fVar.K()), z, f);
            }
        }
        ar.k(fVar);
    }

    public static void v(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        cVar.bw().c("LegoList", 151102, "RecylerHorizontalListDOMElement_scrollBy");
        if (ar.m(fVar) < 3) {
            ar.k(fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.az instanceof com.xunmeng.pinduoduo.lego.v8.component.ar) {
            ((com.xunmeng.pinduoduo.lego.v8.component.ar) n.az).l(com.xunmeng.pinduoduo.lego.v8.parser.d.a(ar.n(1, fVar).br(), fVar.K()), ar.n(2, fVar).bq());
        }
        ar.k(fVar);
    }

    public static void w(com.xunmeng.el.v8.core.f fVar) {
        boolean bq;
        int m = ar.m(fVar);
        if (m < 2) {
            ar.k(fVar);
            return;
        }
        int i = 0;
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.az instanceof com.xunmeng.pinduoduo.lego.v8.list.s) {
            com.xunmeng.pinduoduo.lego.v8.list.s sVar = (com.xunmeng.pinduoduo.lego.v8.list.s) n.az;
            JSONObject jSONObject = (JSONObject) com.xunmeng.el.v8.c.a.f(ar.n(1, fVar), null);
            s.a aVar = new s.a();
            aVar.f16927a = jSONObject.optInt("sectionIndex", -1);
            aVar.b = jSONObject.optInt("cellIndex", -1);
            if (m < 3) {
                bq = false;
            } else {
                bq = ar.n(2, fVar).bq();
            }
            if (m >= 4) {
                i = com.xunmeng.pinduoduo.lego.v8.parser.d.a(ar.n(3, fVar).br(), fVar.K());
            }
            sVar.n(aVar, bq, -i);
        }
        ar.k(fVar);
    }

    private static void x(Node node, com.xunmeng.pinduoduo.lego.v8.list.k kVar, String str) {
        kVar.e(node);
        kVar.c(node.getAttributeModel().bC);
        kVar.k(node.getAttributeModel().bR);
        kVar.m(node.getAttributeModel().cT);
        kVar.q(node.getAttributeModel().ar);
        kVar.g(str);
        if (node.getAttributeModel().bO > 0) {
            kVar.o(node.getAttributeModel().bO);
        }
    }

    public static void a() {
    }
}
