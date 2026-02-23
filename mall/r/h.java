package com.xunmeng.pinduoduo.mall.r;

import android.content.Context;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.mall.entity.GoodsCategoryEntity;
import com.xunmeng.pinduoduo.mall.holder.ap;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h extends Trackable<GoodsCategoryEntity> {
    public void a(Context context) {
        super.track();
        if (this.t == 0) {
            return;
        }
        NewEventTrackerUtils.with(context).pageElSn(4062237).append("cat_level", ap.b((GoodsCategoryEntity) this.t)).append("goods_id", ((GoodsCategoryEntity) this.t).getGoodsId()).impr().track();
    }

    public h(GoodsCategoryEntity goodsCategoryEntity) {
        super(goodsCategoryEntity);
    }
}
