package com.xunmeng.pinduoduo.web.modules.api_pre_request;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnLoadUrlEvent;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ApiPreReqSubscriber extends com.xunmeng.pinduoduo.meepo.core.base.a implements OnDestroyEvent, OnLoadUrlEvent {
    private com.aimi.android.hybrid.b.a hybrid;

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075YN", "0");
        if (!c.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075YO", "0");
        } else {
            this.page.t().n(new b(this.page));
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent
    public void onDestroy() {
        if (!c.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075YO", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Z9", "0");
        e.c().h(this.page);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnLoadUrlEvent
    public void onLoadUrl(String str) {
        if (!c.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075YO", "0");
        } else if (this.page.w().k("IS_FIRST_LOAD", true)) {
            this.page.w().a("IS_FIRST_LOAD", false);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Zl", "0");
        } else {
            e.c().h(this.page);
            this.page.O().c(0);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075ZG", "0");
        }
    }
}
