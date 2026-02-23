package com.xunmeng.pinduoduo.power_monitor.frame;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PowerFrame {
    @SerializedName("attribution")
    public String attribution;
    @SerializedName("contributions")
    public List<PowerContribution> contributions;

    public String toString() {
        return "PowerFrame{attribution=" + this.attribution + ", contributions=" + JSONFormatUtils.toJson(this.contributions) + "}";
    }

    public PowerFrame(String str, List<PowerContribution> list) {
        this.attribution = str;
        this.contributions = list;
    }
}
