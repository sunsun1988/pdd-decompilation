package com.xunmeng.pinduoduo.social.common.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ImgBriefEntity {
    @SerializedName("image_height")
    private int imgHeight;
    @SerializedName("image_url")
    private String imgUrl;
    @SerializedName("image_width")
    private int imgWidth;
    @SerializedName("mask")
    private boolean mask;
    @SerializedName("small_image_height")
    private int smallImgHeight;
    @SerializedName("small_image_width")
    private int smallImgWidth;
    @SerializedName("sub_image_url")
    private String subImgUrl;

    public static ImgBriefEntity patchImgBrief(String str, int i, int i2) {
        ImgBriefEntity imgBriefEntity = new ImgBriefEntity();
        imgBriefEntity.setImgUrl(str);
        imgBriefEntity.setImgWidth(i);
        imgBriefEntity.setImgHeight(i2);
        return imgBriefEntity;
    }

    public int getFinalImgHeight() {
        if (getSmallImgHeight() != 0 && ScreenUtil.getDisplayWidth() < ScreenUtil.dip2px(360.0f)) {
            return getSmallImgHeight();
        }
        return getImgHeight();
    }

    public int getFinalImgWidth() {
        if (getSmallImgWidth() != 0 && ScreenUtil.getDisplayWidth() < ScreenUtil.dip2px(360.0f)) {
            return getSmallImgWidth();
        }
        return getImgWidth();
    }

    public void setImgHeight(int i) {
        this.imgHeight = i;
    }

    public void setImgUrl(String str) {
        this.imgUrl = str;
    }

    public void setImgWidth(int i) {
        this.imgWidth = i;
    }

    public void setMask(boolean z) {
        this.mask = z;
    }

    public void setSmallImgHeight(int i) {
        this.smallImgHeight = i;
    }

    public void setSmallImgWidth(int i) {
        this.smallImgWidth = i;
    }

    public void setSubImgUrl(String str) {
        this.subImgUrl = str;
    }

    private int getImgHeight() {
        return this.imgHeight;
    }

    private int getImgWidth() {
        return this.imgWidth;
    }

    private int getSmallImgHeight() {
        return this.smallImgHeight;
    }

    private int getSmallImgWidth() {
        return this.smallImgWidth;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public String getSubImgUrl() {
        return this.subImgUrl;
    }

    public boolean isMask() {
        return this.mask;
    }
}
