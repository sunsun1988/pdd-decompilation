package com.xunmeng.pinduoduo.market_ad_common.scheduler.c;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.market_ad_common.scheduler.h;
import com.xunmeng.pinduoduo.market_ad_common.tracker.g;
import com.xunmeng.pinduoduo.market_ad_common.tracker.i;
import com.xunmeng.pinduoduo.market_ad_common.tracker.j;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements com.xunmeng.pinduoduo.market_ad_common.scheduler.a<Integer> {
    private static String d = "MRS.ImprManager";
    private final com.xunmeng.pinduoduo.market_ad_common.scheduler.c e;
    private final i f;
    private boolean g;

    @Override // com.xunmeng.pinduoduo.market_ad_common.scheduler.a
    public void b() {
        Logger.logI(d, "\u0005\u00073WV", "0");
        a.a().e();
    }

    @Override // com.xunmeng.pinduoduo.market_ad_common.scheduler.a
    /* renamed from: c */
    public void a(Integer num, String str) {
        String str2 = d;
        Logger.logW(str2, " on impr callback " + num, "0");
        this.f.E();
        j.a(this.f);
        if (p.b(num) != 100) {
            g.m(this.e.resourceType());
            if (com.xunmeng.pinduoduo.market_ad_common.tracker.a.a()) {
                if (TextUtils.isEmpty(str)) {
                    str = "unknown";
                }
                com.xunmeng.pinduoduo.market_ad_common.tracker.a.f(String.valueOf(this.f.f18073a), this.e.resourceType(), false, str);
            }
        } else {
            g.l(this.e.resourceType());
            if (com.xunmeng.pinduoduo.market_ad_common.tracker.a.a() && TextUtils.equals(this.e.resourceType(), "local_notification")) {
                com.xunmeng.pinduoduo.market_ad_common.tracker.a.e(String.valueOf(this.f.f18073a), this.e.resourceType(), com.pushsdk.a.d);
            }
        }
        a.a().d(p.b(num));
        h.d();
    }

    public b(com.xunmeng.pinduoduo.market_ad_common.scheduler.c cVar, i iVar, boolean z) {
        this.e = cVar;
        this.f = iVar;
        this.g = z;
    }
}
