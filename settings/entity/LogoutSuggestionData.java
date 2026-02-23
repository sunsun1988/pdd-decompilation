package com.xunmeng.pinduoduo.settings.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.commonutil.b;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class LogoutSuggestionData {
    @SerializedName(LiveChatRichSpan.CONTENT_TYPE_CONTENT)
    private String content;
    @SerializedName("left_choice")
    private a leftChoice;
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
    private String logoutSuggestionUrl;
    @SerializedName("page_el_sn")
    private String page_el_sn;
    @SerializedName("pop_up_link")
    private String popUpLink;
    @SerializedName("right_choice")
    private a rightChoice;
    @SerializedName("style")
    private int style;
    @SerializedName("title")
    private String title;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class a {
        @SerializedName(LiveChatRichSpan.CONTENT_TYPE_CONTENT)
        private String e;
        @SerializedName("page_el_sn")
        private String f;
        @SerializedName("link_url")
        private String g;

        public a() {
        }

        public String b() {
            if (this.e == null) {
                this.e = com.pushsdk.a.d;
            }
            return this.e;
        }

        public int c() {
            return b.e(this.f, 0);
        }

        public String d() {
            if (this.g == null) {
                this.g = com.pushsdk.a.d;
            }
            return this.g;
        }
    }

    public String getContent() {
        if (this.content == null) {
            this.content = com.pushsdk.a.d;
        }
        return this.content;
    }

    public a getLeftChoice() {
        if (this.leftChoice == null) {
            this.leftChoice = new a();
        }
        return this.leftChoice;
    }

    public String getLogoutSuggestionUrl() {
        if (this.logoutSuggestionUrl == null) {
            this.logoutSuggestionUrl = com.pushsdk.a.d;
        }
        return this.logoutSuggestionUrl;
    }

    public int getPageElSn() {
        return b.e(this.page_el_sn, 0);
    }

    public String getPopUpLink() {
        if (this.popUpLink == null) {
            this.popUpLink = com.pushsdk.a.d;
        }
        return this.popUpLink;
    }

    public a getRightChoice() {
        if (this.rightChoice == null) {
            this.rightChoice = new a();
        }
        return this.rightChoice;
    }

    public String getTitle() {
        if (this.title == null) {
            this.title = com.pushsdk.a.d;
        }
        return this.title;
    }

    public int getStyle() {
        return this.style;
    }
}
