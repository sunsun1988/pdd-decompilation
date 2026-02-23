package com.xunmeng.pinduoduo.order.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class q {
    @SerializedName("review_top_info")

    /* renamed from: a  reason: collision with root package name */
    public d f18775a;
    @SerializedName("msg_info")
    public b b;
    @SerializedName("hint_info")
    public a c;
    public transient boolean d;
    @SerializedName("reward_info")
    public JsonElement e;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName("type")

        /* renamed from: a  reason: collision with root package name */
        public int f18776a;
        @SerializedName("click_type")
        public int b;
        @SerializedName("link_url")
        public String c;
        @SerializedName("back_color")
        public String d;
        @SerializedName("picture")
        public c e;
        @SerializedName("view_list")
        public List<f> f;
        @SerializedName("ext_info")
        public Map<String, String> g;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {
        @SerializedName("unread_msg_num")

        /* renamed from: a  reason: collision with root package name */
        public int f18777a;
        @SerializedName("unread_msg_num_text")
        public String b;
        @SerializedName("link_url")
        public String c;
        @SerializedName("red_dot_type")
        public String d;
        @SerializedName("msg_hint_text")
        public String e;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class c {
        @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)

        /* renamed from: a  reason: collision with root package name */
        public String f18778a;
        @SerializedName("width")
        public int b;
        @SerializedName("height")
        public int c;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class d {
        @SerializedName("user_info")

        /* renamed from: a  reason: collision with root package name */
        public e f18779a;
        @SerializedName("statistics_list")
        public List<Object> b;
        @SerializedName("expert_tag_url")
        public String c;
        @SerializedName("link_url")
        public String d;
        @SerializedName("lego_template")
        public h e;
        @SerializedName("enable_simplify_review_tab")
        public boolean f;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class e {
        @SerializedName("avatar")

        /* renamed from: a  reason: collision with root package name */
        public String f18780a;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class f {
        @SerializedName("color")

        /* renamed from: a  reason: collision with root package name */
        public String f18781a;
        @SerializedName(LiveChatRichSpan.CONTENT_TYPE_CONTENT)
        public String b;
        @SerializedName("size")
        public int c;
    }
}
