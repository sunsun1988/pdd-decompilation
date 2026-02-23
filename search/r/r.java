package com.xunmeng.pinduoduo.search.r;

import android.content.Context;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class r extends com.xunmeng.pinduoduo.app_search_common.f.a<com.xunmeng.pinduoduo.search.entity.j> {
    private final String b;

    @Override // com.xunmeng.pinduoduo.app_search_common.f.a
    public void a(Context context) {
        if (((com.xunmeng.pinduoduo.search.entity.j) this.t) == null) {
            return;
        }
        EventTrackSafetyUtils.with(context).pageElSn(5508428).appendSafely("brand_id", this.b).impr().track();
    }

    public r(com.xunmeng.pinduoduo.search.entity.j jVar, String str, String str2) {
        super(jVar, str);
        this.b = str2;
    }
}
