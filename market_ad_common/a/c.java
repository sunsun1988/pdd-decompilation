package com.xunmeng.pinduoduo.market_ad_common.a;

import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c implements com.xunmeng.pinduoduo.market_ad_common.c.b {
    public static com.android.efix.a b;

    @Override // com.xunmeng.pinduoduo.market_ad_common.c.b
    public boolean a(String str) {
        e c = d.c(new Object[]{str}, this, b, false, 22409);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return !com.aimi.android.common.build.a.q || com.aimi.android.common.build.a.f883a || AbTest.instance().isFlowControl("ab_market_ad_lite_enable_5300", true);
    }

    public String toString() {
        return "LiteFilter";
    }
}
