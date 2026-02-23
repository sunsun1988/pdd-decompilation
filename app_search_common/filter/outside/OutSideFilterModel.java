package com.xunmeng.pinduoduo.app_search_common.filter.outside;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_search_common.filter.AbsLocalFilterModel;
import com.xunmeng.pinduoduo.app_search_common.filter.outside.a;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class OutSideFilterModel extends AbsLocalFilterModel<List<a>> {
    @Override // com.xunmeng.pinduoduo.app_search_common.filter.AbsLocalFilterModel
    /* renamed from: a */
    public void d(List<a> list) {
        if (this.f != 0 && list != null && list != this.f) {
            ArrayList arrayList = new ArrayList();
            List list2 = (List) this.f;
            CollectionUtils.removeNull(list2);
            CollectionUtils.removeNull(list);
            Iterator V = l.V(list);
            while (V.hasNext()) {
                a aVar = (a) V.next();
                int indexOf = list2.indexOf(aVar);
                if (indexOf >= 0) {
                    a aVar2 = (a) l.y(list2, indexOf);
                    aVar.setTemporarySelected(aVar2.isTemporarySelected());
                    aVar.commitSelected(true);
                    if (t(aVar)) {
                        if (aVar.isTemporarySelected()) {
                            arrayList.add(aVar);
                        }
                    } else {
                        List<a.C0422a> p = aVar2.p();
                        List<a.C0422a> p2 = aVar.p();
                        if (!p.isEmpty()) {
                            Iterator V2 = l.V(p);
                            while (V2.hasNext()) {
                                a.C0422a c0422a = (a.C0422a) V2.next();
                                int indexOf2 = p2.indexOf(c0422a);
                                if (indexOf2 >= 0) {
                                    a.C0422a c0422a2 = (a.C0422a) l.y(p2, indexOf2);
                                    c0422a2.setTemporarySelected(c0422a.isTemporarySelected());
                                    c0422a2.commitSelected(true);
                                    if (c0422a2.isTemporarySelected()) {
                                        arrayList.add(c0422a2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            this.g.clear();
            this.g.addAll(arrayList);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.AbsLocalFilterModel
    /* renamed from: b */
    public List<a> l() {
        if (this.f == 0) {
            return Collections.emptyList();
        }
        return (List) this.f;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.AbsLocalFilterModel
    public boolean c() {
        if (this.f != 0) {
            return true;
        }
        return false;
    }

    public static boolean t(a aVar) {
        if (aVar.o() == 1 || aVar.o() == 3) {
            return true;
        }
        return false;
    }
}
