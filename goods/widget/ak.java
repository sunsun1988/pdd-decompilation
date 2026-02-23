package com.xunmeng.pinduoduo.goods.widget;

import android.view.View;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.widget.HorizontalRecyclerView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ak extends com.xunmeng.pinduoduo.goods.holder.b.a<com.xunmeng.pinduoduo.goods.model.m> {
    private com.xunmeng.pinduoduo.goods.util.aq o;
    private HorizontalRecyclerView p;
    private ImpressionTracker q;
    private com.xunmeng.pinduoduo.goods.b.l r;
    private CenterLayoutManager s;
    private String t;

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: m */
    public com.xunmeng.pinduoduo.goods.model.m j(com.xunmeng.pinduoduo.goods.model.m mVar, GoodsDynamicSection goodsDynamicSection) {
        com.xunmeng.pinduoduo.goods.util.aq aqVar = mVar.z;
        this.o = aqVar;
        if (aqVar == null) {
            return null;
        }
        return mVar;
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    /* renamed from: n */
    public void l(com.xunmeng.pinduoduo.goods.model.m mVar) {
        com.xunmeng.pinduoduo.goods.entity.f fVar;
        com.xunmeng.pinduoduo.goods.b.l lVar;
        com.xunmeng.pinduoduo.goods.util.aq aqVar = this.o;
        if (aqVar != null && (fVar = aqVar.d) != null && fVar.f15805a != null) {
            com.xunmeng.pinduoduo.goods.utils.b.j(this.b, 0);
            com.xunmeng.pinduoduo.goods.b.l lVar2 = this.r;
            if (lVar2 == null) {
                com.xunmeng.pinduoduo.goods.b.l lVar3 = new com.xunmeng.pinduoduo.goods.b.l(this.d, fVar.f15805a, this.o, this.p);
                this.r = lVar3;
                lVar3.f15670a = mVar.J;
                this.p.setAdapter(this.r);
            } else {
                lVar2.e(this.o);
            }
            this.r.f();
            this.r.notifyDataSetChanged();
            if (this.q == null && (lVar = this.r) != null) {
                ImpressionTracker impressionTracker = new ImpressionTracker(new RecyclerViewTrackableManager(this.p, lVar, lVar));
                this.q = impressionTracker;
                impressionTracker.startTracking();
            }
            this.t = mVar.u();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.b.a
    public void k(View view) {
        HorizontalRecyclerView horizontalRecyclerView = (HorizontalRecyclerView) view.findViewById(R.id.pdd_res_0x7f091328);
        this.p = horizontalRecyclerView;
        horizontalRecyclerView.setItemAnimator(null);
        if (this.s == null) {
            CenterLayoutManager centerLayoutManager = new CenterLayoutManager(this.d, 0, false);
            this.s = centerLayoutManager;
            this.p.setLayoutManager(centerLayoutManager);
        }
    }
}
