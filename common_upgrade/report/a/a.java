package com.xunmeng.pinduoduo.common_upgrade.report.a;

import android.content.Context;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.common_upgrade.report.PatchReportAction;
import com.xunmeng.pinduoduo.common_upgrade.report.a.b;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a extends b {
    private final String k;
    private final boolean l;
    private final Map<PatchReportAction, Long> m;

    private long n(PatchReportAction patchReportAction) {
        Long l = (Long) l.h(this.m, patchReportAction);
        if (l != null) {
            return p.c(l);
        }
        return 0L;
    }

    private void o(PatchReportAction patchReportAction, long j, Map<String, String> map) {
        if (!this.l) {
            return;
        }
        String h = h(patchReportAction);
        Map<String, String> q = q(j);
        PatchReportAction patchReportAction2 = PatchReportAction.LoadOk;
        String str = com.pushsdk.a.d;
        if (patchReportAction2 != patchReportAction && PatchReportAction.LoadFail != patchReportAction) {
            if (PatchReportAction.LoadStart == patchReportAction) {
                if (map != null) {
                    str = (String) l.h(map, "patch_load_start_time");
                }
                l.I(q, "biz_event_time", str);
            } else {
                l.I(q, "biz_event_time", String.valueOf(n(patchReportAction)));
            }
        } else {
            if (map != null) {
                str = (String) l.h(map, "patch_load_end_time");
            }
            l.I(q, "biz_event_time", str);
        }
        l.I(q, "is_full", "true");
        l.I(q, "is_degrade", "false");
        l.I(q, "event", h);
        l.I(q, "transaction_id", String.valueOf(this.f.e()));
        j(q);
        i(q);
    }

    private void p(long j) {
        if (this.l && this.g != null) {
            this.e = this.g.b();
            Map<String, String> q = q(j);
            this.f.f(this.g.a());
            l.I(q, "event", "perceive_version");
            l.I(q, "transaction_id", String.valueOf(this.g.a()));
            l.I(q, "resource_version", String.valueOf(this.e));
            l.I(q, "biz_event_time", String.valueOf(this.g.a()));
            j(q);
            i(q);
        }
    }

    private Map<String, String> q(long j) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "resource_type", "hotpatch");
        l.I(hashMap, "data_version", "0.0.1");
        l.I(hashMap, "resource_id", "0");
        l.I(hashMap, "resource_version", String.valueOf(j));
        return hashMap;
    }

    public void a(PatchReportAction patchReportAction, long j, Map<String, String> map) {
        if (PatchReportAction.LoadOk != patchReportAction && PatchReportAction.LoadFail != patchReportAction) {
            if (!this.m.containsKey(patchReportAction)) {
                l.I(this.m, patchReportAction, Long.valueOf(System.currentTimeMillis()));
            }
            if (PatchReportAction.DownloadBegin == patchReportAction) {
                p(j);
                return;
            } else if (PatchReportAction.DownloadFail != patchReportAction && patchReportAction != PatchReportAction.DownloadOk) {
                if (PatchReportAction.InstallOk == patchReportAction || PatchReportAction.InstallFail == patchReportAction) {
                    o(PatchReportAction.InstallBegin, j, map);
                    o(patchReportAction, j, map);
                    this.m.clear();
                    return;
                }
                return;
            } else {
                o(PatchReportAction.DownloadBegin, j, map);
                o(patchReportAction, j, map);
                return;
            }
        }
        o(PatchReportAction.LoadStart, j, map);
        o(patchReportAction, j, map);
    }

    public void b(long j) {
        if (!this.l) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (DateUtil.isSameDay(this.f.c(), currentTimeMillis)) {
            return;
        }
        Map<String, String> q = q(j);
        l.I(q, "biz_event_time", String.valueOf(System.currentTimeMillis()));
        l.I(q, "resource_version", String.valueOf(j));
        l.I(q, "event", "report_version");
        this.f.d(currentTimeMillis);
        j(q);
        i(q);
    }

    public void c(long j) {
        this.g = new b.a(System.currentTimeMillis(), j);
    }

    public a(Context context) {
        super(context);
        this.k = "Volantis.CommonAnalyzePatchReporter";
        this.l = AbTest.instance().isFlowControl("ab_volantis_report_patch_flow_48500", false);
        this.m = new HashMap();
    }

    @Override // com.xunmeng.pinduoduo.common_upgrade.report.a.b
    public String d() {
        return "Volantis.CommonAnalyzePatchReporter";
    }
}
