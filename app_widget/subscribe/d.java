package com.xunmeng.pinduoduo.app_widget.subscribe;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    @SerializedName("widget_action_list")
    private List<a> b;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {
        @SerializedName("widget_id")

        /* renamed from: a  reason: collision with root package name */
        public String f8068a;
        @SerializedName("operate_type")
        public String b;
        @SerializedName("track_info")
        public JsonObject c;
    }

    public List<a> a() {
        return this.b;
    }
}
