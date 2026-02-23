package com.xunmeng.pinduoduo.market_common_interface;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.router.Router;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d implements b {

    /* renamed from: a  reason: collision with root package name */
    b f18110a;
    private String b = "MRS.DummyMessageReceiver";

    @Override // com.xunmeng.pinduoduo.market_common_interface.b
    public void onMessageReceive(String str, Object obj) {
        String str2 = this.b;
        Logger.logI(str2, " on receive " + str, "0");
        String str3 = this.b;
        Logger.logI(str3, " on extra " + obj, "0");
        if (this.f18110a == null) {
            this.f18110a = (b) Router.build("default_market_msg_receiver").getModuleService(b.class);
        }
        this.f18110a.onMessageReceive(str, obj);
    }

    @Override // com.xunmeng.pinduoduo.market_common_interface.b
    public boolean dispatchMarketChannel() {
        return AbTest.instance().isFlowControl("ab_resource_manage_market_channel_5630", true);
    }
}
