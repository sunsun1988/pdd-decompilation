package com.xunmeng.pinduoduo.favbase.l;

import android.content.Context;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends Trackable<Integer> {
    public void a(Context context) {
        EventTrackSafetyUtils.with(context).pageElSn(5309841).impr().track();
    }

    public b(Integer num) {
        super(num);
    }
}
