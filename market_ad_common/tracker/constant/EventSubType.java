package com.xunmeng.pinduoduo.market_ad_common.tracker.constant;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public enum EventSubType {
    DataArriveSuccess("1"),
    DataArriveEmpty("2"),
    ImprSuccess("4"),
    ImprFail("5"),
    ResClick("6"),
    Jump("7"),
    PluginSuccess("8"),
    PluginFail("9"),
    ApiTimeout("11"),
    ActionUnknown("12"),
    ImprCostTime("13"),
    CodeExecute("14");
    
    private String value;

    EventSubType(String str) {
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }
}
