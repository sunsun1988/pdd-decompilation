package com.xunmeng.pinduoduo.market_ad_common.tracker;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.market_ad_common.scheduler.g;
import com.xunmeng.pinduoduo.msg_floating.data.FloatingData;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class l implements com.xunmeng.pinduoduo.market_ad_common.scheduler.e {
    private final int b;

    @Override // com.xunmeng.pinduoduo.market_ad_common.scheduler.e
    public void a(String str, int i, String str2, Map map) {
        String str3;
        Logger.logI("MRS.ClintTracker", " unshow track " + str + " " + i + ", " + map, "0");
        try {
            if (com.xunmeng.pinduoduo.market_ad_common.scheduler.i.e()) {
                g.a h = com.xunmeng.pinduoduo.market_ad_common.scheduler.g.q().h(str);
                String str4 = com.pushsdk.a.d;
                if (map != null) {
                    str3 = String.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.h(map, "biz_msg_id"));
                } else {
                    str3 = com.pushsdk.a.d;
                }
                g.a f = h.f(str3);
                if (map != null) {
                    str4 = String.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.h(map, "request_id"));
                }
                b.b(f.i(str4).g(FloatingData.BIZ_TYPE_NORMAL).j(this.b).b(i).d(str2).a());
            }
        } catch (Exception e) {
            Logger.e("MRS.ClintTracker", e);
        }
    }

    public l(int i) {
        this.b = i;
    }
}
