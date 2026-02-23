package com.xunmeng.pinduoduo.goods.z;

import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.entity.RecommendContentInfo;
import com.xunmeng.pinduoduo.goods.entity.RecommendContentInfoDataList;
import com.xunmeng.pinduoduo.goods.util.ar;
import com.xunmeng.pinduoduo.goods.z.n;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class q extends n.a<com.xunmeng.pinduoduo.goods.model.m> implements l {
    public static q a() {
        return new q();
    }

    @Override // com.xunmeng.pinduoduo.goods.z.n.a
    public Trackable<com.xunmeng.pinduoduo.goods.model.m> b(com.xunmeng.pinduoduo.goods.model.m mVar, String str) {
        return new q(mVar, str);
    }

    @Override // com.xunmeng.pinduoduo.goods.z.l
    public void d(Context context) {
        GoodsViewModel from;
        m listMallRecommendTracker;
        RecommendContentInfoDataList.DataList a2;
        RecommendContentInfoDataList.MetaMap metaMap;
        if (this.t == 0) {
            return;
        }
        int i = 0;
        RecommendContentInfo recommendContentInfo = ((com.xunmeng.pinduoduo.goods.model.m) this.t).K;
        if (recommendContentInfo != null && (a2 = ar.a(recommendContentInfo.getDataList())) != null && (metaMap = a2.getMetaMap()) != null) {
            i = metaMap.getType();
        }
        com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(1440667).f("type", i).o().p();
        if (this.t != 0 && (context instanceof LifecycleOwner) && (from = GoodsViewModel.from((LifecycleOwner) context)) != null && (listMallRecommendTracker = from.getListMallRecommendTracker()) != null) {
            listMallRecommendTracker.a();
        }
    }

    private q() {
    }

    public q(com.xunmeng.pinduoduo.goods.model.m mVar, String str) {
        super(mVar, str);
    }
}
