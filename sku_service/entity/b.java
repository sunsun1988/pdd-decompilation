package com.xunmeng.pinduoduo.sku_service.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    @SerializedName("section_id")

    /* renamed from: a  reason: collision with root package name */
    public String f21743a;
    @SerializedName("template")
    public a b;
    @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA)
    public JsonElement c;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName(LiveChatRichSpan.CONTENT_TYPE_CONTENT)

        /* renamed from: a  reason: collision with root package name */
        public String f21744a;
        @SerializedName("hash")
        public String b;
    }
}
