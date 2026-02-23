package com.xunmeng.pinduoduo.social.common.entity.template;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class UniversalDetailBaseConDef {
    @SerializedName("bg_color")
    private String bgColor;
    @SerializedName("bg_pressed_color")
    private String bgPressedColor;
    @SerializedName(LiveChatRichSpan.CONTENT_TYPE_CONTENT)
    private List<UniversalElementDef> content;
    @SerializedName("display_bg_color")
    private boolean displayBgColor;
    @SerializedName("single_image_scale_factor")
    private float imageMaxSizeRadio;
    @SerializedName("margin_top")
    private Integer marginTop;
    @SerializedName("outer_bg_color")
    private String outerBgColor;
    @SerializedName("outer_padding_bottom")
    private int outerPaddingBottom;
    @SerializedName("outer_padding_left")
    private int outerPaddingLeft;
    @SerializedName("outer_padding_right")
    private int outerPaddingRight;
    @SerializedName("outer_padding_top")
    private int outerPaddingTop;
    @SerializedName("padding_bottom")
    private int paddingBottom;
    @SerializedName("padding_left")
    private int paddingLeft;
    @SerializedName("padding_right")
    private int paddingRight;
    @SerializedName("padding_top")
    private int paddingTop;
    @SerializedName("radius")
    private int radius;
    @SerializedName("radius_bottom_left")
    private int radiusBottomLeft;
    @SerializedName("radius_bottom_right")
    private int radiusBottomRight;
    @SerializedName("radius_top_left")
    private int radiusTopLeft;
    @SerializedName("radius_top_right")
    private int radiusTopRight;
    @SerializedName("stroke_color")
    private String strokeColor;
    @SerializedName("stroke_width")
    private float strokeWidth;
    @SerializedName("track_info")
    private JsonObject trackInfo;
    @SerializedName("type")
    private String type;

    public List<UniversalElementDef> getContent() {
        if (this.content == null) {
            this.content = new ArrayList(0);
        }
        return this.content;
    }

    public void setBgColor(String str) {
        this.bgColor = str;
    }

    public void setBgPressedColor(String str) {
        this.bgPressedColor = str;
    }

    public void setContent(List<UniversalElementDef> list) {
        this.content = list;
    }

    public void setDisplayBgColor(boolean z) {
        this.displayBgColor = z;
    }

    public void setImageMaxSizeRadio(float f) {
        this.imageMaxSizeRadio = f;
    }

    public void setMarginTop(Integer num) {
        this.marginTop = num;
    }

    public void setOuterBgColor(String str) {
        this.outerBgColor = str;
    }

    public void setOuterPaddingBottom(int i) {
        this.outerPaddingBottom = i;
    }

    public void setOuterPaddingLeft(int i) {
        this.outerPaddingLeft = i;
    }

    public void setOuterPaddingRight(int i) {
        this.outerPaddingRight = i;
    }

    public void setOuterPaddingTop(int i) {
        this.outerPaddingTop = i;
    }

    public void setPaddingBottom(int i) {
        this.paddingBottom = i;
    }

    public void setPaddingLeft(int i) {
        this.paddingLeft = i;
    }

    public void setPaddingRight(int i) {
        this.paddingRight = i;
    }

    public void setPaddingTop(int i) {
        this.paddingTop = i;
    }

    public void setRadius(int i) {
        this.radius = i;
    }

    public void setRadiusBottomLeft(int i) {
        this.radiusBottomLeft = i;
    }

    public void setRadiusBottomRight(int i) {
        this.radiusBottomRight = i;
    }

    public void setRadiusTopLeft(int i) {
        this.radiusTopLeft = i;
    }

    public void setRadiusTopRight(int i) {
        this.radiusTopRight = i;
    }

    public void setStrokeColor(String str) {
        this.strokeColor = str;
    }

    public void setStrokeWidth(float f) {
        this.strokeWidth = f;
    }

    public void setTrackInfo(JsonObject jsonObject) {
        this.trackInfo = jsonObject;
    }

    public void setType(String str) {
        this.type = str;
    }

    public String getBgColor() {
        return this.bgColor;
    }

    public String getBgPressedColor() {
        return this.bgPressedColor;
    }

    public float getImageMaxSizeRadio() {
        return this.imageMaxSizeRadio;
    }

    public Integer getMarginTop() {
        return this.marginTop;
    }

    public String getOuterBgColor() {
        return this.outerBgColor;
    }

    public int getOuterPaddingBottom() {
        return this.outerPaddingBottom;
    }

    public int getOuterPaddingLeft() {
        return this.outerPaddingLeft;
    }

    public int getOuterPaddingRight() {
        return this.outerPaddingRight;
    }

    public int getOuterPaddingTop() {
        return this.outerPaddingTop;
    }

    public int getPaddingBottom() {
        return this.paddingBottom;
    }

    public int getPaddingLeft() {
        return this.paddingLeft;
    }

    public int getPaddingRight() {
        return this.paddingRight;
    }

    public int getPaddingTop() {
        return this.paddingTop;
    }

    public int getRadius() {
        return this.radius;
    }

    public int getRadiusBottomLeft() {
        return this.radiusBottomLeft;
    }

    public int getRadiusBottomRight() {
        return this.radiusBottomRight;
    }

    public int getRadiusTopLeft() {
        return this.radiusTopLeft;
    }

    public int getRadiusTopRight() {
        return this.radiusTopRight;
    }

    public String getStrokeColor() {
        return this.strokeColor;
    }

    public float getStrokeWidth() {
        return this.strokeWidth;
    }

    public JsonObject getTrackInfo() {
        return this.trackInfo;
    }

    public String getType() {
        return this.type;
    }

    public boolean isDisplayBgColor() {
        return this.displayBgColor;
    }
}
