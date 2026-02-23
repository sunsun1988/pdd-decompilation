package com.xunmeng.pinduoduo.comment_base.extension;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    @SerializedName("tips")

    /* renamed from: a  reason: collision with root package name */
    public List<a> f13779a;
    @SerializedName("style")
    public int b;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName("type")

        /* renamed from: a  reason: collision with root package name */
        public int f13780a;
        @SerializedName("picture")
        public b b;
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
        public c c;
        @SerializedName("avatars")
        public List<String> d;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b {
        @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)

        /* renamed from: a  reason: collision with root package name */
        public String f13781a;
        @SerializedName("width")
        public int b;
        @SerializedName("height")
        public int c;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class c {
        @SerializedName(LiveChatRichSpan.CONTENT_TYPE_CONTENT)

        /* renamed from: a  reason: collision with root package name */
        public String f13782a;
        @SerializedName("color")
        public String b;
        @SerializedName("size")
        public int c;
    }
}
