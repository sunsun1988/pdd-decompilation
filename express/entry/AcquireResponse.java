package com.xunmeng.pinduoduo.express.entry;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class AcquireResponse {
    @SerializedName("result")
    public AcquireInfo acquire;
    @SerializedName(Consts.ERRPR_CODE)
    private String errorCode;
    @SerializedName(Consts.ERROR_MSG)
    private String errorMsg;
    @SerializedName("success")
    private boolean success;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class AcquireInfo {
        @SerializedName("acquire_status")
        public int acquireStatus;
        @SerializedName("display")
        public String displayMsg;
        @SerializedName("verification_code")
        public String verificationCode;
    }
}
