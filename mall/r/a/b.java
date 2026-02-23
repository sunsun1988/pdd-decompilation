package com.xunmeng.pinduoduo.mall.r.a;

import android.content.Context;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends Trackable<com.xunmeng.pinduoduo.mall.entity.combinedOrder.c> {
    public void a(Context context) {
        NewEventTrackerUtils.with(context).pageElSn(5587410).append("goods_id", ((com.xunmeng.pinduoduo.mall.entity.combinedOrder.c) this.t).getGoodsId()).impr().track();
        NewEventTrackerUtils.with(context).pageElSn(5587411).append("goods_id", ((com.xunmeng.pinduoduo.mall.entity.combinedOrder.c) this.t).getGoodsId()).impr().track();
        NewEventTrackerUtils.with(context).pageElSn(5595035).append("goods_id", ((com.xunmeng.pinduoduo.mall.entity.combinedOrder.c) this.t).getGoodsId()).impr().track();
    }

    public b(com.xunmeng.pinduoduo.mall.entity.combinedOrder.c cVar) {
        super(cVar);
    }
}
