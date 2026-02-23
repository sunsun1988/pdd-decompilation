package com.xunmeng.pinduoduo.command_center.internal;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CommonResp implements Serializable {
    public static com.android.efix.a efixTag;
    @SerializedName(Consts.ERRPR_CODE)
    public int errorCode;
    @SerializedName(Consts.ERROR_MSG)
    public String errorMessage;
    @SerializedName("result")
    public String result;
}
