package com.xunmeng.pinduoduo.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.pushsdk.a;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsSpecialText {
    @SerializedName("bg_color")
    private String bgColorStr;
    @SerializedName("bg_height")
    private int bgHeight;
    @SerializedName("img_text")
    private String contentText;
    @SerializedName("disable_shrink_font_size")
    private boolean disableShrinkFontSize;
    @SerializedName("font_size")
    private int fontSize;
    @SerializedName("img_height")
    private int imgHeight;
    @SerializedName("img_width")
    private int imgWidth;
    @SerializedName("tag_track_info")
    private String tagTrackInfo;
    @SerializedName("text_color")
    private String textColorStr;
    @SerializedName("track_info")
    private JsonElement trackInfo;
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
    private String url;

    public String getUrl() {
        if (this.url == null) {
            this.url = a.d;
        }
        return this.url;
    }

    public void setBgColorStr(String str) {
        this.bgColorStr = str;
    }

    public void setContentText(String str) {
        this.contentText = str;
    }

    public void setTextColorStr(String str) {
        this.textColorStr = str;
    }

    public boolean disableShrinkFontSize() {
        return this.disableShrinkFontSize;
    }

    public String getBgColorStr() {
        return this.bgColorStr;
    }

    public int getBgHeight() {
        return this.bgHeight;
    }

    public String getContentText() {
        return this.contentText;
    }

    public int getFontSize() {
        return this.fontSize;
    }

    public int getImgHeight() {
        return this.imgHeight;
    }

    public int getImgWidth() {
        return this.imgWidth;
    }

    public String getTagTrackInfo() {
        return this.tagTrackInfo;
    }

    public String getTextColorStr() {
        return this.textColorStr;
    }

    public JsonElement getTrackInfo() {
        return this.trackInfo;
    }
}
