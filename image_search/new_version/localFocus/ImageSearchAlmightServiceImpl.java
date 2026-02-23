package com.xunmeng.pinduoduo.image_search.new_version.localFocus;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.image_search.api.services.ISearchImageAlmightService;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ImageSearchAlmightServiceImpl implements ISearchImageAlmightService {
    @Override // com.xunmeng.pinduoduo.image_search.api.services.ISearchImageAlmightService
    public void preThinCompload() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Jn", "0");
        a.l();
    }

    @Override // com.xunmeng.pinduoduo.image_search.api.services.ISearchImageAlmightService
    public void preload() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Jm", "0");
        a.m();
    }

    @Override // com.xunmeng.pinduoduo.image_search.api.services.ISearchImageAlmightService
    public boolean getLocalFocusAb() {
        boolean e = i.e();
        boolean s = com.xunmeng.pinduoduo.apollo.a.l().s("ab_image_search_auto_scan_switch_5480", false);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073JR\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(e), Boolean.valueOf(s));
        if (!e || !s) {
            return false;
        }
        return true;
    }
}
