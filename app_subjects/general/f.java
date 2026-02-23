package com.xunmeng.pinduoduo.app_subjects.general;

import android.content.Context;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.app_subjects.entity.TabEntity;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f extends Trackable<TabEntity> {
    private String b;

    public f(TabEntity tabEntity, String str, String str2) {
        super(tabEntity, str2);
        this.b = str;
    }

    public void a(Context context) {
        Long l;
        EventTrackSafetyUtils.Builder append = NewEventTrackerUtils.with(context).impr().pageElSn(99831).append("scene_group", this.b);
        if (this.t != 0) {
            l = Long.valueOf(((TabEntity) this.t).tab_id);
        } else {
            l = null;
        }
        append.appendSafely("tab_id", (Object) l).track();
    }
}
