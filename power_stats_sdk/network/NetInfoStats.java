package com.xunmeng.pinduoduo.power_stats_sdk.network;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.net_logger.Entity.NetStatus;
import com.xunmeng.pinduoduo.net_logger.Entity.b;
import com.xunmeng.pinduoduo.net_logger.f;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class NetInfoStats {
    public static final int NET_TYPE_MOBILE = 2;
    public static final int NET_TYPE_NONE = 0;
    public static final int NET_TYPE_WIFI = 1;

    public static Map<String, ProcNetInfo> getAllNetInfo() {
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, b> entry : f.c().z().entrySet()) {
            l.I(hashMap, entry.getKey(), new ProcNetInfo(entry.getValue()));
        }
        return hashMap;
    }

    public static Map<String, Long> getAllReqDensity() {
        HashMap hashMap = new HashMap();
        Map<String, Long> D = f.c().D();
        if (D != null) {
            return D;
        }
        return hashMap;
    }

    public static int getCurrentNetType() {
        return a.a(f.A());
    }

    public static int getInfoStatus() {
        return f.A().ordinal();
    }

    public static String getNetType(int i) {
        return a.b(i);
    }

    public static long getProcReqDensity(String str) {
        return f.c().C(str);
    }

    public static boolean isWifi() {
        if (f.A() == NetStatus.WIFI) {
            return true;
        }
        return false;
    }
}
