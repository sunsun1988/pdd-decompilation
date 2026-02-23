package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i {
    @SerializedName("button_text")

    /* renamed from: a  reason: collision with root package name */
    public String f15809a;
    @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION)
    public String b;
    @SerializedName("action_param")
    public JsonElement c;
    @SerializedName("end_time")
    public long d;
    @SerializedName("_track_dict")
    private h f;
    @SerializedName("track_dict")
    private h g;
    @SerializedName("contents")
    private List<l> h;

    public List<l> e() {
        return this.h;
    }
}
