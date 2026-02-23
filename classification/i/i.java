package com.xunmeng.pinduoduo.classification.i;

import android.content.Context;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i extends Trackable<String> {
    private int b;
    private String c;

    public i(String str, int i) {
        super(com.pushsdk.a.d, str);
        this.b = i;
        this.c = str;
    }

    public void a(Context context) {
        EventTrackSafetyUtils.with(context).pageElSn(3457163).append("tag_idx", this.b).append("tag_name", this.c).impr().track();
    }
}
