package com.xunmeng.pinduoduo.personal_center.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.util.r;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class IntroInfo {
    @SerializedName("pxq_entrance")
    public a entrances;
    @SerializedName("height")
    private int height;
    @SerializedName("image_url")
    private String imageUrl;
    @SerializedName("link_url")
    private String linkUrl;
    @SerializedName("page_el_sn")
    private String pageElSn;
    @SerializedName("selected_image_url")
    private String selectedImageUrl;
    @SerializedName("selected_title_color")
    private String selectedTitleColor;
    private transient String skinTextcolor;
    @SerializedName("title")
    private String title;
    @SerializedName("title_color")
    private String titleColor;
    @SerializedName("width")
    private int width;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName("content_list")

        /* renamed from: a  reason: collision with root package name */
        public List<c> f19174a;
        @SerializedName("icon_list")
        public List<String> b;
        @SerializedName("track_info")
        public JsonElement c;
        @SerializedName("entrance_style")
        public int d;
        @SerializedName("icon_width")
        public int e;
        @SerializedName("icon_height")
        public int f;
        @SerializedName("landing_url")
        public String g;
    }

    public String getLinkUrl() {
        if (this.linkUrl == null) {
            this.linkUrl = com.pushsdk.a.d;
        }
        return this.linkUrl;
    }

    public int getPageElSn() {
        return com.xunmeng.basiccomponent.titan.util.a.a(this.pageElSn, 0);
    }

    public int getSelectedTitleColor() {
        return r.b(this.selectedTitleColor, com.xunmeng.pinduoduo.aop_defensor.h.a("#58595b"));
    }

    public String getTitle() {
        if (this.title == null) {
            this.title = com.pushsdk.a.d;
        }
        return this.title;
    }

    public int getTitleColor() {
        return r.b(this.titleColor, com.xunmeng.pinduoduo.aop_defensor.h.a("#9C9C9C"));
    }

    public void setSkinTextcolor(String str) {
        this.skinTextcolor = str;
    }

    public int getHeight() {
        return this.height;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public String getSelectedImageUrl() {
        return this.selectedImageUrl;
    }

    public String getSkinTextcolor() {
        return this.skinTextcolor;
    }

    public int getWidth() {
        return this.width;
    }
}
