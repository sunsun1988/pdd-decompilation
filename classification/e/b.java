package com.xunmeng.pinduoduo.classification.e;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.app_search_common.entity.sort.DynamicSortBarModel;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.SearchFilterPrice;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.SearchFilterProperty;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends com.xunmeng.pinduoduo.app_search_common.filter.a {
    private final List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> V = new LinkedList();
    private final SearchFilterPrice[] W = new SearchFilterPrice[2];
    private com.xunmeng.pinduoduo.classification.entity.g X = null;
    private com.xunmeng.pinduoduo.classification.entity.g Y = null;
    private final List<SearchFilterProperty> Z = new LinkedList();
    private final DynamicSortBarModel aa = new DynamicSortBarModel();
    private boolean ab = true;
    private final List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> ac = new LinkedList();
    public com.xunmeng.pinduoduo.classification.a.b H = new com.xunmeng.pinduoduo.classification.a.b();
    private List<com.xunmeng.pinduoduo.classification.entity.f> ad = new ArrayList();
    private boolean ae = false;

    private void af() {
        com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar;
        ArrayList arrayList = new ArrayList(this.b.s());
        LinkedList linkedList = new LinkedList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.ac);
        while (V.hasNext()) {
            int indexOf = arrayList.indexOf((com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V.next());
            if (indexOf >= 0 && (dVar = (com.xunmeng.pinduoduo.app_search_common.filter.entity.d) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, indexOf)) != null) {
                dVar.setTemporarySelected(true);
                dVar.commitSelected(true);
                linkedList.add(dVar);
            }
        }
        this.ac.clear();
        this.ac.addAll(linkedList);
    }

    private void ak(String str) {
        if (this.Y == null && com.xunmeng.pinduoduo.aop_defensor.l.R("on", str)) {
            this.Y = new com.xunmeng.pinduoduo.classification.entity.g("favmall", ImString.get(R.string.app_search_common_filter_favmall));
        } else if (!com.xunmeng.pinduoduo.aop_defensor.l.R("on", str)) {
            this.Y = null;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public boolean C() {
        SearchFilterPrice[] searchFilterPriceArr = this.W;
        if (searchFilterPriceArr[0] == null && searchFilterPriceArr[1] != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.V);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar = (com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V.next();
                if (dVar.isSelected()) {
                    return !this.W[1].equals(dVar);
                }
            }
            return true;
        } else if (searchFilterPriceArr[0] == null) {
            return false;
        } else {
            return !searchFilterPriceArr[0].equals(searchFilterPriceArr[1]);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public void D() {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.V);
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V.next()).setTemporarySelected(false);
        }
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.Z);
        while (V2.hasNext()) {
            Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(((SearchFilterProperty) V2.next()).getItems());
            while (V3.hasNext()) {
                ((com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V3.next()).setTemporarySelected(false);
            }
        }
        Iterator V4 = com.xunmeng.pinduoduo.aop_defensor.l.V(v());
        while (V4.hasNext()) {
            ((com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V4.next()).setTemporarySelected(false);
        }
        Iterator V5 = com.xunmeng.pinduoduo.aop_defensor.l.V(w());
        while (V5.hasNext()) {
            ((com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V5.next()).setTemporarySelected(false);
        }
        SearchFilterPrice[] searchFilterPriceArr = this.W;
        searchFilterPriceArr[0] = null;
        searchFilterPriceArr[1] = null;
        y(true);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public SearchFilterPrice[] G(List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> list) {
        SearchFilterPrice[] searchFilterPriceArr = this.W;
        if (searchFilterPriceArr[0] != null) {
            searchFilterPriceArr[1] = new SearchFilterPrice(searchFilterPriceArr[0].getStart(), this.W[0].getEnd());
            this.W[1].isCustom = true;
        } else if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (true) {
                if (!V.hasNext()) {
                    break;
                }
                com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar = (com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V.next();
                if ((dVar instanceof SearchFilterPrice) && dVar.isSelected()) {
                    SearchFilterPrice searchFilterPrice = (SearchFilterPrice) dVar;
                    this.W[1] = new SearchFilterPrice(searchFilterPrice.getStart(), searchFilterPrice.getEnd());
                    this.W[1].isCustom = true;
                    break;
                }
            }
        }
        return this.W;
    }

    public void I(com.xunmeng.pinduoduo.classification.entity.b bVar) {
        this.b.k();
        this.V.clear();
        this.Z.clear();
        this.aa.k();
        this.f7791a.clear();
        this.ae = false;
        com.xunmeng.pinduoduo.classification.entity.e c = bVar.c();
        if (c != null) {
            this.aa.e(c.b());
            this.b.e(c.a());
        }
        com.xunmeng.pinduoduo.classification.entity.d f = bVar.f();
        if (f != null) {
            if (f.getPrice() != null && !f.getPrice().isEmpty()) {
                this.V.addAll(f.getPrice());
            }
            SearchFilterPrice[] searchFilterPriceArr = this.W;
            searchFilterPriceArr[0] = null;
            searchFilterPriceArr[1] = null;
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("on", f.getFlagship())) {
                this.X = new com.xunmeng.pinduoduo.classification.entity.g("flagship", ImString.get(R.string.search_filter_flagship));
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("on", f.getFavmall())) {
                this.Y = new com.xunmeng.pinduoduo.classification.entity.g("favmall", ImString.get(R.string.app_search_common_filter_favmall));
            }
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(f.getPromotionList());
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.app_search_common.filter.entity.b bVar2 = (com.xunmeng.pinduoduo.app_search_common.filter.entity.b) V.next();
                if (!TextUtils.isEmpty(bVar2.f())) {
                    com.xunmeng.pinduoduo.app_search_common.filter.entity.e eVar = new com.xunmeng.pinduoduo.app_search_common.filter.entity.e(bVar2.f(), bVar2.c);
                    eVar.i(bVar2.e);
                    eVar.setTemporarySelected(bVar2.d);
                    eVar.commitSelected(true);
                    this.f7791a.add(eVar);
                }
            }
            if (!f.getProperty().isEmpty()) {
                this.Z.addAll(f.getProperty());
            }
        }
        this.ab = false;
    }

    public String L() {
        StringBuilder sb = new StringBuilder();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.V);
        boolean z = false;
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar = (com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V.next();
            if (dVar.isSelected()) {
                ag(sb, dVar);
                z = true;
            }
        }
        if (!z) {
            SearchFilterPrice[] searchFilterPriceArr = this.W;
            if (searchFilterPriceArr[0] != null) {
                ag(sb, searchFilterPriceArr[0]);
            }
        }
        if (O()) {
            ag(sb, this.X);
        }
        if (N()) {
            ag(sb, this.Y);
        }
        if (e()) {
            d(sb);
        }
        if (R()) {
            ai(sb, this.Z);
        }
        ah(sb, this.aa.r());
        ah(sb, this.b.r());
        this.H.i(sb);
        return Uri.encode(sb.toString());
    }

    public boolean N() {
        com.xunmeng.pinduoduo.classification.entity.g gVar = this.Y;
        if (gVar != null && gVar.isSelected()) {
            return true;
        }
        return false;
    }

    public boolean O() {
        com.xunmeng.pinduoduo.classification.entity.g gVar = this.X;
        if (gVar != null && gVar.isSelected()) {
            return true;
        }
        return false;
    }

    public boolean P() {
        if (this.H.g() != null && com.xunmeng.pinduoduo.aop_defensor.l.u(this.H.g()) > 0) {
            return true;
        }
        return false;
    }

    public boolean Q() {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.V);
        while (V.hasNext()) {
            if (((com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V.next()).isSelected()) {
                return true;
            }
        }
        if (this.W[0] != null) {
            return true;
        }
        return false;
    }

    public boolean R() {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.Z);
        while (V.hasNext()) {
            SearchFilterProperty searchFilterProperty = (SearchFilterProperty) V.next();
            if (searchFilterProperty != null) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(searchFilterProperty.getItems());
                while (V2.hasNext()) {
                    SearchFilterProperty.PropertyItem propertyItem = (SearchFilterProperty.PropertyItem) V2.next();
                    if (propertyItem != null && propertyItem.isSelected()) {
                        return true;
                    }
                }
                continue;
            }
        }
        return false;
    }

    public boolean S() {
        return this.aa.c();
    }

    public void U() {
        this.H.k();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_search_common.filter.a
    public void d(StringBuilder sb) {
        if (this.H.l()) {
            return;
        }
        super.d(sb);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.a
    public List<com.xunmeng.pinduoduo.app_search_common.filter.entity.e> j() {
        if (this.ae) {
            return Collections.emptyList();
        }
        return super.j();
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> u() {
        return new ArrayList(this.V);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> v() {
        ArrayList arrayList = new ArrayList(1);
        com.xunmeng.pinduoduo.classification.entity.g gVar = this.X;
        if (gVar != null) {
            arrayList.add(gVar);
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> w() {
        ArrayList arrayList = new ArrayList(1);
        com.xunmeng.pinduoduo.classification.entity.g gVar = this.Y;
        if (gVar != null) {
            arrayList.add(gVar);
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public void y(boolean z) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.V);
        boolean z2 = false;
        while (V.hasNext()) {
            z2 |= ((com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V.next()).commitSelected(z);
        }
        if (z2) {
            this.W[0] = null;
        } else if (z) {
            SearchFilterPrice[] searchFilterPriceArr = this.W;
            searchFilterPriceArr[0] = searchFilterPriceArr[1];
        }
        com.xunmeng.pinduoduo.classification.entity.g gVar = this.X;
        if (gVar != null) {
            gVar.commitSelected(z);
        }
        com.xunmeng.pinduoduo.classification.entity.g gVar2 = this.Y;
        if (gVar2 != null) {
            gVar2.commitSelected(z);
        }
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.f7791a);
        while (V2.hasNext()) {
            ((com.xunmeng.pinduoduo.app_search_common.filter.entity.e) V2.next()).commitSelected(z);
        }
        Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.Z);
        while (V3.hasNext()) {
            SearchFilterProperty searchFilterProperty = (SearchFilterProperty) V3.next();
            if (searchFilterProperty != null) {
                Iterator V4 = com.xunmeng.pinduoduo.aop_defensor.l.V(searchFilterProperty.getItems());
                while (V4.hasNext()) {
                    SearchFilterProperty.PropertyItem propertyItem = (SearchFilterProperty.PropertyItem) V4.next();
                    if (propertyItem != null) {
                        propertyItem.commitSelected(z);
                    }
                }
            }
        }
        r(false);
    }

    public b(Context context, boolean z) {
        this.H.f(context);
        this.H.j(z);
    }

    private void ag(StringBuilder sb, com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar) {
        if (sb.length() > 0) {
            sb.append(';');
        }
        sb.append(dVar.getSearchFilterParam());
    }

    private void ah(StringBuilder sb, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (sb.length() > 0) {
            sb.append(";");
        }
        sb.append(str);
    }

    private void ai(StringBuilder sb, List<SearchFilterProperty> list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            SearchFilterProperty searchFilterProperty = (SearchFilterProperty) V.next();
            if (searchFilterProperty != null) {
                List<SearchFilterProperty.PropertyItem> items = searchFilterProperty.getItems();
                for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(items); i++) {
                    SearchFilterProperty.PropertyItem propertyItem = (SearchFilterProperty.PropertyItem) com.xunmeng.pinduoduo.aop_defensor.l.y(items, i);
                    if (propertyItem != null && propertyItem.isSelected()) {
                        if (sb.length() > 0) {
                            sb.append(";");
                        }
                        sb.append("property,");
                        sb.append(searchFilterProperty.getId());
                        sb.append(propertyItem.getSearchFilterParam());
                    }
                }
            }
        }
    }

    private void aj(List<SearchFilterProperty> list, List<SearchFilterProperty> list2) {
        if (list2.isEmpty()) {
            list.clear();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
        while (V.hasNext()) {
            SearchFilterProperty searchFilterProperty = (SearchFilterProperty) V.next();
            if (searchFilterProperty != null) {
                int indexOf = list.indexOf(searchFilterProperty);
                if (indexOf >= 0) {
                    SearchFilterProperty searchFilterProperty2 = (SearchFilterProperty) com.xunmeng.pinduoduo.aop_defensor.l.y(list, indexOf);
                    List<SearchFilterProperty.PropertyItem> items = searchFilterProperty2.getItems();
                    List<SearchFilterProperty.PropertyItem> items2 = searchFilterProperty.getItems();
                    if (!items2.isEmpty() && !items.isEmpty()) {
                        arrayList.add(searchFilterProperty2);
                        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(items);
                        while (V2.hasNext()) {
                            SearchFilterProperty.PropertyItem propertyItem = (SearchFilterProperty.PropertyItem) V2.next();
                            int indexOf2 = items2.indexOf(propertyItem);
                            if (indexOf2 >= 0) {
                                SearchFilterProperty.PropertyItem propertyItem2 = (SearchFilterProperty.PropertyItem) com.xunmeng.pinduoduo.aop_defensor.l.y(items2, indexOf2);
                                propertyItem2.setTemporarySelected(propertyItem.isTemporarySelected());
                                propertyItem2.commitSelected(true);
                            }
                        }
                        searchFilterProperty2.setItems(items2);
                    }
                } else if (!searchFilterProperty.getItems().isEmpty()) {
                    arrayList.add(searchFilterProperty);
                }
            }
        }
        list.clear();
        list.addAll(arrayList);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public boolean A() {
        if (!Q() && !N() && !O() && !R()) {
            return false;
        }
        return true;
    }

    public void K(com.xunmeng.pinduoduo.classification.entity.b bVar) {
        com.xunmeng.pinduoduo.classification.entity.e c = bVar.c();
        if (c != null) {
            this.aa.j(c.b());
            this.b.j(c.a());
        }
        com.xunmeng.pinduoduo.classification.entity.d f = bVar.f();
        if (f != null) {
            aj(this.Z, f.getProperty());
            ak(f.getFavmall());
            List<com.xunmeng.pinduoduo.app_search_common.filter.entity.b> promotionList = f.getPromotionList();
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.f7791a);
            int u2 = com.xunmeng.pinduoduo.aop_defensor.l.u(promotionList);
            if (u2 > 0) {
                int min = Math.min(u, u2);
                int i = 0;
                while (i < min) {
                    com.xunmeng.pinduoduo.app_search_common.filter.entity.b bVar2 = (com.xunmeng.pinduoduo.app_search_common.filter.entity.b) com.xunmeng.pinduoduo.aop_defensor.l.y(promotionList, i);
                    com.xunmeng.pinduoduo.app_search_common.filter.entity.e eVar = (com.xunmeng.pinduoduo.app_search_common.filter.entity.e) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f7791a, i);
                    if (!TextUtils.isEmpty(bVar2.f())) {
                        eVar.g(bVar2.f()).f(bVar2.c).h(bVar2.b).i(bVar2.e);
                    }
                    i++;
                }
                if (i < u) {
                    this.f7791a.subList(i, u).clear();
                } else {
                    while (i < u2) {
                        com.xunmeng.pinduoduo.app_search_common.filter.entity.b bVar3 = (com.xunmeng.pinduoduo.app_search_common.filter.entity.b) com.xunmeng.pinduoduo.aop_defensor.l.y(promotionList, i);
                        if (bVar3 != null && !TextUtils.isEmpty(bVar3.f())) {
                            this.f7791a.add(new com.xunmeng.pinduoduo.app_search_common.filter.entity.e(bVar3.f(), bVar3.c, bVar3.b).i(bVar3.e));
                        }
                        i++;
                    }
                }
                this.ae = false;
            } else {
                this.ae = true;
            }
        }
        af();
    }

    public boolean M() {
        if (!e() && !h() && !Q() && !O() && !N() && !R() && this.aa.q() && !P()) {
            return false;
        }
        return true;
    }

    public boolean T() {
        if (!A() && !h()) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public void B(boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public List<SearchFilterProperty> E() {
        return this.Z;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public final SearchFilterPrice[] F() {
        return this.W;
    }

    public boolean J() {
        return this.ab;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> t() {
        return this.ac;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public DynamicSortBarModel z() {
        return this.aa;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public void x(com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar, boolean z) {
        y(z);
    }
}
