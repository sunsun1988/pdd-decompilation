package com.xunmeng.pinduoduo.search.r;

import android.content.Context;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class o extends com.xunmeng.pinduoduo.app_search_common.f.a<com.xunmeng.pinduoduo.app_search_common.filter.entity.c> {
    private final int b;

    public o(com.xunmeng.pinduoduo.app_search_common.filter.entity.c cVar, int i) {
        super(cVar);
        this.b = i;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.f.a
    public void a(Context context) {
        EventTrackSafetyUtils.with(context).append("tag_idx", this.b).append("tag_name", ((com.xunmeng.pinduoduo.app_search_common.filter.entity.c) this.t).getDisplayText()).impr().pageElSn(3457163).track();
    }
}
