package com.xunmeng.pinduoduo.express.entry;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class TimeForecast {
    @SerializedName("time_forecast_desc")
    private String timeForecastDesc;
    @SerializedName("time_forecast_type")
    private int timeForecastType;
    @SerializedName("trace_status_desc")
    private String traceStatusDesc;

    public String getTimeForecastDesc() {
        return StringUtil.getNonNullString(this.timeForecastDesc);
    }

    public String getTraceStatusDesc() {
        return StringUtil.getNonNullString(this.traceStatusDesc);
    }

    public String getTypeTimeForecastDesc() {
        int i = this.timeForecastType;
        if (i != 0 && i != 1) {
            return com.pushsdk.a.d;
        }
        return getTimeForecastDesc();
    }
}
