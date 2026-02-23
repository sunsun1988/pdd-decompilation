package com.xunmeng.pinduoduo.timeline.remindlist.d;

import android.content.Context;
import android.support.v4.app.Fragment;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {
    public static EventTrackSafetyUtils.Builder a(Context context, String str, int i) {
        return EventTrackSafetyUtils.with(context).append("remind_sn", str).append("storage_type", i);
    }

    public static EventTrackSafetyUtils.Builder b(Fragment fragment, String str, int i) {
        return EventTrackSafetyUtils.with(fragment).append("remind_sn", str).append("storage_type", i);
    }
}
