package com.xunmeng.pinduoduo.goods.holder.b.a;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.PropertyItem;
import com.xunmeng.pinduoduo.goods.entity.section.data.d;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends com.xunmeng.pinduoduo.goods.holder.b.a<List<PropertyItem>> {
    private RecyclerView o;
    private a p;
    private ImpressionTracker q;
    private boolean r;
    private JsonElement s;

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: m */
    public List<PropertyItem> j(m mVar, GoodsDynamicSection goodsDynamicSection) {
        d dVar;
        if (goodsDynamicSection != null && (dVar = (d) goodsDynamicSection.getSectionData(d.class)) != null) {
            this.s = dVar.f15839a;
            List<PropertyItem> b = dVar.b();
            if (b != null && !b.isEmpty()) {
                return b;
            }
        }
        GoodsResponse d = mVar.d();
        if (d == null || d.getGoodsPropertyType() != 1) {
            return null;
        }
        return d.getGoodsProperty();
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    public void k(View view) {
        Context context = view.getContext();
        this.p = new a(context);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f091478);
        this.o = recyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.p);
            this.o.setNestedScrollingEnabled(false);
            this.o.setLayoutManager(new LinearLayoutManager(context, 0, false));
            RecyclerView recyclerView2 = this.o;
            a aVar = this.p;
            this.q = new ImpressionTracker(new RecyclerViewTrackableManager(recyclerView2, aVar, aVar));
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: n */
    public void l(List<PropertyItem> list) {
        if (list.isEmpty()) {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.b, 8);
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.b.j(this.b, 0);
        a aVar = this.p;
        if (aVar != null) {
            aVar.a(list, this.s);
        }
        ImpressionTracker impressionTracker = this.q;
        if (impressionTracker != null) {
            impressionTracker.startTracking();
        }
        if (!this.r) {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.d).b(39208).o().p();
            this.r = true;
        }
    }
}
