package com.xunmeng.pinduoduo.traffic.monitor.report;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends BaseTrafficAbnormal {
    public final String u;
    public final String v;
    public final String w;

    public a(long j, long j2, long j3, com.xunmeng.pinduoduo.traffic.monitor.b bVar) {
        super(j, j2, j3, bVar);
        this.u = "BackgroundMobileAbnormal";
        this.v = "Mobile";
        this.w = "Background";
    }

    @Override // com.xunmeng.pinduoduo.traffic.monitor.report.BaseTrafficAbnormal
    public String j() {
        return "BMTrafficTimeList";
    }

    @Override // com.xunmeng.pinduoduo.traffic.monitor.report.BaseTrafficAbnormal
    public String k() {
        return "TrafficMonitor.BackgroundMobileAbnormal";
    }

    @Override // com.xunmeng.pinduoduo.traffic.monitor.report.BaseTrafficAbnormal
    public String l() {
        return "BackgroundMobileAbnormal";
    }

    @Override // com.xunmeng.pinduoduo.traffic.monitor.report.BaseTrafficAbnormal
    public String m() {
        return "Mobile";
    }

    @Override // com.xunmeng.pinduoduo.traffic.monitor.report.BaseTrafficAbnormal
    public String n() {
        return "Background";
    }

    @Override // com.xunmeng.pinduoduo.traffic.monitor.report.BaseTrafficAbnormal
    public int o() {
        return 60002;
    }
}
