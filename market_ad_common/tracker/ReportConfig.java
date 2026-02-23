package com.xunmeng.pinduoduo.market_ad_common.tracker;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.market_ad_common.tracker.constant.EventSubType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ReportConfig {
    @SerializedName("a_unreport")
    private List<String> aUnReportReasons;
    @SerializedName("b_unreport")
    private List<String> bUnReportReasons;
    @SerializedName("sample_config")
    private Map<String, Integer> sampleConfig;

    public static ReportConfig defaultConfig() {
        ReportConfig reportConfig = new ReportConfig();
        ArrayList arrayList = new ArrayList();
        arrayList.add("1000");
        arrayList.add("1001");
        arrayList.add("1018");
        reportConfig.setBUnReportReasons(arrayList);
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, EventSubType.ImprFail.getValue(), 20);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, EventSubType.DataArriveSuccess.getValue(), 50);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, EventSubType.DataArriveEmpty.getValue(), 50);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, EventSubType.ApiTimeout.getValue(), 50);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, EventSubType.ImprCostTime.getValue(), 10);
        reportConfig.setSampleConfig(hashMap);
        return reportConfig;
    }

    public List<String> getAUnReportReasons() {
        List<String> list = this.aUnReportReasons;
        if (list == null) {
            return new ArrayList(0);
        }
        return list;
    }

    public List<String> getBUnReportReasons() {
        List<String> list = this.bUnReportReasons;
        if (list == null) {
            return new ArrayList(0);
        }
        return list;
    }

    public Map<String, Integer> getSampleConfig() {
        Map<String, Integer> map = this.sampleConfig;
        if (map == null) {
            return new HashMap();
        }
        return map;
    }

    public void setAUnReportReasons(List<String> list) {
        this.aUnReportReasons = list;
    }

    public void setBUnReportReasons(List<String> list) {
        this.bUnReportReasons = list;
    }

    public void setSampleConfig(Map<String, Integer> map) {
        this.sampleConfig = map;
    }
}
