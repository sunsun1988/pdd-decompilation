package com.xunmeng.pinduoduo.traffic.monitor;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.traffic.monitor.entity.AbnormalConfigInfo;
import com.xunmeng.pinduoduo.traffic.monitor.report.BaseTrafficAbnormal;
import com.xunmeng.pinduoduo.util.ac;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    private com.xunmeng.pinduoduo.mmkv.a f = com.xunmeng.pinduoduo.ag.a.d("traffic_monitor_abnormal_report", false, "Network");
    private Map<String, Long> d = new HashMap();
    private Map<String, Long> e = new HashMap();
    private Map<String, Integer> g = new HashMap();

    public void a(BaseTrafficAbnormal baseTrafficAbnormal) {
        Long l;
        Long l2 = null;
        if (!ac.c(this.d)) {
            l = (Long) l.h(this.d, baseTrafficAbnormal.l());
        } else {
            l = null;
        }
        if (!ac.c(this.e)) {
            l2 = (Long) l.h(this.e, baseTrafficAbnormal.l());
        }
        if (l != null && l2 != null) {
            if (System.currentTimeMillis() - p.c(l) < p.c(l2)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075rt\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d", "0", Long.valueOf(System.currentTimeMillis()), l, l2);
                return;
            }
            HashMap hashMap = new HashMap();
            l.I(hashMap, "NetworkType", baseTrafficAbnormal.m());
            l.I(hashMap, "Foreground/Background", baseTrafficAbnormal.n());
            l.I(hashMap, "MonitorTimeMillis", String.valueOf(baseTrafficAbnormal.f25093a));
            l.I(hashMap, "TrafficThresholdKB", String.valueOf(baseTrafficAbnormal.b));
            l.I(hashMap, "ReportIntervalMillis", String.valueOf(l.h(this.e, baseTrafficAbnormal.l())));
            l.I(hashMap, "ActualTrafficKB", String.valueOf(baseTrafficAbnormal.f));
            l.I(hashMap, "Type", "Timer");
            Map<String, String> b = b();
            hashMap.putAll(b);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075s7\u0005\u0007%s", "0", String.valueOf(hashMap));
            String l3 = baseTrafficAbnormal.l();
            ITracker.error().e(30369).d(baseTrafficAbnormal.o()).f(l3).g(hashMap).l();
            HashMap hashMap2 = new HashMap(1);
            l.I(hashMap2, "Type", l3);
            HashMap hashMap3 = new HashMap(1);
            l.I(hashMap3, "ActualTrafficKB", baseTrafficAbnormal.f);
            ITracker.cmtKV().E(10575L, hashMap2, new HashMap(), hashMap3);
            baseTrafficAbnormal.p();
            l.I(this.d, baseTrafficAbnormal.l(), Long.valueOf(System.currentTimeMillis()));
            this.f.putLong(baseTrafficAbnormal.l() + "LastReportTime", System.currentTimeMillis());
            Map<String, Integer> map = this.g;
            if (map != null) {
                Integer num = (Integer) l.h(map, l3);
                if (num == null) {
                    l.I(this.g, l3, 1);
                    return;
                }
                Integer valueOf = Integer.valueOf(p.b(num) + 1);
                l.I(this.g, l3, valueOf);
                if (p.b(valueOf) >= 6) {
                    HashMap hashMap4 = new HashMap();
                    l.I(hashMap4, "ProcessReportCount", String.valueOf(valueOf));
                    l.I(hashMap4, "NetworkType", baseTrafficAbnormal.m());
                    l.I(hashMap4, "Foreground/Background", baseTrafficAbnormal.n());
                    l.I(hashMap4, "Type", "Process");
                    hashMap4.putAll(b);
                    ITracker.error().e(30369).d(60000).f(l3).g(hashMap4).l();
                    l.I(this.g, l3, 0);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075sO\u0005\u0007%s", "0", String.valueOf(hashMap4));
                }
            }
        }
    }

    public Map<String, String> b() {
        String str;
        String str2;
        String str3;
        String str4;
        HashMap hashMap = new HashMap();
        try {
            PageStack p = com.xunmeng.pinduoduo.api_router.a.a.a().p();
            String str5 = com.pushsdk.a.d;
            if (p != null) {
                str = p.page_url;
                str2 = p.getPageSn();
                str3 = p.getPageType();
                str4 = p.page_url;
                if (TextUtils.isEmpty(str) || str.equalsIgnoreCase("unknow")) {
                    str = p.getActivityName();
                    str4 = p.getActivityName();
                }
            } else {
                str = com.pushsdk.a.d;
                str2 = str;
                str3 = str2;
                str4 = str3;
            }
            if (str != null) {
                str5 = str;
            }
            if (str5.contains("?")) {
                str5 = str5.substring(0, str5.indexOf("?"));
            }
            if (str5.contains("/") && !str5.endsWith("/")) {
                str5 = str5.substring(str5.lastIndexOf("/") + 1);
            }
            hashMap.put("last_page_url", str5);
            hashMap.put("last_page_url_with_params", str4);
            hashMap.put("last_page_sn", str2);
            hashMap.put("last_page_type", str3);
            PageStack r = com.xunmeng.pinduoduo.api_router.a.a.a().r();
            if (r != null) {
                hashMap.put("refer_page_sn", r.getPageSn());
            }
        } catch (Throwable th) {
            Logger.i(" TrafficMonitor.AbnormalReportManager", "currentPageInfo throw throwable.", th);
        }
        return hashMap;
    }

    public void c(List<AbnormalConfigInfo> list) {
        if (list == null) {
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            AbnormalConfigInfo abnormalConfigInfo = (AbnormalConfigInfo) V.next();
            l.I(this.e, abnormalConfigInfo.getAbnormalName(), abnormalConfigInfo.getReportInterval());
        }
        PLog.logI(" TrafficMonitor.AbnormalReportManager", String.valueOf(this.e), "0");
    }

    public b(List<AbnormalConfigInfo> list) {
        Iterator V = l.V(list);
        while (V.hasNext()) {
            AbnormalConfigInfo abnormalConfigInfo = (AbnormalConfigInfo) V.next();
            String abnormalName = abnormalConfigInfo.getAbnormalName();
            if (!TextUtils.isEmpty(abnormalName)) {
                StringBuilder sb = new StringBuilder();
                sb.append(abnormalName);
                sb.append(" last report time：");
                com.xunmeng.pinduoduo.mmkv.a aVar = this.f;
                sb.append(aVar.getLong(abnormalName + "LastReportTime", 0L));
                PLog.logI(" TrafficMonitor.AbnormalReportManager", sb.toString(), "0");
                Map<String, Long> map = this.d;
                com.xunmeng.pinduoduo.mmkv.a aVar2 = this.f;
                l.I(map, abnormalName, Long.valueOf(aVar2.getLong(abnormalName + "LastReportTime", 0L)));
                l.I(this.e, abnormalName, abnormalConfigInfo.getReportInterval());
            }
        }
    }
}
