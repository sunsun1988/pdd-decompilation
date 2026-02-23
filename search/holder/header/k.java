package com.xunmeng.pinduoduo.search.holder.header;

import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableStateManager;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class k extends SimpleHolder<Goods> {
    private RecyclerView c;

    private k(View view, RecyclerView recyclerView, PDDFragment pDDFragment) {
        super(view);
        RecyclerView recyclerView2 = (RecyclerView) findById(R.id.pdd_res_0x7f091479);
        this.c = recyclerView2;
        recyclerView2.setLayoutManager(new LinearLayoutManager(view.getContext(), 0, false));
        com.xunmeng.pinduoduo.search.a aVar = new com.xunmeng.pinduoduo.search.a(view.getContext(), pDDFragment);
        this.c.setAdapter(aVar);
        ChildRecyclerViewTrackableManager childRecyclerViewTrackableManager = new ChildRecyclerViewTrackableManager(this.c, aVar, aVar);
        childRecyclerViewTrackableManager.setMinVisibleRatio(0.75f);
        new ChildRecyclerViewTrackableStateManager().init(new ImpressionTracker(childRecyclerViewTrackableManager), this.c, recyclerView, pDDFragment);
    }

    public static k a(LayoutInflater layoutInflater, ViewGroup viewGroup, RecyclerView recyclerView, PDDFragment pDDFragment) {
        return new k(layoutInflater.inflate(R.layout.pdd_res_0x7f0c04d3, viewGroup, false), recyclerView, pDDFragment);
    }

    public void b(com.xunmeng.pinduoduo.search.viewmodel.a aVar, boolean z) {
        com.xunmeng.pinduoduo.search.entity.header.e w = aVar.w();
        if (w == null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
            return;
        }
        com.xunmeng.pinduoduo.search.a aVar2 = (com.xunmeng.pinduoduo.search.a) this.c.getAdapter();
        List<com.xunmeng.pinduoduo.search.entity.k> a2 = w.a();
        if (aVar2 != null && !a2.isEmpty()) {
            if (aVar.aA() || z) {
                aVar2.a(a2);
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.c.getLayoutManager();
                if (linearLayoutManager != null && !z) {
                    linearLayoutManager.scrollToPositionWithOffset(0, 0);
                }
                aVar.az(false);
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
    }
}
