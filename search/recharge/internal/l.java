package com.xunmeng.pinduoduo.search.recharge.internal;

import android.content.Context;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class l extends com.xunmeng.pinduoduo.app_search_common.f.a<String> {
    public l(String str) {
        super(com.pushsdk.a.d, str);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.f.a
    public void a(Context context) {
        NewEventTrackerUtils.with(context).pageElSn(383407).impr().track();
    }
}
