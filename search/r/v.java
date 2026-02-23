package com.xunmeng.pinduoduo.search.r;

import android.content.Context;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class v extends com.xunmeng.pinduoduo.app_search_common.f.a<com.xunmeng.pinduoduo.search.filter.b.a> {
    private int b;

    @Override // com.xunmeng.pinduoduo.app_search_common.f.a
    public void a(Context context) {
        String str;
        if (((com.xunmeng.pinduoduo.search.filter.b.a) this.t).f() != null) {
            str = ((com.xunmeng.pinduoduo.search.filter.b.a) this.t).f().getId();
        } else {
            str = com.pushsdk.a.d;
        }
        EventTrackSafetyUtils.with(context).append("prop_type_idx", this.b).append("prop_type_id", str).pageElSn(3150334).impr().track();
    }

    public v(com.xunmeng.pinduoduo.search.filter.b.a aVar, int i) {
        super(aVar);
        this.b = i;
    }
}
