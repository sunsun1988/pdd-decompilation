package com.xunmeng.pinduoduo.mall.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ah {
    @SerializedName("success")

    /* renamed from: a  reason: collision with root package name */
    public Boolean f17562a;
    @SerializedName(Consts.ERRPR_CODE)
    public String b;
    @SerializedName("redirect_url")
    public String c;
    @SerializedName("result")
    private MallCombinationInfo e;

    public MallCombinationInfo d() {
        return this.e;
    }
}
