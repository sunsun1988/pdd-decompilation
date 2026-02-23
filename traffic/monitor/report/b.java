package com.xunmeng.pinduoduo.traffic.monitor.report;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b extends BaseTrafficAbnormal {
    public final String u;
    public final String v;
    public final String w;

    public b(long j, long j2, long j3, com.xunmeng.pinduoduo.traffic.monitor.b bVar) {
        super(j, j2, j3, bVar);
        this.u = "BackgroundWifiAbnormal";
        this.v = "Wifi";
        this.w = "Background";
    }

    @Override // com.xunmeng.pinduoduo.traffic.monitor.report.BaseTrafficAbnormal
    public String j() {
        return "BWTrafficTimeList";
    }

    @Override // com.xunmeng.pinduoduo.traffic.monitor.report.BaseTrafficAbnormal
    public String k() {
        return "TrafficMonitor.BackgroundWifiAbnormal";
    }

    @Override // com.xunmeng.pinduoduo.traffic.monitor.report.BaseTrafficAbnormal
    public String l() {
        return "BackgroundWifiAbnormal";
    }

    @Override // com.xunmeng.pinduoduo.traffic.monitor.report.BaseTrafficAbnormal
    public String m() {
        return "Wifi";
    }

    @Override // com.xunmeng.pinduoduo.traffic.monitor.report.BaseTrafficAbnormal
    public String n() {
        return "Background";
    }

    @Override // com.xunmeng.pinduoduo.traffic.monitor.report.BaseTrafficAbnormal
    public int o() {
        return 60003;
    }
}
