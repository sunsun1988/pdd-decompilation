package com.xunmeng.pinduoduo.search.filter.exposed_filter;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.app_search_common.filter.outside.OutSideFilterModel;
import com.xunmeng.pinduoduo.app_search_common.filter.outside.a;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.search.s.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchOutsideFilterModel extends OutSideFilterModel {
    private List<com.xunmeng.pinduoduo.app_search_common.filter.outside.a> x = new ArrayList();

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.outside.OutSideFilterModel, com.xunmeng.pinduoduo.app_search_common.filter.AbsLocalFilterModel
    /* renamed from: a */
    public void d(List<com.xunmeng.pinduoduo.app_search_common.filter.outside.a> list) {
        boolean z;
        if (this.f != 0 && list != null && list != this.f) {
            List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> arrayList = new ArrayList<>();
            List list2 = (List) this.f;
            CollectionUtils.removeNull(list2);
            CollectionUtils.removeNull(list);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar = (com.xunmeng.pinduoduo.app_search_common.filter.outside.a) V.next();
                int indexOf = list.indexOf(aVar);
                int o = aVar.o();
                if (indexOf < 0) {
                    if (o == 3) {
                        if (!this.x.contains(aVar)) {
                            this.x.add(aVar);
                        }
                    } else if (u.M() && o == 1 && aVar.isTemporarySelected() && !this.x.contains(aVar)) {
                        this.x.add(aVar);
                    }
                }
            }
            ArrayList arrayList2 = null;
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V2.hasNext()) {
                com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar2 = (com.xunmeng.pinduoduo.app_search_common.filter.outside.a) V2.next();
                int indexOf2 = list2.indexOf(aVar2);
                if (indexOf2 >= 0) {
                    com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar3 = (com.xunmeng.pinduoduo.app_search_common.filter.outside.a) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, indexOf2);
                    aVar2.setTemporarySelected(aVar3.isTemporarySelected());
                    aVar2.commitSelected(true);
                    aVar2.b = aVar3.b;
                    if (t(aVar2)) {
                        if (aVar2.isTemporarySelected()) {
                            arrayList.add(aVar2);
                        }
                    } else {
                        if (aVar3.z() && aVar2.z()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            y(aVar3, aVar2, arrayList);
                        } else {
                            List<a.C0422a> p = aVar3.p();
                            List<a.C0422a> p2 = aVar2.p();
                            if (!p.isEmpty()) {
                                Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(p);
                                while (V3.hasNext()) {
                                    a.C0422a c0422a = (a.C0422a) V3.next();
                                    int indexOf3 = p2.indexOf(c0422a);
                                    if (indexOf3 >= 0) {
                                        com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar = (a.C0422a) com.xunmeng.pinduoduo.aop_defensor.l.y(p2, indexOf3);
                                        dVar.setTemporarySelected(c0422a.isTemporarySelected());
                                        dVar.commitSelected(true);
                                        if (dVar.isTemporarySelected()) {
                                            arrayList.add(dVar);
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    int indexOf4 = this.x.indexOf(aVar2);
                    if (indexOf4 >= 0 && t(aVar2) && ((com.xunmeng.pinduoduo.app_search_common.filter.outside.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.x, indexOf4)).isTemporarySelected()) {
                        aVar2.setTemporarySelected(true);
                        aVar2.commitSelected(true);
                        if (u.M()) {
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add((com.xunmeng.pinduoduo.app_search_common.filter.outside.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.x, indexOf4));
                        } else {
                            this.x.clear();
                        }
                        arrayList.add(aVar2);
                    }
                }
            }
            if (arrayList2 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList2) > 0) {
                this.x.removeAll(arrayList2);
            }
            this.g.clear();
            this.g.addAll(arrayList);
            this.g.addAll(this.x);
        }
    }

    private void y(com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar, com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar2, List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> list) {
        int indexOf;
        com.xunmeng.pinduoduo.app_search_common.filter.outside.b bVar;
        a.C0422a c0422a;
        List<com.xunmeng.pinduoduo.app_search_common.filter.outside.b> u = aVar.u();
        List<com.xunmeng.pinduoduo.app_search_common.filter.outside.b> u2 = aVar2.u();
        if (u != null && !u.isEmpty() && u2 != null && !u2.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(u);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.app_search_common.filter.outside.b bVar2 = (com.xunmeng.pinduoduo.app_search_common.filter.outside.b) V.next();
                if (bVar2 != null && (indexOf = u2.indexOf(bVar2)) >= 0 && (bVar = (com.xunmeng.pinduoduo.app_search_common.filter.outside.b) com.xunmeng.pinduoduo.aop_defensor.l.y(u2, indexOf)) != null) {
                    List<a.C0422a> d = bVar2.d();
                    List<a.C0422a> d2 = bVar.d();
                    if (d != null && !d.isEmpty() && d2 != null && !d2.isEmpty()) {
                        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(d);
                        while (V2.hasNext()) {
                            a.C0422a c0422a2 = (a.C0422a) V2.next();
                            int indexOf2 = d2.indexOf(c0422a2);
                            if (indexOf2 >= 0 && (c0422a = (a.C0422a) com.xunmeng.pinduoduo.aop_defensor.l.y(d2, indexOf2)) != null) {
                                c0422a.setTemporarySelected(c0422a2.isTemporarySelected());
                                c0422a.commitSelected(true);
                                c0422a.k = true;
                                if (c0422a.isTemporarySelected()) {
                                    list.add(c0422a);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.AbsLocalFilterModel
    public String r() {
        if (q()) {
            return com.pushsdk.a.d;
        }
        if (!this.i) {
            return this.h;
        }
        StringBuilder sb = new StringBuilder();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.g);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar = (com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V.next();
            if (dVar != null && (!(dVar instanceof com.xunmeng.pinduoduo.app_search_common.filter.outside.a) || ((com.xunmeng.pinduoduo.app_search_common.filter.outside.a) dVar).o() != 3)) {
                if (!dVar.isTemporarySelected()) {
                    if (NewAppConfig.debuggable()) {
                        throw new IllegalArgumentException("mSelectedFilterItemList have unselected item ,which is " + JSONFormatUtils.toJson(dVar));
                    }
                } else {
                    String searchFilterParam = dVar.getSearchFilterParam();
                    if (!TextUtils.isEmpty(searchFilterParam) && searchFilterParam.startsWith("price")) {
                        sb.append(com.pushsdk.a.d);
                    } else {
                        if (sb.length() != 0) {
                            sb.append(";");
                        }
                        sb.append(searchFilterParam);
                    }
                }
            }
        }
        this.i = false;
        this.h = sb.toString();
        return this.h;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.AbsLocalFilterModel
    /* renamed from: u */
    public void e(List<com.xunmeng.pinduoduo.app_search_common.filter.outside.a> list) {
        super.e(list);
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar = (com.xunmeng.pinduoduo.app_search_common.filter.outside.a) V.next();
                if (aVar.r()) {
                    aVar.setTemporarySelected(true);
                    aVar.commitSelected(true);
                    m(aVar);
                }
            }
        }
        this.x.clear();
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.AbsLocalFilterModel
    /* renamed from: v */
    public void j(List<com.xunmeng.pinduoduo.app_search_common.filter.outside.a> list) {
        super.j(list);
    }

    public List<com.xunmeng.pinduoduo.app_search_common.filter.outside.a> w() {
        return this.x;
    }
}
