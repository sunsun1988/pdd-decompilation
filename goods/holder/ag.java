package com.xunmeng.pinduoduo.goods.holder;

import android.support.v7.widget.GridLayoutManager;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.RecommendContentInfoDataList;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ag extends av implements View.OnClickListener, c, com.xunmeng.pinduoduo.goods.z.m {
    private com.xunmeng.pinduoduo.goods.b.s c;
    private TextView d;
    private LinearLayout e;
    private final PDDRecyclerView f;
    private String g;
    private final n h;
    private ImpressionTracker i;
    private int j;

    public static boolean b(com.xunmeng.pinduoduo.goods.model.m mVar) {
        RecommendContentInfoDataList.DataList a2;
        List<Goods> contentGoodsList;
        return (mVar == null || (a2 = com.xunmeng.pinduoduo.goods.util.ar.a((RecommendContentInfoDataList) com.xunmeng.pinduoduo.arch.foundation.b.f.c(mVar).h(aj.f15906a).h(ak.f15907a).j(null))) == null || a2.getMetaMap() == null || (contentGoodsList = a2.getContentGoodsList()) == null || contentGoodsList.isEmpty()) ? false : true;
    }

    @Override // com.xunmeng.pinduoduo.goods.z.m
    public void a() {
        this.i.startTracking();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073BC", "0");
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        if (TextUtils.isEmpty(this.g)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073C7", "0");
            com.xunmeng.pinduoduo.goods.m.a.c.b(view.getContext(), 50000, "GoodsDetail.ProductListRecommendHolder#click", "jumpLink is null");
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.b(view.getContext()).b(1440667).f("type", this.j).n().p();
        com.xunmeng.pinduoduo.router.e.a(this.itemView.getContext(), RouterService.getInstance().url2ForwardProps(this.g), null);
    }

    public ag(View view) {
        super(view);
        this.d = (TextView) view.findViewById(R.id.tv_content);
        this.e = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f8e);
        PDDRecyclerView pDDRecyclerView = (PDDRecyclerView) view.findViewById(R.id.pdd_res_0x7f09146b);
        this.f = pDDRecyclerView;
        pDDRecyclerView.setNestedScrollingEnabled(true);
        n nVar = new n();
        this.h = nVar;
        this.c = new com.xunmeng.pinduoduo.goods.b.s(view.getContext());
        pDDRecyclerView.addItemDecoration(nVar);
        pDDRecyclerView.setAdapter(this.c);
        com.xunmeng.pinduoduo.goods.b.s sVar = this.c;
        this.i = new ImpressionTracker(new RecyclerViewTrackableManager(pDDRecyclerView, sVar, sVar));
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment) {
        String str = null;
        RecommendContentInfoDataList recommendContentInfoDataList = (RecommendContentInfoDataList) com.xunmeng.pinduoduo.arch.foundation.b.f.c(mVar).h(ah.f15904a).h(ai.f15905a).j(null);
        if (recommendContentInfoDataList == null) {
            m();
            return;
        }
        GoodsViewModel from = GoodsViewModel.from(productDetailFragment);
        if (from != null) {
            from.setListMallRecommendTracker(this);
        }
        RecommendContentInfoDataList.DataList a2 = com.xunmeng.pinduoduo.goods.util.ar.a(recommendContentInfoDataList);
        if (a2 == null) {
            m();
            return;
        }
        List<Goods> contentGoodsList = a2.getContentGoodsList();
        CollectionUtils.removeNull(contentGoodsList);
        if (contentGoodsList != null && !contentGoodsList.isEmpty()) {
            this.h.f15957a = com.xunmeng.pinduoduo.aop_defensor.l.u(contentGoodsList);
            RecommendContentInfoDataList.MetaMap metaMap = a2.getMetaMap();
            if (metaMap == null) {
                m();
                return;
            }
            this.j = metaMap.getType();
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, metaMap.getContentName());
            this.g = metaMap.getJumpLink();
            this.e.setOnClickListener(this);
            this.f.setLayoutManager(new GridLayoutManager(this.itemView.getContext(), 1, 0, false));
            com.xunmeng.pinduoduo.goods.b.s sVar = this.c;
            int i = this.j;
            String str2 = this.g;
            if (mVar != null) {
                str = mVar.u();
            }
            sVar.a(i, contentGoodsList, str2, str);
            return;
        }
        m();
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void setItemFlex(ItemFlex itemFlex) {
        d.c(this, itemFlex);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment, int i) {
        d.a(this, mVar, productDetailFragment, i);
    }
}
