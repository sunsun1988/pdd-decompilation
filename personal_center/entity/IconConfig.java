package com.xunmeng.pinduoduo.personal_center.entity;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class IconConfig {
    public static final String DEFAULT = "default";
    @SerializedName("ext")
    public JsonObject ext;
    @SerializedName("extra")
    public a extra;
    public String iconFontTxt;
    @SerializedName("image")
    public String imgUrl = "default";
    @SerializedName("jump_info")
    public JsonObject jumpInfo;
    @SerializedName("app_name")
    public String name;
    public int number;
    @SerializedName("log_sn")
    public String page_el_sn;
    public transient boolean picLoaded;
    public transient JsonObject redDotInfo;
    @SerializedName("title")
    public String text;
    @SerializedName("track_info")
    public JsonObject trackInfo;
    @SerializedName("link")
    public String url;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName("login_scene")

        /* renamed from: a  reason: collision with root package name */
        public int f19173a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof IconConfig) || !TextUtils.equals(((IconConfig) obj).name, this.name)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        String str = this.name;
        int i5 = 0;
        if (str != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        } else {
            i = 0;
        }
        int i6 = i * 31;
        String str2 = this.text;
        if (str2 != null) {
            i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
        } else {
            i2 = 0;
        }
        int i7 = (i6 + i2) * 31;
        String str3 = this.imgUrl;
        if (str3 != null) {
            i3 = com.xunmeng.pinduoduo.aop_defensor.l.i(str3);
        } else {
            i3 = 0;
        }
        int i8 = (i7 + i3) * 31;
        String str4 = this.url;
        if (str4 != null) {
            i4 = com.xunmeng.pinduoduo.aop_defensor.l.i(str4);
        } else {
            i4 = 0;
        }
        int i9 = (i8 + i4) * 31;
        String str5 = this.page_el_sn;
        if (str5 != null) {
            i5 = com.xunmeng.pinduoduo.aop_defensor.l.i(str5);
        }
        return i9 + i5;
    }

    public boolean isDefault() {
        return com.xunmeng.pinduoduo.aop_defensor.l.R("default", this.imgUrl);
    }

    public void merge(IconConfig iconConfig) {
        if (iconConfig == null) {
            return;
        }
        if (TextUtils.isEmpty(this.text)) {
            this.text = iconConfig.text;
        }
        if (TextUtils.isEmpty(this.url)) {
            this.url = iconConfig.url;
        }
        if (TextUtils.isEmpty(this.page_el_sn)) {
            this.page_el_sn = iconConfig.page_el_sn;
        }
        if (TextUtils.isEmpty(this.iconFontTxt)) {
            this.iconFontTxt = iconConfig.iconFontTxt;
        }
    }

    public IconConfig(String str, String str2, String str3, String str4, String str5) {
        this.name = str;
        this.text = str2;
        this.url = str3;
        this.page_el_sn = str4;
        this.iconFontTxt = str5;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPage_el_sn(String str) {
        this.page_el_sn = str;
    }

    public void setText(String str) {
        this.text = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public String getName() {
        return this.name;
    }

    public String getPageElSn() {
        return this.page_el_sn;
    }

    public String getText() {
        return this.text;
    }

    public String getUrl() {
        return this.url;
    }
}
