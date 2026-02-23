package com.xunmeng.pinduoduo.search.r;

import android.content.Context;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i extends Trackable<com.xunmeng.pinduoduo.search.entity.n> {
    private int b;

    public void a(Context context) {
        if (this.t == 0) {
            return;
        }
        EventTrackSafetyUtils.with(context).pageElSn(6562095).appendSafely("brand_id", ((com.xunmeng.pinduoduo.search.entity.n) this.t).b()).appendSafely("prop_id", ((com.xunmeng.pinduoduo.search.entity.n) this.t).a()).appendSafely("tag_idx", (Object) Integer.valueOf(this.b)).impr().track();
    }

    public i(com.xunmeng.pinduoduo.search.entity.n nVar, int i) {
        super(nVar);
        this.b = i;
    }
}
