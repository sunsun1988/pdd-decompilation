package com.xunmeng.pinduoduo.wallet.common.network;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class m {
    @SerializedName("success")

    /* renamed from: a  reason: collision with root package name */
    public boolean f25583a;
    @SerializedName(Consts.ERRPR_CODE)
    public int b;
    @SerializedName(Consts.ERROR_MSG)
    public String c;
    @SerializedName("result")
    public String d;
    @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION)
    public JsonElement e;
}
