package com.xunmeng.pinduoduo.web.meepo.extension;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.meepo.core.event.OnJsAlertEvent;
import com.xunmeng.pinduoduo.web.aa;
import java.util.HashMap;
import mecox.webkit.JsResult;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class OldBridgeReportSubscriber extends com.xunmeng.pinduoduo.meepo.core.base.a implements OnJsAlertEvent {
    private boolean logged = false;

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
        PLog.logD(com.pushsdk.a.d, "\u0005\u00075UD", "0");
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnJsAlertEvent
    public void onJsAlert(String str, String str2, JsResult jsResult, boolean z) {
        PLog.logD(com.pushsdk.a.d, "\u0005\u00075UE", "0");
        if (this.page != null && !this.logged && z) {
            this.logged = true;
            PLog.logE("Web.Subscriber.OldBridgeReportSubscriber", "OldBridgeJs:" + this.page.o(), "0");
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "error_message", "onJsAlert should not be used");
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "failing_url", this.page.o());
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "failing_page", com.xunmeng.pinduoduo.aop_defensor.r.a(str).getPath());
            if (aa.a()) {
                com.xunmeng.pinduoduo.common.track.a.a().c(this.page.m()).i(this.page.o()).e(30100).g(hashMap).d(2).f("onJsAlert should not be used").l();
            }
        }
    }
}
