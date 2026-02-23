package com.xunmeng.pinduoduo.address.lbs.init;

import android.util.Log;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.address.lbs.h;
import com.xunmeng.pinduoduo.address.lbs.location.i;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c implements com.aimi.android.common.g.a {
    public c() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071OK", "0");
    }

    @Override // com.aimi.android.common.g.a
    public void onAppBackground() {
        com.xunmeng.pinduoduo.address.lbs.c.c.f();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071OL", "0");
    }

    @Override // com.aimi.android.common.g.a
    public void onAppFront() {
        com.xunmeng.pinduoduo.address.lbs.c.c.e();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071P2", "0");
        if (h.H() && i.d().b) {
            try {
                NewBaseApplication.getContext().unregisterReceiver(i.d().c);
            } catch (Exception e) {
                Logger.logI("Pdd.LocationLifeCycleCallback", Log.getStackTraceString(e), "0");
            }
        }
    }

    @Override // com.aimi.android.common.g.a
    public void onAppExit() {
    }

    @Override // com.aimi.android.common.g.a
    public void onAppStart() {
    }
}
