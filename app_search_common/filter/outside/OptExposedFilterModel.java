package com.xunmeng.pinduoduo.app_search_common.filter.outside;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_search_common.filter.AbsLocalFilterModel;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class OptExposedFilterModel extends AbsLocalFilterModel<List<c>> {
    private void u(List<c> list) {
        c cVar;
        if (list != null && l.u(list) >= 1 && (cVar = (c) l.y(list, 0)) != null) {
            cVar.setTemporarySelected(true);
            cVar.commitSelected(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.AbsLocalFilterModel
    /* renamed from: a */
    public List<c> l() {
        if (this.f == 0) {
            return Collections.emptyList();
        }
        return (List) this.f;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.AbsLocalFilterModel
    /* renamed from: t */
    public void d(List<c> list) {
        int indexOf;
        if (this.f != 0 && list != null && list != this.f) {
            ArrayList arrayList = new ArrayList();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                c cVar = (c) V.next();
                if (cVar != null && (indexOf = ((List) this.f).indexOf(cVar)) != -1) {
                    cVar.setTemporarySelected(((c) l.y((List) this.f, indexOf)).isTemporarySelected());
                    cVar.commitSelected(true);
                    if (cVar.isSelected()) {
                        arrayList.add(cVar);
                    }
                }
            }
            this.g.clear();
            this.g.addAll(arrayList);
            ((List) this.f).clear();
            ((List) this.f).addAll(list);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.AbsLocalFilterModel
    /* renamed from: b */
    public void e(List<c> list) {
        super.e(list);
        u(list);
    }
}
