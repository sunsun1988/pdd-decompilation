package com.xunmeng.pinduoduo.m2.m2function;

import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.RecyclerView;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.m2.core.ar;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class x {
    private static void e(boolean z, RecyclerView recyclerView) {
        if (z) {
            recyclerView.setItemAnimator(new DefaultItemAnimator());
        } else if (recyclerView.getItemAnimator() != null) {
            recyclerView.setItemAnimator(null);
        }
    }

    public static void a(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        boolean z;
        if (ar.m(fVar) < 2) {
            ar.k(fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        boolean z2 = true;
        int bt = ar.n(1, fVar).bt();
        if (ar.m(fVar) > 2 && ar.n(2, fVar).bq()) {
            z = true;
        } else {
            z = false;
        }
        if (n.az instanceof Node) {
            Node node = (Node) n.az;
            ArrayList arrayList = new ArrayList();
            com.xunmeng.pinduoduo.lego.v8.list.j jVar = (com.xunmeng.pinduoduo.lego.v8.list.j) node.tag;
            if (jVar instanceof com.xunmeng.pinduoduo.lego.v8.list.recycler.a) {
                z2 = ((com.xunmeng.pinduoduo.lego.v8.list.recycler.a) jVar).q();
            }
            if (jVar != null) {
                int itemCount = jVar.getItemCount();
                for (int i = 0; i < bt; i++) {
                    com.xunmeng.pinduoduo.lego.v8.list.recycler.c cVar2 = new com.xunmeng.pinduoduo.lego.v8.list.recycler.c(cVar);
                    cVar2.g(node.getAttributeModel().bD);
                    cVar2.t(node.getAttributeModel().eo);
                    cVar2.s(itemCount + i);
                    cVar2.u(z2);
                    arrayList.add(cVar2);
                }
                jVar.i(arrayList);
                node.getAttributeModel().en += bt;
                e(z, jVar.g());
                jVar.notifyItemRangeChanged(itemCount, bt);
            }
        }
        ar.k(fVar);
    }

    public static void b(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        boolean z;
        if (ar.m(fVar) < 2) {
            ar.k(fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        boolean z2 = true;
        com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(1, fVar);
        if (ar.m(fVar) > 2 && ar.n(2, fVar).bq()) {
            z = true;
        } else {
            z = false;
        }
        if (n.az instanceof Node) {
            Node node = (Node) n.az;
            com.xunmeng.pinduoduo.lego.v8.list.j jVar = (com.xunmeng.pinduoduo.lego.v8.list.j) node.tag;
            if (jVar instanceof com.xunmeng.pinduoduo.lego.v8.list.recycler.a) {
                z2 = ((com.xunmeng.pinduoduo.lego.v8.list.recycler.a) jVar).q();
            }
            if (jVar != null) {
                e(z, jVar.g());
                for (int i = 0; i < n2.aJ; i++) {
                    int bt = ((com.xunmeng.pinduoduo.m2.core.ah) n2.aE[i]).bt();
                    if (bt >= jVar.getItemCount()) {
                        com.xunmeng.pinduoduo.lego.log.d.e("replaceCell", "replace参数越界, index:" + bt);
                    } else {
                        com.xunmeng.pinduoduo.lego.v8.list.recycler.c cVar2 = new com.xunmeng.pinduoduo.lego.v8.list.recycler.c(cVar);
                        cVar2.g(node.getAttributeModel().bD);
                        cVar2.t(node.getAttributeModel().eo);
                        cVar2.s(bt);
                        cVar2.u(z2);
                        jVar.k(bt);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(cVar2);
                        jVar.j(bt, arrayList);
                        jVar.notifyItemChanged(bt);
                    }
                }
            }
        }
        ar.k(fVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(com.xunmeng.el.v8.core.f r12, com.xunmeng.pinduoduo.lego.v8.core.c r13) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.m2.m2function.x.c(com.xunmeng.el.v8.core.f, com.xunmeng.pinduoduo.lego.v8.core.c):void");
    }

    public static void d(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (ar.m(fVar) < 2) {
            ar.k(fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        boolean z = true;
        com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(1, fVar);
        z = (ar.m(fVar) <= 2 || !ar.n(2, fVar).bq()) ? false : false;
        if (n.az instanceof Node) {
            Node node = (Node) n.az;
            com.xunmeng.pinduoduo.lego.v8.list.j jVar = (com.xunmeng.pinduoduo.lego.v8.list.j) node.tag;
            if (jVar != null) {
                int i = n2.aJ;
                Integer[] numArr = new Integer[i];
                for (int i2 = 0; i2 < n2.aJ; i2++) {
                    numArr[i2] = Integer.valueOf(((com.xunmeng.pinduoduo.m2.core.ah) n2.aE[i2]).bt());
                }
                Arrays.sort(numArr, new Comparator<Integer>() { // from class: com.xunmeng.pinduoduo.m2.m2function.x.1
                    @Override // java.util.Comparator
                    /* renamed from: a */
                    public int compare(Integer num, Integer num2) {
                        return com.xunmeng.pinduoduo.aop_defensor.p.b(num2) - com.xunmeng.pinduoduo.aop_defensor.p.b(num);
                    }
                });
                e(z, jVar.g());
                for (int i3 = 0; i3 < i; i3++) {
                    int b = com.xunmeng.pinduoduo.aop_defensor.p.b(numArr[i3]);
                    jVar.k(b);
                    jVar.notifyItemRemoved(b);
                }
                node.getAttributeModel().en -= i;
                for (int i4 = 0; i4 < jVar.getItemCount(); i4++) {
                    ((com.xunmeng.pinduoduo.lego.v8.list.recycler.c) jVar.l(i4)).s(i4);
                }
            }
        }
        ar.k(fVar);
    }
}
