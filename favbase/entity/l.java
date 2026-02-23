package com.xunmeng.pinduoduo.favbase.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class l {
    @SerializedName("disable")

    /* renamed from: a  reason: collision with root package name */
    public boolean f15071a;
    @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA)
    public a b;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName("contents")

        /* renamed from: a  reason: collision with root package name */
        public List<f> f15072a;
        @SerializedName("link_url")
        public String b;
        @SerializedName("countdown_seconds")
        public int c;
    }
}
