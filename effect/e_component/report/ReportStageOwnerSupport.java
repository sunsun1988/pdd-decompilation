package com.xunmeng.pinduoduo.effect.e_component.report;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ReportStageOwnerSupport implements ReportStageOwner {
    private final ReportStage b;
    private final ReportStageOwner c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <K, V> Map<K, V> a(Map<K, V> map, Map<K, V> map2) {
        if (map == null && map2 == null) {
            return Collections.emptyMap();
        }
        if (map == null) {
            return map2;
        }
        if (map2 == null) {
            return map;
        }
        if (map.isEmpty()) {
            return map2;
        }
        if (map2.isEmpty()) {
            return map;
        }
        HashMap hashMap = new HashMap();
        hashMap.putAll(map);
        hashMap.putAll(map2);
        return Collections.unmodifiableMap(hashMap);
    }

    @Override // com.xunmeng.pinduoduo.effect.e_component.report.ReportStageOwner
    public Map<String, Float> getReportOwnerFloats() {
        Map<String, Float> reportOwnerFloats;
        Map<String, Float> reportFloats = this.b.getReportFloats();
        ReportStageOwner reportStageOwner = this.c;
        if (reportStageOwner == null) {
            reportOwnerFloats = null;
        } else {
            reportOwnerFloats = reportStageOwner.getReportOwnerFloats();
        }
        return a(reportFloats, reportOwnerFloats);
    }

    @Override // com.xunmeng.pinduoduo.effect.e_component.report.ReportStageOwner
    public Map<String, String> getReportOwnerStrings() {
        Map<String, String> reportOwnerStrings;
        Map<String, String> reportStrings = this.b.getReportStrings();
        ReportStageOwner reportStageOwner = this.c;
        if (reportStageOwner == null) {
            reportOwnerStrings = null;
        } else {
            reportOwnerStrings = reportStageOwner.getReportOwnerStrings();
        }
        return a(reportStrings, reportOwnerStrings);
    }

    @Override // com.xunmeng.pinduoduo.effect.e_component.report.ReportStageOwner
    public Map<String, String> getReportOwnerTags() {
        Map<String, String> reportOwnerTags;
        Map<String, String> reportTags = this.b.getReportTags();
        ReportStageOwner reportStageOwner = this.c;
        if (reportStageOwner == null) {
            reportOwnerTags = null;
        } else {
            reportOwnerTags = reportStageOwner.getReportOwnerTags();
        }
        return a(reportTags, reportOwnerTags);
    }

    public ReportStageOwnerSupport(ReportStage reportStage, ReportStageOwner reportStageOwner) {
        this.b = reportStage;
        this.c = reportStageOwner;
    }
}
