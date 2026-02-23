package com.xunmeng.pinduoduo.search.filter;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.app_search_common.entity.MidHintEntity;
import com.xunmeng.pinduoduo.app_search_common.entity.sort.DynamicSortBarModel;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.SearchFilterPrice;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.SearchFilterProperty;
import com.xunmeng.pinduoduo.app_search_common.filter.outside.a;
import com.xunmeng.pinduoduo.search.entity.v;
import com.xunmeng.pinduoduo.search.filter.exposed_filter.SearchOutsideFilterModel;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g extends com.xunmeng.pinduoduo.app_search_common.filter.a {
    private boolean aX;
    private MidHintEntity bc;
    private String bd;
    private List<com.xunmeng.pinduoduo.search.entity.m> be;
    private com.xunmeng.pinduoduo.search.entity.a.a bf;
    private String bg;
    private boolean bj;
    private boolean bk;
    private boolean bl;
    private String bm;
    private com.xunmeng.pinduoduo.search.left_brand_bar.c bo;
    private JsonElement bp;
    private boolean bq;
    private boolean br;
    private com.xunmeng.pinduoduo.search.entity.d bs;
    private int bt;
    private boolean bu;
    private boolean bv;
    private boolean bw;
    private String bx;
    private final List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> aQ = new LinkedList();
    private final SearchFilterPrice[] aR = new SearchFilterPrice[2];
    private final List<SearchFilterProperty> aS = new LinkedList();
    private final List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> aT = new LinkedList();
    private final List<MidHintEntity.a> aU = new ArrayList();
    private final List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> aV = new LinkedList();
    private boolean aW = true;
    private boolean aY = true;
    private List<com.xunmeng.pinduoduo.search.sort.q> aZ = new LinkedList();
    private List<com.xunmeng.pinduoduo.search.k.g> ba = new LinkedList();
    private final DynamicSortBarModel bb = new DynamicSortBarModel();
    protected final SearchOutsideFilterModel H = new SearchOutsideFilterModel();
    private boolean bh = false;
    private List<String> bi = new ArrayList();
    private List<String> bn = new ArrayList();

    public boolean X() {
        return Z(false);
    }

    private void bA(com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar, boolean z, boolean z2) {
        boolean z3;
        String str = null;
        if (dVar.isTemporarySelected() && !dVar.isSelected()) {
            String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(dVar.getSearchFilterParam(), ",");
            if (k.length < 3) {
                return;
            }
            long b = com.xunmeng.pinduoduo.basekit.commonutil.b.b(k[1]);
            long b2 = com.xunmeng.pinduoduo.basekit.commonutil.b.b(k[2]);
            if (k.length == 4) {
                str = k[3];
            }
            String str2 = str;
            SearchFilterPrice[] searchFilterPriceArr = this.aR;
            if (searchFilterPriceArr[1] == null || searchFilterPriceArr[1].getStart() != b || this.aR[1].getEnd() != b2) {
                this.aR[1] = new SearchFilterPrice(b, b2, str2);
                this.aR[1].setTemporarySelected(false);
                this.aR[1].commitSelected(true);
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aQ);
                while (V.hasNext()) {
                    com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar2 = (com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V.next();
                    if (dVar2 instanceof SearchFilterPrice) {
                        SearchFilterPrice searchFilterPrice = (SearchFilterPrice) dVar2;
                        if (searchFilterPrice.getStart() == b && searchFilterPrice.getEnd() == b2) {
                            z3 = true;
                            dVar2.setTemporarySelected(z3);
                            dVar2.commitSelected(z);
                        }
                    }
                    z3 = false;
                    dVar2.setTemporarySelected(z3);
                    dVar2.commitSelected(z);
                }
                SearchFilterPrice[] searchFilterPriceArr2 = this.aR;
                searchFilterPriceArr2[0] = searchFilterPriceArr2[1];
            }
        } else if (!dVar.isTemporarySelected() && dVar.isSelected()) {
            if (this.aR[1] != null) {
                String[] k2 = com.xunmeng.pinduoduo.aop_defensor.l.k(dVar.getSearchFilterParam(), ",");
                if (k2.length < 3) {
                    return;
                }
                long b3 = com.xunmeng.pinduoduo.basekit.commonutil.b.b(k2[1]);
                long b4 = com.xunmeng.pinduoduo.basekit.commonutil.b.b(k2[2]);
                if (this.aR[1].getStart() == b3 && this.aR[1].getEnd() == b4) {
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aQ);
                    while (V2.hasNext()) {
                        com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar3 = (com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V2.next();
                        if (dVar3 instanceof SearchFilterPrice) {
                            SearchFilterPrice searchFilterPrice2 = (SearchFilterPrice) dVar3;
                            if (searchFilterPrice2.getStart() == b3 && searchFilterPrice2.getEnd() == b4) {
                                dVar3.setTemporarySelected(false);
                                dVar3.commitSelected(z);
                            }
                        }
                    }
                    this.aR[1].setTemporarySelected(true);
                    this.aR[1].commitSelected(z);
                    this.aR[0] = null;
                }
            }
        } else if (z2) {
            this.aR[0] = null;
            String[] k3 = com.xunmeng.pinduoduo.aop_defensor.l.k(dVar.getSearchFilterParam(), ",");
            if (k3.length < 3) {
                return;
            }
            long b5 = com.xunmeng.pinduoduo.basekit.commonutil.b.b(k3[1]);
            long b6 = com.xunmeng.pinduoduo.basekit.commonutil.b.b(k3[2]);
            SearchFilterPrice[] searchFilterPriceArr3 = this.aR;
            if (searchFilterPriceArr3[1] != null && searchFilterPriceArr3[1].getStart() == b5 && this.aR[1].getEnd() == b6) {
                dVar.setTemporarySelected(true);
                dVar.commitSelected(z);
                return;
            }
            dVar.setTemporarySelected(false);
            dVar.commitSelected(true);
            this.H.n(dVar);
        } else if (z) {
            SearchFilterPrice[] searchFilterPriceArr4 = this.aR;
            searchFilterPriceArr4[0] = searchFilterPriceArr4[1];
            String[] k4 = com.xunmeng.pinduoduo.aop_defensor.l.k(dVar.getSearchFilterParam(), ",");
            if (k4.length < 3) {
                return;
            }
            long b7 = com.xunmeng.pinduoduo.basekit.commonutil.b.b(k4[1]);
            long b8 = com.xunmeng.pinduoduo.basekit.commonutil.b.b(k4[2]);
            SearchFilterPrice[] searchFilterPriceArr5 = this.aR;
            if (searchFilterPriceArr5[1] != null && searchFilterPriceArr5[1].getStart() == b7 && this.aR[1].getEnd() == b8) {
                dVar.setTemporarySelected(true);
                dVar.commitSelected(true);
                return;
            }
            dVar.setTemporarySelected(false);
            dVar.commitSelected(true);
            this.H.n(dVar);
        }
    }

    private void bD(StringBuilder sb) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aU);
        while (V.hasNext()) {
            MidHintEntity.a aVar = (MidHintEntity.a) V.next();
            if (aVar != null) {
                if (sb.length() > 0) {
                    sb.append(";");
                }
                sb.append(aVar.e);
            }
        }
    }

    private void bF(boolean z, int i) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aZ);
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.search.sort.q) V.next()).H(this, z, i);
        }
    }

    private void bG(com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar) {
        if (dVar == null) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.ba);
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.search.k.g) V.next()).a(dVar);
        }
    }

    private void bH(SearchFilterProperty searchFilterProperty) {
        if (searchFilterProperty == null) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(searchFilterProperty.getItems());
        while (V.hasNext()) {
            SearchFilterProperty.PropertyItem propertyItem = (SearchFilterProperty.PropertyItem) V.next();
            if (propertyItem.getState() == 1) {
                propertyItem.setTemporarySelected(true);
                propertyItem.commitSelected(true);
            }
        }
    }

    private void by() {
        if (this.aS.isEmpty()) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aS);
        while (V.hasNext()) {
            SearchFilterProperty searchFilterProperty = (SearchFilterProperty) V.next();
            if (searchFilterProperty != null) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(searchFilterProperty.getItems());
                while (V2.hasNext()) {
                    ((SearchFilterProperty.PropertyItem) V2.next()).setFilterParamPrefix("property," + searchFilterProperty.getId());
                }
            }
        }
    }

    private void bz() {
        com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar;
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aS);
        while (V.hasNext()) {
            SearchFilterProperty searchFilterProperty = (SearchFilterProperty) V.next();
            if (searchFilterProperty != null) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(searchFilterProperty.getItems());
                while (V2.hasNext()) {
                    com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar2 = (com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V2.next();
                    if (dVar2.isTemporarySelected()) {
                        arrayList.add(dVar2);
                    }
                }
            }
        }
        arrayList.addAll(this.H.s());
        arrayList.addAll(this.c.s());
        LinkedList linkedList = new LinkedList();
        Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aT);
        while (V3.hasNext()) {
            int indexOf = arrayList.indexOf((com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V3.next());
            if (indexOf >= 0 && (dVar = (com.xunmeng.pinduoduo.app_search_common.filter.entity.d) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, indexOf)) != null) {
                dVar.setTemporarySelected(true);
                dVar.commitSelected(true);
                linkedList.add(dVar);
            }
        }
        this.aT.clear();
        this.aT.addAll(linkedList);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public boolean C() {
        SearchFilterPrice[] searchFilterPriceArr = this.aR;
        if (searchFilterPriceArr[0] == null && searchFilterPriceArr[1] != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aQ);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar = (com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V.next();
                if (dVar.isSelected()) {
                    return !this.aR[1].equals(dVar);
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
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aQ);
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V.next()).setTemporarySelected(false);
        }
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aS);
        while (V2.hasNext()) {
            SearchFilterProperty searchFilterProperty = (SearchFilterProperty) V2.next();
            if (searchFilterProperty != null) {
                int itemsStyle = searchFilterProperty.getItemsStyle();
                if (itemsStyle != 0) {
                    if (itemsStyle == 1) {
                        searchFilterProperty.setFolded(true);
                    }
                } else {
                    searchFilterProperty.setFolded(false);
                }
                Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(searchFilterProperty.getItems());
                while (V3.hasNext()) {
                    ((com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V3.next()).setTemporarySelected(false);
                }
            }
        }
        SearchFilterPrice[] searchFilterPriceArr = this.aR;
        searchFilterPriceArr[0] = null;
        searchFilterPriceArr[1] = null;
        y(true);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public SearchFilterPrice[] G(List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> list) {
        SearchFilterPrice[] searchFilterPriceArr = this.aR;
        if (searchFilterPriceArr[0] != null) {
            searchFilterPriceArr[1] = new SearchFilterPrice(searchFilterPriceArr[0].getStart(), this.aR[0].getEnd(), this.aR[0].getDesc());
            this.aR[1].isCustom = true;
        } else if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (true) {
                if (!V.hasNext()) {
                    break;
                }
                com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar = (com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V.next();
                if ((dVar instanceof SearchFilterPrice) && dVar.isSelected()) {
                    SearchFilterPrice searchFilterPrice = (SearchFilterPrice) dVar;
                    this.aR[1] = new SearchFilterPrice(searchFilterPrice.getStart(), searchFilterPrice.getEnd(), searchFilterPrice.getDesc());
                    this.aR[1].isCustom = true;
                    break;
                }
            }
        }
        return this.aR;
    }

    public void J(String str) {
        this.bn.add(str);
    }

    public void K() {
        this.bn.clear();
    }

    public String V(com.xunmeng.pinduoduo.search.entity.r rVar) {
        StringBuilder sb = new StringBuilder();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aQ);
        boolean z = false;
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar = (com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V.next();
            if (dVar.isSelected()) {
                bB(sb, dVar.getSearchFilterParam());
                z = true;
            }
        }
        if (!z) {
            SearchFilterPrice[] searchFilterPriceArr = this.aR;
            if (searchFilterPriceArr[0] != null) {
                bB(sb, searchFilterPriceArr[0].getSearchFilterParam());
            }
        }
        if (e()) {
            d(sb);
        }
        if (X()) {
            bC(sb, this.aS);
        }
        if (Y()) {
            bB(sb, this.bo.g());
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.bi) > 0) {
            if (sb.length() > 0) {
                sb.append(";");
            }
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.bi);
            while (V2.hasNext()) {
                sb.append((String) V2.next());
                sb.append(",");
            }
            sb.deleteCharAt(sb.length() - 1);
        }
        bD(sb);
        bB(sb, this.bb.r());
        bB(sb, this.H.r());
        bB(sb, this.c.r());
        return sb.toString();
    }

    public boolean W() {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aQ);
        while (V.hasNext()) {
            if (((com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V.next()).isSelected()) {
                return true;
            }
        }
        if (this.aR[0] != null) {
            return true;
        }
        return false;
    }

    public boolean Y() {
        com.xunmeng.pinduoduo.search.left_brand_bar.c cVar = this.bo;
        if (cVar != null && cVar.f()) {
            return true;
        }
        return false;
    }

    public boolean Z(boolean z) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aS);
        while (V.hasNext()) {
            SearchFilterProperty searchFilterProperty = (SearchFilterProperty) V.next();
            if (searchFilterProperty != null && (!z || searchFilterProperty.isVisible())) {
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

    public void aF(List<com.xunmeng.pinduoduo.app_search_common.filter.outside.a> list) {
        List<com.xunmeng.pinduoduo.app_search_common.filter.outside.a> a2;
        boolean z;
        List<com.xunmeng.pinduoduo.app_search_common.filter.outside.b> u;
        List<a.C0422a> d;
        a.C0422a c0422a;
        List<a.C0422a> d2;
        if (this.bs != null && list != null && !list.isEmpty() && (a2 = this.bs.a()) != null && !a2.isEmpty()) {
            HashMap hashMap = null;
            ArrayList arrayList = null;
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(a2); i++) {
                com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar = (com.xunmeng.pinduoduo.app_search_common.filter.outside.a) com.xunmeng.pinduoduo.aop_defensor.l.y(a2, i);
                if (aVar != null && com.xunmeng.pinduoduo.aop_defensor.l.R("grouped", aVar.g)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    arrayList.add(aVar);
                }
            }
            if (arrayList != null) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
                while (V.hasNext()) {
                    List<com.xunmeng.pinduoduo.app_search_common.filter.outside.b> u2 = ((com.xunmeng.pinduoduo.app_search_common.filter.outside.a) V.next()).u();
                    if (u2 != null) {
                        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(u2);
                        while (V2.hasNext()) {
                            com.xunmeng.pinduoduo.app_search_common.filter.outside.b bVar = (com.xunmeng.pinduoduo.app_search_common.filter.outside.b) V2.next();
                            if (bVar != null && (d2 = bVar.d()) != null && !d2.isEmpty()) {
                                if (hashMap == null) {
                                    hashMap = new HashMap();
                                }
                                Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(d2);
                                while (V3.hasNext()) {
                                    a.C0422a c0422a2 = (a.C0422a) V3.next();
                                    if (c0422a2 != null && !TextUtils.isEmpty(c0422a2.c)) {
                                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, c0422a2.c, c0422a2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (hashMap != null && !hashMap.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            Iterator V4 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V4.hasNext()) {
                com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar2 = (com.xunmeng.pinduoduo.app_search_common.filter.outside.a) V4.next();
                if (aVar2 != null && (u = aVar2.u()) != null && !u.isEmpty()) {
                    if (aVar2.z()) {
                        aI(true);
                    }
                    if (z) {
                        Iterator V5 = com.xunmeng.pinduoduo.aop_defensor.l.V(u);
                        while (V5.hasNext()) {
                            com.xunmeng.pinduoduo.app_search_common.filter.outside.b bVar2 = (com.xunmeng.pinduoduo.app_search_common.filter.outside.b) V5.next();
                            if (bVar2 != null && (d = bVar2.d()) != null && !d.isEmpty()) {
                                Iterator V6 = com.xunmeng.pinduoduo.aop_defensor.l.V(d);
                                while (V6.hasNext()) {
                                    a.C0422a c0422a3 = (a.C0422a) V6.next();
                                    if (c0422a3 != null && !TextUtils.isEmpty(c0422a3.c) && (c0422a = (a.C0422a) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, c0422a3.c)) != null && c0422a.isTemporarySelected()) {
                                        c0422a3.setTemporarySelected(true);
                                        c0422a3.commitSelected(true);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    V4.remove();
                }
            }
            if (arrayList != null) {
                a2.removeAll(arrayList);
            }
            int i2 = -1;
            for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(a2); i3++) {
                com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar3 = (com.xunmeng.pinduoduo.app_search_common.filter.outside.a) com.xunmeng.pinduoduo.aop_defensor.l.y(a2, i3);
                if (aVar3 != null && aVar3.o() == 3) {
                    i2 = i3;
                }
            }
            a2.addAll(i2 + 1, list);
            this.H.j(a2);
            r(true);
        }
    }

    public String af() {
        if (TextUtils.isEmpty(this.bm)) {
            return com.pushsdk.a.d;
        }
        return ImString.format(R.string.app_search_filter_total_num, this.bm);
    }

    public void ag(com.xunmeng.pinduoduo.search.sort.q qVar) {
        if (qVar != null && !this.aZ.contains(qVar)) {
            this.aZ.add(qVar);
        }
    }

    public void ah(com.xunmeng.pinduoduo.search.k.g gVar) {
        if (gVar != null && !this.ba.contains(gVar)) {
            this.ba.add(gVar);
        }
    }

    public void aj() {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aS);
        while (V.hasNext()) {
            SearchFilterProperty searchFilterProperty = (SearchFilterProperty) V.next();
            if (searchFilterProperty != null && searchFilterProperty.getItemsStyle() == 0) {
                searchFilterProperty.setFolded(false);
            }
        }
    }

    public void ak(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        al(charSequence.toString());
    }

    public void am(MidHintEntity.a aVar) {
        if (aVar == null) {
            return;
        }
        this.aU.add(aVar);
    }

    public void an() {
        this.aU.clear();
    }

    public void at(String str) {
        this.bi.add(str);
    }

    public void au(String str) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aS);
        while (V.hasNext()) {
            SearchFilterProperty searchFilterProperty = (SearchFilterProperty) V.next();
            if (searchFilterProperty != null && com.xunmeng.pinduoduo.aop_defensor.l.R(searchFilterProperty.getId(), str)) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(searchFilterProperty.getItems());
                while (V2.hasNext()) {
                    SearchFilterProperty.PropertyItem propertyItem = (SearchFilterProperty.PropertyItem) V2.next();
                    if (propertyItem.isSelected()) {
                        t().remove(propertyItem);
                        propertyItem.setTemporarySelected(false);
                        propertyItem.commitSelected(true);
                    }
                }
            }
        }
        this.bi.clear();
    }

    public boolean ax() {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.H.l());
        while (V.hasNext()) {
            if (((com.xunmeng.pinduoduo.app_search_common.filter.outside.a) V.next()).o() == 3) {
                return true;
            }
        }
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.H.w());
        while (V2.hasNext() && ((com.xunmeng.pinduoduo.app_search_common.filter.outside.a) V2.next()).o() != 3) {
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.a
    protected void d(StringBuilder sb) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.H.l());
        boolean z = false;
        boolean z2 = false;
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar = (com.xunmeng.pinduoduo.app_search_common.filter.outside.a) V.next();
            if (aVar.isSelected() && aVar.o() == 3) {
                if (sb.length() > 0) {
                    sb.append(";");
                }
                sb.append(aVar.getSearchFilterParam());
                z = true;
                z2 = true;
            }
        }
        if (!z) {
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.H.w());
            while (V2.hasNext()) {
                com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar2 = (com.xunmeng.pinduoduo.app_search_common.filter.outside.a) V2.next();
                if (aVar2.isSelected() && aVar2.o() == 3) {
                    if (sb.length() > 0) {
                        sb.append(";");
                    }
                    sb.append(aVar2.getSearchFilterParam());
                    z2 = true;
                }
            }
        }
        if (z2) {
            if (z) {
                Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.H.l());
                while (V3.hasNext()) {
                    com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar3 = (com.xunmeng.pinduoduo.app_search_common.filter.outside.a) V3.next();
                    if (aVar3.o() == 3) {
                        sb.append(",");
                        sb.append(aVar3.e);
                    }
                }
                return;
            }
            Iterator V4 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.H.w());
            while (V4.hasNext()) {
                com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar4 = (com.xunmeng.pinduoduo.app_search_common.filter.outside.a) V4.next();
                if (aVar4.o() == 3) {
                    sb.append(",");
                    sb.append(aVar4.e);
                }
            }
            return;
        }
        super.d(sb);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.a
    protected boolean e() {
        boolean z;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.H.l());
        while (true) {
            if (V.hasNext()) {
                com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar = (com.xunmeng.pinduoduo.app_search_common.filter.outside.a) V.next();
                if (aVar.o() == 3 && aVar.isSelected()) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.H.w());
        while (true) {
            if (!V2.hasNext()) {
                break;
            }
            com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar2 = (com.xunmeng.pinduoduo.app_search_common.filter.outside.a) V2.next();
            if (aVar2.o() == 3 && aVar2.isSelected()) {
                z = true;
                break;
            }
        }
        if (!super.e() && !z) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.a
    public boolean h() {
        if (TextUtils.isEmpty(this.H.r()) && TextUtils.isEmpty(this.c.r())) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.a
    public List<com.xunmeng.pinduoduo.app_search_common.filter.entity.e> j() {
        if (this.bh) {
            return Collections.emptyList();
        }
        return super.j();
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.a, com.xunmeng.pinduoduo.app_search_common.filter.c
    public List<com.xunmeng.pinduoduo.app_search_common.filter.outside.a> k() {
        return this.H.l();
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.a
    public boolean n() {
        if (this.H.l().isEmpty() && this.c.l().isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.a, com.xunmeng.pinduoduo.app_search_common.filter.c
    public void s(List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> list) {
        this.aV.clear();
        if (list != null) {
            this.aV.addAll(list);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> u() {
        return new ArrayList(this.aQ);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public void y(boolean z) {
        boolean z2;
        com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aQ);
        loop0: while (true) {
            z2 = false;
            while (V.hasNext()) {
                dVar = (com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V.next();
                z2 |= dVar.commitSelected(z);
                if (!z2 || !(dVar instanceof SearchFilterPrice) || dVar.equals(this.aR[1])) {
                }
            }
            dVar.setTemporarySelected(false);
            dVar.commitSelected(true);
        }
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.H.l());
        while (V2.hasNext()) {
            com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar = (com.xunmeng.pinduoduo.app_search_common.filter.outside.a) V2.next();
            String searchFilterParam = aVar.getSearchFilterParam();
            if (aVar.o() == 1 && !TextUtils.isEmpty(searchFilterParam) && searchFilterParam.startsWith("price")) {
                this.bl = true;
                bA(aVar, z, z2);
            } else if (aVar.o() == 2) {
                Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(aVar.p());
                while (V3.hasNext()) {
                    com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar2 = (a.C0422a) V3.next();
                    String searchFilterParam2 = dVar2.getSearchFilterParam();
                    if (searchFilterParam2 != null && searchFilterParam2.startsWith("price")) {
                        this.bl = true;
                        bA(dVar2, z, z2);
                    }
                }
            }
        }
        if (!this.bl) {
            if (z2) {
                this.aR[0] = null;
            } else if (z) {
                SearchFilterPrice[] searchFilterPriceArr = this.aR;
                searchFilterPriceArr[0] = searchFilterPriceArr[1];
            }
        }
        Iterator V4 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.f7791a);
        while (V4.hasNext()) {
            ((com.xunmeng.pinduoduo.app_search_common.filter.entity.e) V4.next()).commitSelected(z);
        }
        Iterator V5 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aS);
        while (V5.hasNext()) {
            SearchFilterProperty searchFilterProperty = (SearchFilterProperty) V5.next();
            if (searchFilterProperty != null) {
                Iterator V6 = com.xunmeng.pinduoduo.aop_defensor.l.V(searchFilterProperty.getItems());
                while (V6.hasNext()) {
                    SearchFilterProperty.PropertyItem propertyItem = (SearchFilterProperty.PropertyItem) V6.next();
                    if (propertyItem != null) {
                        propertyItem.commitSelected(z);
                    }
                }
            }
        }
        r(false);
    }

    private void bB(StringBuilder sb, String str) {
        if (!TextUtils.isEmpty(str) && !sb.toString().contains(str)) {
            if (sb.length() > 0) {
                sb.append(";");
            }
            sb.append(str);
        }
    }

    private void bC(StringBuilder sb, List<SearchFilterProperty> list) {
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
                        sb.append(propertyItem.getSearchFilterParam());
                    }
                }
            }
        }
    }

    private void bE(List<SearchFilterProperty> list, List<SearchFilterProperty> list2) {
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
                    int itemsStyle = searchFilterProperty2.getItemsStyle();
                    if (itemsStyle != 0) {
                        if (itemsStyle == 1) {
                            if (I().contains(searchFilterProperty2.getId())) {
                                searchFilterProperty2.setFolded(false);
                            } else {
                                searchFilterProperty2.setFolded(true);
                            }
                        }
                    } else {
                        searchFilterProperty2.setFolded(false);
                    }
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
        Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
        while (V3.hasNext()) {
            bH((SearchFilterProperty) V3.next());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator V4 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V4.hasNext()) {
            SearchFilterProperty searchFilterProperty3 = (SearchFilterProperty) V4.next();
            if (searchFilterProperty3 != null) {
                if (!arrayList.contains(searchFilterProperty3)) {
                    arrayList2.add(searchFilterProperty3);
                }
                searchFilterProperty3.setVisible(arrayList.contains(searchFilterProperty3));
            }
        }
        list.clear();
        list.addAll(arrayList);
        list.addAll(arrayList2);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public boolean A() {
        if (W() || Z(true) || this.aR[1] != null) {
            return true;
        }
        return false;
    }

    public void L(com.xunmeng.pinduoduo.search.k.b bVar, boolean z) {
        D();
        this.bl = false;
        this.aQ.clear();
        this.aS.clear();
        this.aU.clear();
        this.bb.k();
        this.H.k();
        this.c.k();
        this.f7791a.clear();
        this.bh = false;
        this.bj = true;
        this.bi.clear();
        K();
        this.bd = bVar.getBrandSearchTips();
        this.bg = bVar.getSearchTips();
        this.be = bVar.getRichSortTips();
        this.bf = bVar.getFilterTips();
        com.xunmeng.pinduoduo.search.entity.d dynamicFilterBars = bVar.getDynamicFilterBars();
        this.bs = dynamicFilterBars;
        if (dynamicFilterBars != null) {
            this.bb.e(dynamicFilterBars.b());
            this.H.e(this.bs.a());
            this.c.e(this.bs.c(z));
            this.bk = this.bs.e();
        }
        v filter = bVar.getFilter();
        if (filter != null) {
            this.bm = filter.a();
            this.bq = filter.isNotShowPrice();
            if (filter.getPrice() != null && !filter.getPrice().isEmpty()) {
                this.aQ.addAll(filter.getPrice());
            }
            SearchFilterPrice[] searchFilterPriceArr = this.aR;
            searchFilterPriceArr[0] = null;
            searchFilterPriceArr[1] = null;
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(filter.getPromotionList());
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.app_search_common.filter.entity.b bVar2 = (com.xunmeng.pinduoduo.app_search_common.filter.entity.b) V.next();
                if (!TextUtils.isEmpty(bVar2.e)) {
                    com.xunmeng.pinduoduo.app_search_common.filter.entity.e eVar = new com.xunmeng.pinduoduo.app_search_common.filter.entity.e(bVar2.f(), bVar2.c);
                    eVar.i(bVar2.e);
                    eVar.setTemporarySelected(bVar2.d);
                    eVar.commitSelected(true);
                    eVar.h(bVar2.d);
                    this.f7791a.add(eVar);
                }
            }
            if (!filter.getProperty().isEmpty()) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(filter.getProperty());
                while (V2.hasNext()) {
                    SearchFilterProperty searchFilterProperty = (SearchFilterProperty) V2.next();
                    if (searchFilterProperty != null) {
                        int itemsStyle = searchFilterProperty.getItemsStyle();
                        if (itemsStyle != 0) {
                            if (itemsStyle == 1) {
                                searchFilterProperty.setFolded(true);
                            }
                        } else {
                            searchFilterProperty.setFolded(false);
                        }
                        bH(searchFilterProperty);
                    }
                }
                this.aS.addAll(filter.getProperty());
                by();
            }
            bF(true, 1);
        }
        this.aW = false;
    }

    public void M() {
        K();
        an();
        D();
        this.aQ.clear();
        this.aS.clear();
        this.aT.clear();
        this.aV.clear();
        this.bb.k();
        this.H.k();
        this.c.k();
        this.bi.clear();
        SearchFilterPrice[] searchFilterPriceArr = this.aR;
        searchFilterPriceArr[0] = null;
        searchFilterPriceArr[1] = null;
        this.f7791a.clear();
        this.aW = true;
        this.bd = com.pushsdk.a.d;
        this.bg = com.pushsdk.a.d;
        this.be = null;
        this.bf = null;
        this.bh = false;
        this.bj = true;
        this.bk = false;
        this.bl = false;
    }

    public void N(com.xunmeng.pinduoduo.search.k.b bVar, boolean z, boolean z2) {
        this.bd = bVar.getBrandSearchTips();
        this.bg = bVar.getSearchTips();
        this.be = bVar.getRichSortTips();
        this.bf = bVar.getFilterTips();
        com.xunmeng.pinduoduo.search.entity.d dynamicFilterBars = bVar.getDynamicFilterBars();
        this.bs = dynamicFilterBars;
        if (dynamicFilterBars != null) {
            this.bb.j(dynamicFilterBars.b());
            this.H.j(this.bs.a());
            this.c.j(this.bs.c(z2));
            this.bk = this.bs.e();
        }
        v filter = bVar.getFilter();
        if (filter != null) {
            this.bm = filter.a();
            bE(this.aS, filter.getProperty());
            by();
            if (!z) {
                List<com.xunmeng.pinduoduo.app_search_common.filter.entity.b> promotionList = filter.getPromotionList();
                int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.f7791a);
                int u2 = com.xunmeng.pinduoduo.aop_defensor.l.u(promotionList);
                if (u2 > 0) {
                    int min = Math.min(u, u2);
                    int i = 0;
                    while (i < min) {
                        com.xunmeng.pinduoduo.app_search_common.filter.entity.b bVar2 = (com.xunmeng.pinduoduo.app_search_common.filter.entity.b) com.xunmeng.pinduoduo.aop_defensor.l.y(promotionList, i);
                        com.xunmeng.pinduoduo.app_search_common.filter.entity.e eVar = (com.xunmeng.pinduoduo.app_search_common.filter.entity.e) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f7791a, i);
                        if (!TextUtils.isEmpty(bVar2.e)) {
                            eVar.g(bVar2.f()).f(bVar2.c).h(false).i(bVar2.e);
                        }
                        i++;
                    }
                    if (i < u) {
                        this.f7791a.subList(i, u).clear();
                    } else {
                        while (i < u2) {
                            com.xunmeng.pinduoduo.app_search_common.filter.entity.b bVar3 = (com.xunmeng.pinduoduo.app_search_common.filter.entity.b) com.xunmeng.pinduoduo.aop_defensor.l.y(promotionList, i);
                            if (bVar3 != null && !TextUtils.isEmpty(bVar3.e)) {
                                this.f7791a.add(new com.xunmeng.pinduoduo.app_search_common.filter.entity.e(bVar3.f(), bVar3.c, false).i(bVar3.e));
                            }
                            i++;
                        }
                    }
                    this.bh = false;
                } else {
                    this.bh = true;
                }
            }
            bF(true, 2);
        }
        this.bi.clear();
        bz();
    }

    public boolean aa() {
        if (!ab() && !e() && this.aU.isEmpty() && this.bb.q() && com.xunmeng.pinduoduo.aop_defensor.l.u(this.bi) <= 0 && !Y()) {
            return false;
        }
        return true;
    }

    public boolean ab() {
        if (!ad() && !h()) {
            return false;
        }
        return true;
    }

    public boolean ac() {
        if (A()) {
            return true;
        }
        return h();
    }

    public boolean ad() {
        if (!W() && !X()) {
            return false;
        }
        return true;
    }

    public int ae() {
        int i;
        if (W()) {
            i = 1;
        } else {
            i = 0;
        }
        if (i == 0 && aa()) {
            return i | 4;
        }
        return i;
    }

    public void al(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.aU);
        while (V.hasNext()) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, ((MidHintEntity.a) V.next()).b)) {
                V.remove();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> v() {
        return Collections.emptyList();
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> w() {
        return Collections.emptyList();
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public void x(com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar, boolean z) {
        y(z);
        if (z && dVar != null) {
            bG(dVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public void B(boolean z) {
        this.aX = z;
    }

    public void Q(boolean z) {
        this.aY = z;
    }

    public void S(boolean z) {
        this.aW = z;
    }

    public void aC(boolean z) {
        this.br = z;
    }

    public void aG(int i) {
        this.bt = i;
    }

    public void aI(boolean z) {
        this.bu = z;
    }

    public void aK(boolean z) {
        this.bv = z;
    }

    public void aN(boolean z) {
        this.bw = z;
    }

    public void aP(String str) {
        this.bx = str;
    }

    public void aq(MidHintEntity midHintEntity) {
        this.bc = midHintEntity;
    }

    public void aw(boolean z) {
        this.bj = z;
    }

    public void ay(com.xunmeng.pinduoduo.search.left_brand_bar.c cVar) {
        this.bo = cVar;
    }

    public void az(JsonElement jsonElement) {
        this.bp = jsonElement;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public List<SearchFilterProperty> E() {
        return this.aS;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public final SearchFilterPrice[] F() {
        return this.aR;
    }

    public List<String> I() {
        return this.bn;
    }

    public boolean O() {
        return this.bk;
    }

    public boolean P() {
        return this.aY;
    }

    public boolean R() {
        return this.aW;
    }

    public String T() {
        return this.bd;
    }

    public String U() {
        return this.bg;
    }

    public JsonElement aA() {
        return this.bp;
    }

    public boolean aB() {
        return this.br;
    }

    public List<com.xunmeng.pinduoduo.search.entity.m> aD() {
        return this.be;
    }

    public com.xunmeng.pinduoduo.search.entity.a.a aE() {
        return this.bf;
    }

    public int aH() {
        return this.bt;
    }

    public boolean aJ() {
        return this.bu;
    }

    public boolean aL() {
        return this.bv;
    }

    public boolean aM() {
        return this.bw;
    }

    public String aO() {
        return this.bx;
    }

    public boolean ai() {
        return this.aX;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.a, com.xunmeng.pinduoduo.app_search_common.filter.c
    /* renamed from: ao */
    public SearchOutsideFilterModel o() {
        return this.H;
    }

    public MidHintEntity ap() {
        return this.bc;
    }

    public boolean ar() {
        return this.bq;
    }

    public List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> as() {
        return this.aV;
    }

    public boolean av() {
        return this.bj;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public final List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> t() {
        return this.aT;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public DynamicSortBarModel z() {
        return this.bb;
    }
}
