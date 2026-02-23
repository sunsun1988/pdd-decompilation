package com.xunmeng.pinduoduo.favbase.l;

import android.content.Context;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h extends Trackable<Goods> {
    public void a(Context context) {
        EventTrackSafetyUtils.with(context).impr().pageElSn(5309840).append("goods_id", ((Goods) this.t).goods_id).track();
    }

    public h(Goods goods) {
        super(goods);
    }
}
