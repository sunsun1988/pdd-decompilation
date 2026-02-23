package com.xunmeng.pinduoduo.comment.model;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    @SerializedName("review_reward_camera_vo")
    private a d;
    @SerializedName("reward_tips_info")
    private d e;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName("album_tips_text")

        /* renamed from: a  reason: collision with root package name */
        public String f13660a;
        @SerializedName("album_tips_icon_url")
        public String b;
        @SerializedName("album_tips_bg")
        public String c;
        @SerializedName("tips_text")
        public String d;
        @SerializedName("tips_icon_url")
        public String e;
        @SerializedName("tips_icon_bg")
        public String f;
        @SerializedName("reward_style")
        public int g;
        @SerializedName("tips_position")
        private int i;

        public int h() {
            int i = this.i;
            if (i == 0 || i != 1) {
                return 0;
            }
            return 1;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b {
        @SerializedName("type")

        /* renamed from: a  reason: collision with root package name */
        public int f13661a;
        @SerializedName("picture")
        public C0587c b;
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
        public e c;
        @SerializedName("avatars")
        private List<String> d;
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.comment.model.c$c  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0587c {
        @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)

        /* renamed from: a  reason: collision with root package name */
        public String f13662a;
        @SerializedName("width")
        public int b;
        @SerializedName("height")
        public int c;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class d {
        @SerializedName("tips")

        /* renamed from: a  reason: collision with root package name */
        public List<b> f13663a;
        @SerializedName("style")
        public int b;
        @SerializedName("bg_color")
        public String c;
        @SerializedName("position")
        public int d;
        @SerializedName("reward_style")
        public int e;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class e {
        @SerializedName(LiveChatRichSpan.CONTENT_TYPE_CONTENT)

        /* renamed from: a  reason: collision with root package name */
        public String f13664a;
        @SerializedName("color")
        public String b;
        @SerializedName("size")
        public int c;
    }

    public a a() {
        if (this.d == null) {
            this.d = new a();
        }
        return this.d;
    }

    public int b() {
        a aVar = this.d;
        if (aVar != null) {
            return aVar.g;
        }
        d dVar = this.e;
        if (dVar != null) {
            return dVar.e;
        }
        return -1;
    }

    public d c() {
        d dVar;
        if (AbTest.instance().isFlowControl("ab_comment_camera_track_reward_tips_model_65300", true) && (dVar = this.e) != null) {
            com.xunmeng.pinduoduo.comment_base.a.z(dVar.toString());
        }
        return this.e;
    }
}
