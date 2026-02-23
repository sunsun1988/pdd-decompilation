package com.xunmeng.pinduoduo.sku_checkout.entity.a;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.sku_service.entity.DisplayItem;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    @SerializedName("tip_list")

    /* renamed from: a  reason: collision with root package name */
    public List<DisplayItem> f21623a;
    @SerializedName("button_list")
    public List<C0877a> b;
    @SerializedName("not_display_channel_list")
    public List<String> c;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.sku_checkout.entity.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0877a {
        @SerializedName("button_text")

        /* renamed from: a  reason: collision with root package name */
        public String f21624a;
        @SerializedName("button_action")
        public b b;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {
        @SerializedName("type")

        /* renamed from: a  reason: collision with root package name */
        public int f21625a;
    }
}
