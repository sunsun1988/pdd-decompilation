package com.xunmeng.pinduoduo.search.r;

import android.content.Context;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends com.xunmeng.pinduoduo.app_search_common.f.a<com.xunmeng.pinduoduo.search.viewmodel.a> {
    private String b() {
        if (this.t == 0) {
            return null;
        }
        return com.xunmeng.pinduoduo.apm.common.utils.g.f(((com.xunmeng.pinduoduo.search.viewmodel.a) this.t).ab());
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.f.a
    public void a(Context context) {
        EventTrackSafetyUtils.with(context).pageElSn(637969).append("query_list", b()).impr().track();
    }

    public d(com.xunmeng.pinduoduo.search.viewmodel.a aVar, String str) {
        super(aVar, str);
    }
}
