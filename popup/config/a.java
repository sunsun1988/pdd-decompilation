package com.xunmeng.pinduoduo.popup.config;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    @SerializedName("max_value_length")
    private int c = 1024;
    @SerializedName("max_get_cost_time")
    private int d = CommandConfig.VIDEO_DUMP;

    public int a() {
        return this.c;
    }

    public int b() {
        return this.d;
    }
}
