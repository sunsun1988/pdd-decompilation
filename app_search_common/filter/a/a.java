package com.xunmeng.pinduoduo.app_search_common.filter.a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.SearchFilterPrice;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.d;
import com.xunmeng.pinduoduo.app_search_common.filter.h;
import com.xunmeng.pinduoduo.app_search_common.filter.i;
import com.xunmeng.pinduoduo.app_search_common.filter.outside.a;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends SimpleHolder<com.xunmeng.pinduoduo.app_search_common.filter.c> implements i, TagCloudLayout.TagItemClickListener {
    public TagCloudLayout b;
    protected c c;
    protected Context d;
    protected LayoutInflater e;
    public h f;
    protected com.xunmeng.pinduoduo.app_search_common.filter.c g;

    @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: h */
    public void bindData(com.xunmeng.pinduoduo.app_search_common.filter.c cVar) {
        com.xunmeng.pinduoduo.app_search_common.filter.c cVar2;
        if (cVar == null) {
            return;
        }
        this.g = cVar;
        LinkedList linkedList = new LinkedList();
        Iterator V = l.V(cVar.u());
        while (V.hasNext()) {
            d dVar = (d) V.next();
            if (dVar != null && dVar.isTemporarySelected()) {
                linkedList.add(dVar);
            }
        }
        if (l.u(linkedList) == 0 && (cVar2 = this.g) != null && cVar2.F()[0] != null) {
            linkedList.add(new b(this.g.F()[0]));
        }
        Iterator V2 = l.V(cVar.v());
        while (V2.hasNext()) {
            d dVar2 = (d) V2.next();
            if (dVar2 != null && dVar2.isTemporarySelected()) {
                linkedList.add(dVar2);
            }
        }
        Iterator V3 = l.V(cVar.w());
        while (V3.hasNext()) {
            d dVar3 = (d) V3.next();
            if (dVar3 != null && dVar3.isTemporarySelected()) {
                linkedList.add(dVar3);
            }
        }
        List<d> t = cVar.t();
        for (int u = l.u(t) - 1; u >= 0; u--) {
            d dVar4 = (d) l.y(t, u);
            if (dVar4 != null && dVar4.isTemporarySelected()) {
                linkedList.add(dVar4);
            }
        }
        com.xunmeng.pinduoduo.app_search_common.filter.c cVar3 = this.g;
        if (cVar3 != null) {
            cVar3.s(linkedList);
        }
        this.c.a(linkedList);
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout.TagItemClickListener
    public void onItemClick(int i) {
        d item = this.c.getItem(i);
        if (item != null && this.g != null) {
            item.setTemporarySelected(false);
            item.commitSelected(true);
            this.g.t().remove(item);
            if (!(item instanceof com.xunmeng.pinduoduo.app_search_common.filter.outside.a) && !(item instanceof a.C0422a)) {
                if (item instanceof SearchFilterPrice) {
                    SearchFilterPrice[] F = this.g.F();
                    F[0] = null;
                    F[1] = null;
                }
            } else {
                this.g.o().n(item);
            }
            this.c.b(i);
            this.g.y(true);
            i(i, item);
            h hVar = this.f;
            if (hVar != null) {
                hVar.a(item);
            }
        }
    }

    public a(View view, LayoutInflater layoutInflater) {
        super(view);
        this.d = view.getContext();
        this.e = layoutInflater;
        this.c = new c(this.d);
        TagCloudLayout tagCloudLayout = (TagCloudLayout) findById(R.id.pdd_res_0x7f091620);
        this.b = tagCloudLayout;
        tagCloudLayout.setAdapter(this.c);
        this.b.setItemClickListener(this);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.i
    public void a(com.xunmeng.pinduoduo.app_search_common.filter.c cVar, boolean z) {
        bindData(cVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void i(int i, d dVar) {
    }
}
