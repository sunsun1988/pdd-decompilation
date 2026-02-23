package com.xunmeng.pinduoduo.review.k;

import android.content.Context;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static void a(Context context, int i, String str, String str2) {
        NewEventTrackerUtils.with(context).pageElSn(2160373).appendSafely("page_sn", str2).appendSafely("review_short_pos", (Object) Integer.valueOf(i)).appendSafely("review_id", str).impr().track();
    }

    public static void b(Context context, int i, String str, String str2) {
        NewEventTrackerUtils.with(context).pageElSn(2160373).appendSafely("page_sn", str2).appendSafely("review_short_pos", (Object) Integer.valueOf(i)).appendSafely("review_id", str).click().track();
    }

    public static void c(Context context, String str, String str2, boolean z, String str3) {
        int i;
        EventTrackSafetyUtils.Builder with = NewEventTrackerUtils.with(context);
        if (z) {
            i = 3672780;
        } else {
            i = 2160371;
        }
        with.pageElSn(i).appendSafely("review_id", str).appendSafely("pgc_id", str2).appendSafely("page_sn", str3).click().track();
    }

    public static void d(Context context, String str, String str2) {
        NewEventTrackerUtils.with(context).pageElSn(2300142).appendSafely("page_sn", str2).appendSafely("review_id", str).click().track();
    }
}
