package com.xunmeng.pinduoduo.traffic.monitor;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.traffic.monitor.entity.SpinnerConfigInfo;
import com.xunmeng.pinduoduo.traffic.monitor.entity.TrafficInfo;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class d {
    private Context c;

    public void a(TrafficInfo trafficInfo) {
        if (com.xunmeng.pinduoduo.bridge.a.e() && this.c != null) {
            String json = JSONFormatUtils.toJson(trafficInfo);
            Bundle bundle = new Bundle();
            bundle.putString("business", "TrafficMonitor");
            bundle.putString("key", "TrafficInfo");
            bundle.putString("value", json);
            try {
                com.xunmeng.pinduoduo.sa.e.c.a(this.c, "com.xunmeng.pinduoduo.traffic.monitor.c_0").call(r.a("content://com.xunmeng.hutaojie.bridge"), "business_data", (String) null, bundle);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075rk", "0");
            } catch (Exception e) {
                PLog.logE("TrafficMonitor.TrafficInfoDispatcher", l.s(e), "0");
            }
        }
    }

    public void b(List<SpinnerConfigInfo> list) {
        if (com.xunmeng.pinduoduo.bridge.a.e() && this.c != null) {
            String json = JSONFormatUtils.toJson(list);
            Bundle bundle = new Bundle();
            bundle.putString("business", "TrafficMonitor");
            bundle.putString("key", "TrafficConfig");
            bundle.putString("value", json);
            try {
                com.xunmeng.pinduoduo.sa.e.c.a(this.c, "com.xunmeng.pinduoduo.traffic.monitor.c_0").call(r.a("content://com.xunmeng.hutaojie.bridge"), "business_data", (String) null, bundle);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075rA", "0");
            } catch (Exception e) {
                PLog.logE("TrafficMonitor.TrafficInfoDispatcher", l.s(e), "0");
            }
        }
    }

    public d(Context context) {
        this.c = context;
        b(JSONFormatUtils.fromJson2List(Configuration.getInstance().getConfiguration("traffic_monitor.spinner_config", null), SpinnerConfigInfo.class));
    }
}
