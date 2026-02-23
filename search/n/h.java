package com.xunmeng.pinduoduo.search.n;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_search_common.g.m;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h extends com.xunmeng.pinduoduo.app_search_common.filter.a.a {
    @Override // com.xunmeng.pinduoduo.app_search_common.filter.a.a, com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: h */
    public void bindData(com.xunmeng.pinduoduo.app_search_common.filter.c cVar) {
        String searchFilterParam;
        if (cVar == null) {
            return;
        }
        this.g = cVar;
        LinkedList linkedList = new LinkedList();
        Iterator V = l.V(cVar.u());
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar = (com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V.next();
            if (dVar != null && dVar.isTemporarySelected()) {
                linkedList.add(dVar);
            }
        }
        if (l.u(linkedList) == 0 && this.g.F()[0] != null) {
            linkedList.add(new com.xunmeng.pinduoduo.app_search_common.filter.a.b(this.g.F()[0]));
        }
        Iterator V2 = l.V(cVar.v());
        while (V2.hasNext()) {
            com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar2 = (com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V2.next();
            if (dVar2 != null && dVar2.isTemporarySelected()) {
                linkedList.add(dVar2);
            }
        }
        Iterator V3 = l.V(cVar.w());
        while (V3.hasNext()) {
            com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar3 = (com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V3.next();
            if (dVar3 != null && dVar3.isTemporarySelected()) {
                linkedList.add(dVar3);
            }
        }
        List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> t = cVar.t();
        for (int u = l.u(t) - 1; u >= 0; u--) {
            com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar4 = (com.xunmeng.pinduoduo.app_search_common.filter.entity.d) l.y(t, u);
            if (dVar4 != null && dVar4.isTemporarySelected() && (searchFilterParam = dVar4.getSearchFilterParam()) != null && !searchFilterParam.startsWith("price")) {
                linkedList.add(dVar4);
            }
        }
        this.g.s(linkedList);
        this.c.a(linkedList);
    }

    public static h j(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new h(layoutInflater.inflate(R.layout.pdd_res_0x7f0c04cb, viewGroup, false), layoutInflater);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_search_common.filter.a.a
    public void i(int i, com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar) {
        JsonElement jsonElement;
        super.i(i, dVar);
        if (this.g instanceof com.xunmeng.pinduoduo.search.filter.g) {
            jsonElement = ((com.xunmeng.pinduoduo.search.filter.g) this.g).aA();
        } else {
            jsonElement = null;
        }
        EventTrackSafetyUtils.with(this.d).pageElSn(1173122).append("type", k()).appendSafely("p_search", (Object) jsonElement).append("filter_name", m.e(dVar)).idx(i).click().track();
    }

    public h(View view, LayoutInflater layoutInflater) {
        super(view, layoutInflater);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.a.a, com.xunmeng.pinduoduo.app_search_common.filter.i
    public void a(com.xunmeng.pinduoduo.app_search_common.filter.c cVar, boolean z) {
    }

    public int k() {
        return 0;
    }
}
