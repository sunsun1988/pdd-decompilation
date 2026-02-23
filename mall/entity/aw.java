package com.xunmeng.pinduoduo.mall.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class aw {
    @SerializedName("old_mall_tag")

    /* renamed from: a  reason: collision with root package name */
    public String f17576a;
    @SerializedName("mall_operate_data_list")
    public List<d> b;
    @SerializedName("mall_head_base_cell_info_list")
    public JsonElement c;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName(PayChannel.IconContentVO.TYPE_ICON)

        /* renamed from: a  reason: collision with root package name */
        public String f17577a;
        @SerializedName("bg_image")
        public String b;
        @SerializedName("brand_name")
        public String c;
        @SerializedName("authoriz_type")
        public String d;
        @SerializedName("service_tag_list")
        public List<String> e;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {
        @SerializedName("avatars")

        /* renamed from: a  reason: collision with root package name */
        public List<String> f17578a;
        @SerializedName("nick_name")
        public String b;
        @SerializedName("desc")
        public String c;
        @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION)
        public String d;
        @SerializedName("action_params")
        public c e;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class c {
        @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)

        /* renamed from: a  reason: collision with root package name */
        public String f17579a;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class d {
        @SerializedName("tag_type")

        /* renamed from: a  reason: collision with root package name */
        public int f17580a;
        @SerializedName("tag_value")
        public String b;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class e {
        @SerializedName("title")

        /* renamed from: a  reason: collision with root package name */
        public String f17581a;
        @SerializedName("service_tag_list")
        public List<String> b;
    }
}
