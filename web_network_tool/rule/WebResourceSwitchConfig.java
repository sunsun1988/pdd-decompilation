package com.xunmeng.pinduoduo.web_network_tool.rule;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class WebResourceSwitchConfig {
    @SerializedName("all_failed_count")
    public int allFailedCount;
    @SerializedName("enable_auto_refresh")
    public boolean enableAutoRefresh;
    @SerializedName("enable_auto_refresh_v2")
    public boolean enableAutoRefreshV2;
    @SerializedName("enable_intercept_resource")
    public boolean enableInterceptResource;
    @SerializedName("enable_intercept_resource_v2")
    public boolean enableInterceptResourceV2;
    @SerializedName("enable_record_host")
    public boolean enableRecordHost;
    @SerializedName("enable_record_host_v2")
    public boolean enableRecordHostV2;
    @SerializedName("err_msg")
    public List<String> errorMsg;
    @SerializedName("failed_count")
    public int failedCount;
    @SerializedName("failed_rate")
    public float failedRate;
    @SerializedName("page_finished_timeout")
    public long pageFinishedTimeout;
}
