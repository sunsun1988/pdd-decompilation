package com.xunmeng.pinduoduo.mall.r.a;

import android.content.Context;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends Trackable<String> {
    public void a(Context context) {
        NewEventTrackerUtils.with(context).pageElSn(5587415).append("goods_id", (String) this.t).impr().track();
    }

    public c(String str) {
        super(str);
    }
}
