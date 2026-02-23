package com.xunmeng.pinduoduo.image_search.j;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.app_search_common.entity.sort.DynamicSortBarModel;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.SearchFilterPrice;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.SearchFilterProperty;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i extends com.xunmeng.pinduoduo.app_search_common.filter.a {
    private List<com.xunmeng.pinduoduo.image_search.entity.g> R = new ArrayList();
    private JSONArray S;
    private String T;

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public SearchFilterPrice[] F() {
        return new SearchFilterPrice[0];
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public SearchFilterPrice[] G(List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> list) {
        return new SearchFilterPrice[0];
    }

    private com.xunmeng.pinduoduo.image_search.entity.g U(int i) {
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.R)) {
            return (com.xunmeng.pinduoduo.image_search.entity.g) com.xunmeng.pinduoduo.aop_defensor.l.y(this.R, i);
        }
        return null;
    }

    public void I(com.xunmeng.pinduoduo.image_search.entity.g gVar) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.R) == 0 && gVar != null) {
            this.R.add(gVar);
        }
    }

    public boolean L() {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.R) == 1) {
            return true;
        }
        return false;
    }

    public boolean M() {
        return !this.R.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JSONArray N() throws JSONException {
        if (this.S == null) {
            this.S = com.xunmeng.pinduoduo.aop_defensor.k.c(JSONFormatUtils.toJson(this.R));
        }
        return this.S;
    }

    public void O() {
        this.R.clear();
        this.S = null;
        this.T = null;
    }

    public boolean Q() {
        return !TextUtils.isEmpty(this.T);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public void y(boolean z) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.R);
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.image_search.entity.g) V.next()).commitSelected(z);
        }
        r(false);
    }

    public void H(com.xunmeng.pinduoduo.image_search.entity.b bVar, boolean z) {
        List<com.xunmeng.pinduoduo.image_search.entity.g> promotionList = bVar.getPromotionList();
        if (!z) {
            O();
            CollectionUtils.removeNull(promotionList);
            this.R.addAll(promotionList);
            this.T = bVar.getPromotionText();
            return;
        }
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.R);
        int u2 = com.xunmeng.pinduoduo.aop_defensor.l.u(promotionList);
        if (u != u2 || !this.R.equals(promotionList)) {
            this.S = null;
            int min = Math.min(u, u2);
            int i = 0;
            while (i < min) {
                com.xunmeng.pinduoduo.image_search.entity.g gVar = (com.xunmeng.pinduoduo.image_search.entity.g) com.xunmeng.pinduoduo.aop_defensor.l.y(promotionList, i);
                com.xunmeng.pinduoduo.image_search.entity.g gVar2 = (com.xunmeng.pinduoduo.image_search.entity.g) com.xunmeng.pinduoduo.aop_defensor.l.y(this.R, i);
                if (com.xunmeng.pinduoduo.image_search.entity.g.i(gVar)) {
                    gVar2.h(gVar);
                }
                i++;
            }
            if (i < u) {
                this.R.subList(i, u).clear();
            } else if (i < u2) {
                this.R.addAll(promotionList.subList(i, u2));
            }
        }
    }

    public com.xunmeng.pinduoduo.image_search.entity.g J(int i) {
        com.xunmeng.pinduoduo.image_search.entity.g U = U(i);
        if (U == null) {
            return null;
        }
        boolean z = !U.isSelected();
        if (com.xunmeng.pinduoduo.image_search.h.k.e()) {
            if (U.e() && z) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.R);
                while (V.hasNext()) {
                    com.xunmeng.pinduoduo.image_search.entity.g gVar = (com.xunmeng.pinduoduo.image_search.entity.g) V.next();
                    if (gVar.e()) {
                        gVar.d(false);
                    }
                }
            }
        } else if (z) {
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.R);
            while (V2.hasNext()) {
                ((com.xunmeng.pinduoduo.image_search.entity.g) V2.next()).d(false);
            }
        }
        U.setTemporarySelected(z);
        y(true);
        return U;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public void B(boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public boolean A() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public boolean C() {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public void D() {
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public List<SearchFilterProperty> E() {
        return null;
    }

    public List<com.xunmeng.pinduoduo.image_search.entity.g> K() {
        return this.R;
    }

    public String P() {
        return this.T;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> t() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> u() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> v() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> w() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public DynamicSortBarModel z() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.c
    public void x(com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar, boolean z) {
        y(z);
    }
}
