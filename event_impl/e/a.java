package com.xunmeng.pinduoduo.event_impl.e;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.app_default_home.banner.ActivityBannerInfo;
import com.xunmeng.pinduoduo.event.error.ErrorCode;
import com.xunmeng.pinduoduo.event.error.b;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements b {
    @Override // com.xunmeng.pinduoduo.event.error.b
    public void a(int i, Map<String, String> map) {
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073jY\u0005\u0007%d", "0", Integer.valueOf(i), map);
        if (i != 125) {
            if (i != 126) {
                switch (i) {
                    case 100:
                        b(1, map);
                        return;
                    case 101:
                        b(ActivityBannerInfo.CHANNEL_DOUBLE_FLIP, map);
                        return;
                    case 102:
                        b(123, map);
                        return;
                    case 103:
                        b(124, map);
                        return;
                    case ErrorCode.EVENT_TRANSFER_ERROR /* 104 */:
                        b(ErrorCode.EVENT_TRANSFER_ERROR, map);
                        return;
                    default:
                        return;
                }
            } else if (AbTest.instance().isFlowControl("stat_value_encoded_5750", false)) {
                b(ErrorCode.EVENT_DATA_ENCODED, map);
                return;
            } else {
                return;
            }
        }
        b(ErrorCode.EVENT_NETWORK_NO_CALLBACK, map);
    }

    public static void b(int i, Map<String, String> map) {
        ITracker.error().c(NewBaseApplication.b).e(30115).d(i).g(map).l();
    }
}
