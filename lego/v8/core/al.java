package com.xunmeng.pinduoduo.lego.v8.core;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class al implements x {
    private static com.xunmeng.pinduoduo.lego.v8.component.a[] l = new com.xunmeng.pinduoduo.lego.v8.component.a[0];
    c f;
    Node g;
    com.xunmeng.pinduoduo.lego.v8.component.a h;
    aj i;

    private void m(com.xunmeng.pinduoduo.lego.v8.component.a<?> aVar, Set<com.xunmeng.pinduoduo.lego.v8.component.u> set) {
        if (aVar == null) {
            return;
        }
        if (aVar instanceof com.xunmeng.pinduoduo.lego.v8.component.u) {
            set.add((com.xunmeng.pinduoduo.lego.v8.component.u) aVar);
            return;
        }
        List<com.xunmeng.pinduoduo.lego.v8.component.a> children = aVar.getChildren();
        if (children != null && com.xunmeng.pinduoduo.aop_defensor.l.u(children) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(children);
            while (V.hasNext()) {
                m((com.xunmeng.pinduoduo.lego.v8.component.a) V.next(), set);
            }
        }
    }

    private boolean o() {
        c cVar = this.f;
        if (cVar != null && cVar.cf() != null && this.f.cf().c != null) {
            return this.f.cf().c.b;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.x
    public void a(c cVar) {
        this.f = cVar;
        this.i = aj.a();
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.x
    public com.xunmeng.pinduoduo.lego.v8.component.a d(Node node) {
        this.g = node;
        return j();
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.x
    public com.xunmeng.pinduoduo.lego.v8.component.a e(Node node, com.xunmeng.pinduoduo.lego.v8.component.a aVar, boolean z) {
        Class<?> b;
        com.xunmeng.pinduoduo.lego.v8.component.a aVar2;
        boolean z2;
        com.xunmeng.pinduoduo.lego.v8.component.a aVar3;
        if (aVar == null) {
            return n(node);
        }
        if (z && !p(node, aVar)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Om", "0");
            return n(node);
        } else if (o() && node == aVar.getOriginNode()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073OV", "0");
            if (this.f.ba()) {
                aVar.setReused(true);
            }
            return aVar;
        } else {
            aVar.diffAttribute(node.getAttributeModel(), node);
            aVar.setReused(true);
            if (!(aVar instanceof com.xunmeng.pinduoduo.lego.v8.component.m)) {
                return aVar;
            }
            List<Node> elements = node.getElements();
            HashSet hashSet = new HashSet();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(elements);
            while (V.hasNext()) {
                Node node2 = (Node) V.next();
                if (node2.getAttributeModel().fW(260)) {
                    hashSet.add(node2.getAttributeModel().ee);
                }
            }
            List<com.xunmeng.pinduoduo.lego.v8.component.a> children = aVar.getChildren();
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(children);
            while (V2.hasNext()) {
                com.xunmeng.pinduoduo.lego.v8.component.a aVar4 = (com.xunmeng.pinduoduo.lego.v8.component.a) V2.next();
                if (aVar4.getAttribute().fW(260) && hashSet.contains(aVar4.getAttribute().ee)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, aVar4.getAttribute().ee, aVar4);
                } else {
                    if (!hashMap2.containsKey(aVar4.getClass())) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, aVar4.getClass(), new LinkedList());
                    }
                    ((List) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap2, aVar4.getClass())).add(aVar4);
                }
            }
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(elements);
            com.xunmeng.pinduoduo.lego.v8.component.a[] aVarArr = new com.xunmeng.pinduoduo.lego.v8.component.a[u];
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(elements); i++) {
                Node node3 = (Node) com.xunmeng.pinduoduo.aop_defensor.l.y(elements, i);
                if (com.xunmeng.pinduoduo.aop_defensor.l.M(hashMap) > 0 && node3.getAttributeModel().fW(260) && hashMap.containsKey(node3.getAttributeModel().ee)) {
                    com.xunmeng.pinduoduo.lego.v8.component.a aVar5 = (com.xunmeng.pinduoduo.lego.v8.component.a) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, node3.getAttributeModel().ee);
                    if (node.getAttributeModel().fW(261) && !node.getAttributeModel().ef) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        aVar3 = e(node3, aVar5, true);
                    } else {
                        aVar3 = aVar5;
                    }
                    aVarArr[i] = aVar3;
                    if (aVar3 == aVar5) {
                        hashMap.remove(node3.getAttributeModel().ee);
                    }
                } else {
                    int op = node3.getOp();
                    if (op == -1) {
                        b = this.f.bi(node3.getCustomType()).a();
                    } else {
                        b = ag.b(op);
                    }
                    List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap2, b);
                    if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                        aVar2 = (com.xunmeng.pinduoduo.lego.v8.component.a) list.remove(0);
                    } else {
                        aVar2 = null;
                    }
                    aVarArr[i] = e(node3, aVar2, false);
                }
            }
            aVar.detachAllComFromParent();
            for (int i2 = 0; i2 < u; i2++) {
                com.xunmeng.pinduoduo.lego.v8.component.a aVar6 = aVarArr[i2];
                if (aVar6.isReused()) {
                    aVar6.setReused(false);
                    aVar.attachComToParent(aVar6, i2);
                } else {
                    ((com.xunmeng.pinduoduo.lego.v8.component.m) aVar).j(aVar6);
                }
            }
            ((com.xunmeng.pinduoduo.lego.v8.component.m) aVar).m();
            for (com.xunmeng.pinduoduo.lego.v8.component.a aVar7 : hashMap.values()) {
                aVar.removeDetachedCom(aVar7);
            }
            for (List list2 : hashMap2.values()) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(list2) != 0) {
                    Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
                    while (V3.hasNext()) {
                        aVar.removeDetachedCom((com.xunmeng.pinduoduo.lego.v8.component.a) V3.next());
                    }
                }
            }
            return aVar;
        }
    }

    public com.xunmeng.pinduoduo.lego.v8.component.a k(Node node, com.xunmeng.pinduoduo.lego.v8.component.a aVar) {
        if (aVar == null) {
            return n(node);
        }
        if (!p(node, aVar)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Om", "0");
            return n(node);
        }
        aVar.diffAttribute(node.getAttributeModel(), node);
        List<Node> elements = node.getElements();
        List<com.xunmeng.pinduoduo.lego.v8.component.a> children = aVar.getChildren();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(elements); i++) {
            Node node2 = (Node) com.xunmeng.pinduoduo.aop_defensor.l.y(elements, i);
            com.xunmeng.pinduoduo.lego.v8.component.a aVar2 = null;
            if (i < com.xunmeng.pinduoduo.aop_defensor.l.u(children)) {
                aVar2 = (com.xunmeng.pinduoduo.lego.v8.component.a) com.xunmeng.pinduoduo.aop_defensor.l.y(children, i);
            }
            arrayList.add(k(node2, aVar2));
        }
        if (!q(children, arrayList)) {
            PLog.logD(com.pushsdk.a.d, "\u0005\u00073ON", "0");
            aVar.removeAllComponent();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
            while (V.hasNext()) {
                aVar.addChildComponent((com.xunmeng.pinduoduo.lego.v8.component.a) V.next(), false);
            }
        }
        return aVar;
    }

    private com.xunmeng.pinduoduo.lego.v8.component.a n(Node node) {
        com.xunmeng.pinduoduo.lego.v8.component.a b;
        int op = node.getOp();
        if (op == -1) {
            b = this.i.c(node.getCustomType(), this.f, node);
        } else {
            b = this.i.b(op, this.f, node);
        }
        if (b == null) {
            this.f.bw().e("LegoManagerImpl", "component name with %s is not existed", Integer.valueOf(op));
            return null;
        }
        this.f.f16842a++;
        b.setAttribute(node.getAttributeModel(), node);
        List<Node> elements = node.getElements();
        if (elements != null && com.xunmeng.pinduoduo.aop_defensor.l.u(elements) > 0 && (b instanceof com.xunmeng.pinduoduo.lego.v8.component.m)) {
            ArrayList arrayList = new ArrayList(com.xunmeng.pinduoduo.aop_defensor.l.u(elements));
            try {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(elements);
                while (V.hasNext()) {
                    com.xunmeng.pinduoduo.lego.v8.component.a n = n((Node) V.next());
                    if (n != null) {
                        arrayList.add(n);
                    }
                }
            } finally {
                b.addChildComponentBatch((com.xunmeng.pinduoduo.lego.v8.component.a[]) arrayList.toArray(l));
            }
        }
        return b;
    }

    private boolean p(Node node, com.xunmeng.pinduoduo.lego.v8.component.a aVar) {
        if (node.getOp() == -1) {
            if (this.f.bi(node.getCustomType()).a() == aVar.getClass()) {
                return true;
            }
            return false;
        } else if (ag.b(node.getOp()) == aVar.getClass()) {
            return true;
        } else {
            return false;
        }
    }

    private boolean q(List list, List list2) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) != com.xunmeng.pinduoduo.aop_defensor.l.u(list2)) {
            return false;
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.y(list, i) != com.xunmeng.pinduoduo.aop_defensor.l.y(list2, i)) {
                return false;
            }
        }
        return true;
    }

    public com.xunmeng.pinduoduo.lego.v8.component.a j() {
        boolean z;
        c cVar;
        long currentTimeMillis = System.currentTimeMillis();
        PLog.logD(com.pushsdk.a.d, "\u0005\u00073NI", "0");
        if (this.h != null && (cVar = this.f) != null && cVar.bY()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            PLog.logD(com.pushsdk.a.d, "\u0005\u00073NJ", "0");
            HashSet hashSet = new HashSet();
            m(this.h, hashSet);
            Node node = this.g;
            if (node != null) {
                this.h = k(node, this.h);
            }
            if (hashSet.size() > 0) {
                PLog.logD(com.pushsdk.a.d, "\u0005\u00073NN", "0");
                Set<com.xunmeng.pinduoduo.lego.v8.component.u> hashSet2 = new HashSet<>();
                m(this.h, hashSet2);
                for (com.xunmeng.pinduoduo.lego.v8.component.u uVar : hashSet) {
                    if (!hashSet2.contains(uVar)) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Ob", "0");
                        uVar.o();
                    }
                }
            }
        } else {
            Node node2 = this.g;
            if (node2 != null) {
                this.h = k(node2, this.h);
            }
        }
        PLog.logD(com.pushsdk.a.d, "\u0005\u00073Oc\u0005\u0007%d", "0", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
        return this.h;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.x
    public void b(c cVar) {
        this.f = cVar;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.x
    public c c() {
        return this.f;
    }
}
