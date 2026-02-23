package com.xunmeng.pinduoduo.power_stats_sdk.network;

import com.xunmeng.pinduoduo.net_logger.Entity.NetStatus;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static String b(int i) {
        if (i == 2) {
            return "mobile";
        }
        if (i == 1) {
            return "wifi";
        }
        return "none";
    }

    public static int a(NetStatus netStatus) {
        if (netStatus == NetStatus.MOBILE) {
            return 2;
        }
        if (netStatus == NetStatus.WIFI) {
            return 1;
        }
        return 0;
    }
}
