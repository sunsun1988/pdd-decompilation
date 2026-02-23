package com.xunmeng.pinduoduo.apm.init.a;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pdd_av_foundation.pdd_live_push.config.VideoResolutionLevel;
import com.xunmeng.pinduoduo.apm.common.utils.g;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    @SerializedName("message_block_time_threshold")
    private int f = VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS;
    @SerializedName("anr_backtrack_time")
    private int g = 10000;
    @SerializedName("freeze_backtrack_time")
    private int h = 10000;
    @SerializedName("anr_freeze_time_threshold")
    private int i = 5000;

    public static b a(b bVar) {
        try {
            b bVar2 = (b) g.d(Configuration.getInstance().getConfiguration("apm.looper_msg_log_parse_config", com.pushsdk.a.d), b.class);
            if (bVar2 != null) {
                return bVar2;
            }
            return bVar;
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.j("Papm.LooperMonitor.MsgLogParseConfig", "get MsgLogParseConfig error:", th);
            return null;
        }
    }

    public int b() {
        return this.f;
    }

    public int c() {
        return this.g;
    }

    public int d() {
        return this.h;
    }

    public int e() {
        return this.i;
    }
}
