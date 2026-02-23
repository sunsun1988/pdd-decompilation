package com.xunmeng.pinduoduo.search.r;

import android.content.Context;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class m extends com.xunmeng.pinduoduo.app_search_common.f.a<String> {
    @Override // com.xunmeng.pinduoduo.app_search_common.f.a
    public void a(Context context) {
        EventTrackSafetyUtils.with(context).pageElSn(4552045).impr().track();
    }

    public m(String str, String str2) {
        super(str, str2);
    }
}
