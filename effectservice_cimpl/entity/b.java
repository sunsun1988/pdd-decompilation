package com.xunmeng.pinduoduo.effectservice_cimpl.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b<T> {
    @SerializedName(Consts.ERRPR_CODE)
    public long errorCode;
    @SerializedName(Consts.ERROR_MSG)
    public String errorMsg;
    @SerializedName("result")
    public T result;
    @SerializedName("success")
    public boolean success;
}
