package com.xunmeng.pinduoduo.social.common.entity;

import com.google.gson.JsonObject;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ReviewPicInfo {
    @Expose
    private String browserParams;
    @SerializedName("effect_info")
    private String effectInfo;
    @SerializedName("goods_id")
    private String goodsId;
    private boolean guessType;
    private int height;
    private String id;
    private int jumpType;
    @SerializedName("link_url")
    private String linkUrl;
    @SerializedName("mall_id")
    private String mallId;
    @Expose
    private int overrideHeight;
    @Expose
    private int overrideWidth;
    private String thumbnailUrl;
    private JsonObject trackInfo;
    private String url;
    private int width;

    public static ReviewPicInfo patchReviewPicInfo(String str, String str2, String str3, String str4, int i, int i2, String str5, String str6) {
        return patchReviewPicInfo(-1, str, str2, str3, str4, i, i2, str5, str6, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        String str = this.url;
        String str2 = ((ReviewPicInfo) obj).url;
        if (str != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.R(str, str2);
        }
        return str2 == null;
    }

    public static ReviewPicInfo patchReviewPicInfo(int i, String str, String str2, String str3, String str4, int i2, int i3, String str5, String str6, JsonObject jsonObject) {
        ReviewPicInfo reviewPicInfo = new ReviewPicInfo();
        reviewPicInfo.setJumpType(i);
        reviewPicInfo.setUrl(str);
        reviewPicInfo.setLinkUrl(str2);
        reviewPicInfo.setGoodsId(str3);
        reviewPicInfo.setMallId(str4);
        reviewPicInfo.setWidth(i2);
        reviewPicInfo.setHeight(i3);
        reviewPicInfo.setBrowserParams(str5);
        reviewPicInfo.setEffectInfo(str6);
        reviewPicInfo.setTrackInfo(jsonObject);
        return reviewPicInfo;
    }

    public String getLinkUrl() {
        String str = this.linkUrl;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String getThumbnailUrl() {
        String str = this.thumbnailUrl;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String getUrl() {
        String str = this.url;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public int hashCode() {
        String str = this.url;
        if (str != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        }
        return 0;
    }

    public String toString() {
        return "ReviewPicInfo{id='" + this.id + "', width=" + this.width + ", height=" + this.height + ", url='" + this.url + "', thumbnailUrl='" + this.thumbnailUrl + "', browserParams='" + this.browserParams + "', overrideWidth=" + this.overrideWidth + ", overrideHeight=" + this.overrideHeight + ", effectInfo=" + this.effectInfo + '}';
    }

    public void setBrowserParams(String str) {
        this.browserParams = str;
    }

    public void setEffectInfo(String str) {
        this.effectInfo = str;
    }

    public void setGoodsId(String str) {
        this.goodsId = str;
    }

    public void setGuessType(boolean z) {
        this.guessType = z;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setJumpType(int i) {
        this.jumpType = i;
    }

    public void setLinkUrl(String str) {
        this.linkUrl = str;
    }

    public void setMallId(String str) {
        this.mallId = str;
    }

    public void setOverrideHeight(int i) {
        this.overrideHeight = i;
    }

    public void setOverrideWidth(int i) {
        this.overrideWidth = i;
    }

    public void setThumbnailUrl(String str) {
        this.thumbnailUrl = str;
    }

    public void setTrackInfo(JsonObject jsonObject) {
        this.trackInfo = jsonObject;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public String getBrowserParams() {
        return this.browserParams;
    }

    public String getEffectInfo() {
        return this.effectInfo;
    }

    public String getGoodsId() {
        return this.goodsId;
    }

    public int getHeight() {
        return this.height;
    }

    public String getId() {
        return this.id;
    }

    public int getJumpType() {
        return this.jumpType;
    }

    public String getMallId() {
        return this.mallId;
    }

    public int getOverrideHeight() {
        return this.overrideHeight;
    }

    public int getOverrideWidth() {
        return this.overrideWidth;
    }

    public JsonObject getTrackInfo() {
        return this.trackInfo;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isGuessType() {
        return this.guessType;
    }
}
