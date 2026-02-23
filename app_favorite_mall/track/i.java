package com.xunmeng.pinduoduo.app_favorite_mall.track;

import android.content.Context;
import com.xunmeng.pinduoduo.util.impr.Trackable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class i extends Trackable<String> {
    private Context b;

    @Override // com.xunmeng.pinduoduo.util.impr.Trackable
    public void track() {
        super.track();
        com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.b).pageElSn(802022).impr().track();
    }

    public i(String str, String str2) {
        super(str, str2);
    }

    public i a(Context context) {
        this.b = context;
        return this;
    }
}
