package com.xunmeng.pinduoduo.market_ad_common.network;

import android.app.PddActivityThread;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static String a() {
        return DeviceUtil.getUUID(PddActivityThread.getApplication());
    }
}
