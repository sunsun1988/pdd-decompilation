package com.xunmeng.pinduoduo.wallet.pay.internal.c;

import android.content.Context;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e {
    private static Map<String, String> c(String str) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "page_el_sn", str);
        return hashMap;
    }

    public static void a(Context context, String str) {
        EventTrackSafetyUtils.trackEvent(context, EventWrapper.wrap(EventStat.Op.IMPR), c(str));
    }

    public static void b(Context context, String str) {
        EventTrackSafetyUtils.trackEvent(context, EventWrapper.wrap(EventStat.Op.CLICK), c(str));
    }
}
