package com.xunmeng.pinduoduo.image_search.h;

import android.content.Context;
import com.aimi.android.common.stat.EventStat;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class p {
    public static void a(Context context, EventStat.Op op) {
        if (context != null) {
            EventTrackSafetyUtils.with(context).pageElSn(328852).op(op).track();
        }
    }
}
